package com.doomsdayclient.cloud;

import com.doomsdayclient.cloud.packet.AuthAckPacket;
import com.doomsdayclient.cloud.packet.ConfigDownloadReplyPacket;
import com.doomsdayclient.cloud.packet.ConfigListPacket;
import com.doomsdayclient.cloud.packet.ConfigUploadReplyPacket;
import com.doomsdayclient.cloud.packet.ErrorNoticePacket;
import com.doomsdayclient.cloud.packet.FriendSyncReplyPacket;
import com.doomsdayclient.cloud.packet.KeyExchangeConfirmPacket;
import com.doomsdayclient.cloud.packet.KeyExchangeInitPacket;
import com.doomsdayclient.cloud.packet.MessageBannerPacket;
import com.doomsdayclient.cloud.packet.ModuleEntitlementPacket;
import com.doomsdayclient.cloud.packet.PingPacket;
import com.doomsdayclient.cloud.packet.ScriptPayloadPacket;
import com.doomsdayclient.cloud.packet.ServerAnnouncementPacket;
import com.doomsdayclient.cloud.packet.SessionChallengePacket;
import com.doomsdayclient.cloud.packet.SessionTokenPacket;
import com.doomsdayclient.cloud.packet.StatusAckPacket;
import com.doomsdayclient.cloud.packet.TelemetryReplyPacket;
import com.doomsdayclient.cloud.packet.UpdateNoticePacket;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.CloudReconnectDelayHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class CloudReceiveThread extends ClientWorkerThread {
  private CloudClient cloudClient;
  private ProbeUtil probeUtil = new ProbeUtil();
  private long address;

  public CloudReceiveThread(CloudClient cloudClient2) {
    this.cloudClient = cloudClient2;
    this.execute2();
  }

  @Override
  public final void execute() {
    CloudSocketChannel channel = this.cloudClient.cloudSocketChannel;
    try {
      while (!this.isValid()) {
        byte[] header = channel.getByteArray(8);
        this.cloudClient.address = this.cloudClient.doomsDay.readLong();
        if (this.isValid()) {
          return;
        }
        byte packetType = header[0];
        int checksum = ((header[2] & 255) << 8) + (header[3] & 255);
        int payloadLength =
            ((header[4] & 255) << 24)
                + ((header[5] & 255) << 16)
                + ((header[6] & 255) << 8)
                + (header[7] & 255);
        if (payloadLength < 0 || payloadLength > 16777216) {
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_BAD_PACKET_LENGTH)
                  .appendInt(payloadLength));
        }
        CloudPacket packet = createPacket(packetType);
        if (this.cloudClient.doomsDay.clientConfig.isHovered() && packet instanceof PingPacket) {
          long receivedAt = this.cloudClient.doomsDay.readLong();
          if (this.address == 0L) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_FIRST_PING).withLong(receivedAt));
          } else {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_PING2)
                    .withLong(receivedAt - this.address));
          }
          this.address = receivedAt;
        }
        if (packet == null) {
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_UNKNOWN_PACKET).appendInt(packetType));
        }
        CloudResponseHandler response = null;
        if (packet instanceof CloudInboundPacket inbound) {
          synchronized (this.cloudClient.fastHashMap) {
            response =
                (CloudResponseHandler)
                    this.cloudClient.fastHashMap.getObject(new VarIntCodec(inbound.getIndex()));
          }
        }
        byte[] payload = new byte[payloadLength];
        int receivedBytes = 0;
        int emptyReads = 0;
        while (receivedBytes < payloadLength) {
          int readBytes = channel.createInt(payload, receivedBytes, payloadLength - receivedBytes);
          if (this.isValid()) {
            return;
          }
          this.cloudClient.address = this.cloudClient.doomsDay.readLong();
          if (response != null) {
            response.address = this.cloudClient.address;
          }
          if (readBytes < 0) {
            break;
          }
          emptyReads = readBytes == 0 ? emptyReads + 1 : 0;
          if (emptyReads > 4) {
            break;
          }
          receivedBytes += readBytes;
        }
        if (CloudReconnectDelayHelper.getInt(payload) != checksum) {
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_WRONG_CHECKSUM_FOR).appendInt(packetType));
        }
        packet.applyByteBufferWriter(new ByteBufferWriter(payload));
        packet.setCloudClient(this.cloudClient);
        if (packet instanceof CloudInboundPacket inbound) {
          synchronized (this.cloudClient.fastHashMap) {
            response =
                (CloudResponseHandler)
                    this.cloudClient.fastHashMap.findObject(new VarIntCodec(inbound.getIndex()));
          }
          if (response != null) {
            try {
              response.applyCloudInboundPacket(inbound, null);
            } catch (Throwable failure) {
              ClientLog.applyThrowable(failure);
            }
            synchronized (response) {
              response.enabled = true;
              try {
                response.notifyAll();
              } catch (Throwable ignored) {
              }
            }
          }
        }
        UnsafeMemory.setByteArray(payload);
      }
    } catch (Throwable failure) {
      if (!(failure instanceof InterruptedException)) {
        this.cloudClient.applyThrowable(failure, channel);
      }
    }
  }

  private static CloudPacket createPacket(byte packetType) {
    return switch (packetType) {
      case 1 -> new PingPacket();
      case 100 -> new MessageBannerPacket();
      case 101 -> new SessionChallengePacket();
      case 102 -> new ScriptPayloadPacket();
      case 103 -> new ErrorNoticePacket();
      case 104 -> new KeyExchangeInitPacket();
      case 105 -> new KeyExchangeConfirmPacket();
      case 106 -> new SessionTokenPacket();
      case 107 -> new AuthAckPacket();
      case 108 -> new UpdateNoticePacket();
      case 109 -> new ConfigUploadReplyPacket();
      case 110 -> new ConfigListPacket();
      case 111 -> new TelemetryReplyPacket();
      case 112 -> new FriendSyncReplyPacket();
      case 113 -> new ModuleEntitlementPacket();
      case 114 -> new ServerAnnouncementPacket();
      case 115 -> new StatusAckPacket();
      case 116 -> new ConfigDownloadReplyPacket();
      default -> null;
    };
  }
}
