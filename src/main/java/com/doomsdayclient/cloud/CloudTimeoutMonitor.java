package com.doomsdayclient.cloud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.packet.PingPacket;
import com.doomsdayclient.exception.ClientTimeoutException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.chat.ChatLineFilter;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class CloudTimeoutMonitor extends ClientWorkerThread {
  private CloudClient cloudClient;
  private ProbeUtil probeUtil = new ProbeUtil();
  private long address;

  public CloudTimeoutMonitor(CloudClient cloudClient2) {
    this.cloudClient = cloudClient2;
    this.execute2();
  }

  @Override
  public final void execute() {
    try {
      DoomsDay doomsDay = this.cloudClient.doomsDay;

      while (!this.isValid()) {
        long address2 = doomsDay.readLong();
        if (this.cloudClient.enabled && address2 - this.address > 5000L) {
          byte byteValue = (byte) this.probeUtil.getInt();
          this.cloudClient.setCloudPacket(new PingPacket(byteValue));
          this.address = address2;
        }

        long longValue;
        if ((longValue = address2 - this.cloudClient.address) > this.cloudClient.index - 500
            && longValue < this.cloudClient.index << 1) {
          if (this.cloudClient.enabled) {
            ClientLog.applyProtectedCharSeque(StringTable.STR_MANUAL_DISCONNECT_BY_TIMEOUT_500_W);
          } else {
            ClientLog.applyProtectedCharSeque(StringTable.STR_MANUAL_DISCONNECT_BY_TIMEOUT_500);
          }

          ClientLog.applyProtectedCharSeque(StringTable.STR_MDST);
          this.cloudClient.execute();
          ClientLog.applyProtectedCharSeque(StringTable.STR_MDEN);
        }

        this.refresh();
        doomsDay.nativeBridge.sleep(50L);
      }
    } catch (Throwable exception) {
      if (!(exception instanceof InterruptedException)) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  private void refresh() {
    synchronized (this.cloudClient.fastHashMap) {
      if (this.cloudClient.fastHashMap.getInt() > 0) {
        DoomsDay doomsDay = this.cloudClient.doomsDay;
        ChatLineFilter chatLineFilter = this.cloudClient.fastHashMap.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CloudResponseHandler object2;
          if ((object2 = (CloudResponseHandler) chatLineFilter.getCollectionPredicat().object2)
                      .getInt()
                  != 0
              && doomsDay.readLong() - object2.address > object2.getInt()) {
            try {
              object2.applyCloudInboundPacket(null, new ClientTimeoutException());
            } catch (Throwable exception) {
              ClientLog.applyThrowable(exception);
            }

            chatLineFilter.execute();
            synchronized (object2) {
              object2.enabled = true;

              try {
                object2.notifyAll();
              } catch (Throwable exception2) {
              }
            }
          }
        }
      }
    }
  }
}
