package com.doomsdayclient.cloud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.packet.DisconnectNoticePacket;
import com.doomsdayclient.crypto.SessionNonceHelper;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.CloudReconnectDelayHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.chat.ChatLineFilter;
import com.doomsdayclient.net.AbstractSocketStream;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class CloudClient {
  public DoomsDay doomsDay;
  public boolean enabled = true;
  public volatile CloudSocketChannel cloudSocketChannel;
  private final ProtectedAppendable protectedAppendable = new ProtectedAppendable();
  private CloudTimeoutMonitor cloudTimeoutMonitor;
  private CloudReceiveThread cloudReceiveThread;
  public final FastHashMap fastHashMap = new FastHashMap();
  private SessionNonceHelper sessionNonceHelper = new SessionNonceHelper();
  private volatile CloudHttpEndpoint cloudHttpEndpoint;
  public int index = 11000;
  public long address;
  private final CloudDirectEndpoint cloudDirectEndpoint;
  private final CloudHttpEndpoint cloudHttpEndpoint2;
  private final FastArrayList fastArrayList;
  private int count;
  public final FastArrayList fastArrayList2;
  private boolean active;

  public CloudClient(DoomsDay doomsDay2) {
    this.cloudDirectEndpoint =
        new CloudDirectEndpoint(StringTable.STR_DOOMSDAYCLIENT_XYZ, CloudHttpEndpoint.count);
    this.cloudHttpEndpoint2 = null;
    this.fastArrayList2 = new FastArrayList();
    this.doomsDay = doomsDay2;
    this.fastArrayList = new FastArrayList();
    this.fastArrayList.matchesObject(this.cloudDirectEndpoint);
    this.fastArrayList.matchesObject(
        new CloudHttpEndpoint(StringTable.STR_165_22_196_0, CloudHttpEndpoint.count)
            .appendInt(1000));
    this.fastArrayList.matchesObject(
        new CloudDirectEndpoint(StringTable.STR_DOOMSDAYCLIENT_COM, CloudHttpEndpoint.index)
            .appendInt(225));
    this.fastArrayList.matchesObject(
        new CloudHttpEndpoint(StringTable.STR_165_22_196_0, CloudHttpEndpoint.index)
            .appendInt(300));
    this.fastArrayList.matchesObject(
        new CloudHttpEndpoint(StringTable.STR_2A03_B0C0_2_D0_142C_E001, CloudHttpEndpoint.count)
            .appendInt(400));
  }

  private boolean matchesCloudHttpEndpoint(CloudHttpEndpoint cloudHttpEndpoint3) {
    if ((cloudHttpEndpoint3.endpointSelector.count >= 2
                && cloudHttpEndpoint3.endpointSelector.size == 0
            || cloudHttpEndpoint3.endpointSelector.count > 5)
        && cloudHttpEndpoint3.endpointSelector.size < 2) {
      return true;
    } else {
      if (cloudHttpEndpoint3 == this.cloudHttpEndpoint2) {
        if (cloudHttpEndpoint3.endpointSelector.count >= 8
            && cloudHttpEndpoint3.endpointSelector.isActive()) {
          return true;
        }

        if (cloudHttpEndpoint3.endpointSelector.count >= 7
            && cloudHttpEndpoint3.endpointSelector.isActive()
            && cloudHttpEndpoint3.endpointSelector.isValid()) {
          return true;
        }
      } else {
        if (cloudHttpEndpoint3.endpointSelector.count >= 3
            && cloudHttpEndpoint3.endpointSelector.isActive()) {
          return true;
        }

        if (cloudHttpEndpoint3.endpointSelector.count >= 2
            && cloudHttpEndpoint3.endpointSelector.isActive()
            && cloudHttpEndpoint3.endpointSelector.isValid()) {
          return true;
        }
      }

      return false;
    }
  }

  private void update() {
    if (this.count > 3) {
      ClientLog.applyProtectedCharSeque(StringTable.STR_SKIP_CONNECTADDRESS_STATS_3);
      CloudClient cloudClient = this;
      long longValue = this.doomsDay.readLong();

      for (int index2 = 0; index2 < cloudClient.fastArrayList.getIndex(); index2++) {
        if (cloudClient.fastArrayList.getObject(index2) instanceof CloudDirectEndpoint) {
          CloudDirectEndpoint cloudDirectEndpoint2 =
              (CloudDirectEndpoint) cloudClient.fastArrayList.getObject(index2);
          short shortValue = 30000;
          if (!cloudDirectEndpoint2.isActive()) {
            shortValue = 20000;
          }

          if (longValue - cloudDirectEndpoint2.getAddress() > shortValue) {
            cloudDirectEndpoint2.getFastArrayList().update();
            ClientLog.applyProtectedCharSeque(StringTable.STR_CLEAR_RESOLVE);
          }
        }
      }
    }

    if (!this.active) {
      FastArrayList fastArrayList3 = new FastArrayList();

      for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
        CloudEndpoint cloudHttpEndpoint3;
        if ((cloudHttpEndpoint3 = (CloudEndpoint) this.fastArrayList.getObject(index3))
            instanceof CloudHttpEndpoint) {
          CloudHttpEndpoint cloudHttpEndpoint4 = (CloudHttpEndpoint) cloudHttpEndpoint3;
          if (!this.matchesCloudHttpEndpoint(cloudHttpEndpoint4) || this.count >= 4) {
            fastArrayList3.matchesObject(cloudHttpEndpoint4);
          }
        } else if (cloudHttpEndpoint3 instanceof CloudDirectEndpoint) {
          FastArrayList fastArrayList4 =
              ((CloudDirectEndpoint) cloudHttpEndpoint3).getFastArrayList();

          for (int index4 = 0; index4 < fastArrayList4.getIndex(); index4++) {
            CloudHttpEndpoint cloudHttpEndpoint5 =
                (CloudHttpEndpoint) fastArrayList4.getObject(index4);

            if (!this.matchesCloudHttpEndpoint(cloudHttpEndpoint5) || this.count >= 4) {
              fastArrayList3.matchesObject(cloudHttpEndpoint5);
            }
          }
        }
      }

      ClientLog.applyProtectedCharSeque(StringTable.STR_CONNECT_TO_ALL);
      ProtectedAppendable protectedAppendable2 = new ProtectedAppendable();
      SessionNonceHelper sessionNonceHelper2 = new SessionNonceHelper(fastArrayList3.getIndex());

      for (int index5 = 0; index5 < fastArrayList3.getIndex(); index5++) {
        CloudHttpEndpoint cloudHttpEndpoint6;
        AbstractSocketStream abstractSocketStre =
            (cloudHttpEndpoint6 = (CloudHttpEndpoint) fastArrayList3.getObject(index5))
                .getAbstractSocketStre(this.doomsDay.nativeBridge);
        CloudConnectWorker cloudConnectWorker =
            new CloudConnectWorker(
                protectedAppendable2,
                sessionNonceHelper2,
                cloudHttpEndpoint6,
                abstractSocketStre,
                this);
        synchronized (this.fastArrayList2) {
          this.fastArrayList2.matchesObject(cloudConnectWorker);
        }

        cloudConnectWorker.tick();
      }

      protectedAppendable2.setInt(10000);
      if (this.cloudSocketChannel != null) {
        this.cloudHttpEndpoint = this.cloudSocketChannel.getCloudHttpEndpoint();
        this.count = 0;
      } else {
        this.count++;
      }
    }
  }

  private CloudSocketChannel getCloudSocketChannel() {
    try {
      if (this.active) {
        return null;
      } else if (this.cloudSocketChannel != null) {
        ClientLog.applyProtectedCharSeque(StringTable.STR_ALREADY_CONNECTED_SKIP_CONNECT);
        return this.cloudSocketChannel;
      } else {
        byte byteValue = 0;
        if (this.cloudHttpEndpoint != null
            && !this.matchesCloudHttpEndpoint(this.cloudHttpEndpoint)) {
          try {
            this.cloudSocketChannel =
                new CloudSocketChannel(
                    this.cloudHttpEndpoint.getAbstractSocketStre(this.doomsDay.nativeBridge),
                    this.index);
            this.cloudSocketChannel.getInt(this.cloudHttpEndpoint);
            byteValue = 1;
          } catch (Throwable exception) {
            if (this.cloudSocketChannel != null) {
              this.cloudSocketChannel.execute();
              this.cloudSocketChannel = null;
            }

            this.cloudHttpEndpoint = null;
            ClientLog.setThrowable(exception);
          }
        } else {
          CloudDirectEndpoint cloudDirectEndpoint2 = this.cloudDirectEndpoint;

          try {
            if (cloudDirectEndpoint2 instanceof CloudDirectEndpoint) {
              FastArrayList fastArrayList3 = cloudDirectEndpoint2.getFastArrayList();

              for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
                CloudHttpEndpoint cloudHttpEndpoint3 =
                    (CloudHttpEndpoint) fastArrayList3.getObject(index2);
                if (!this.matchesCloudHttpEndpoint(cloudHttpEndpoint3)) {
                  this.cloudSocketChannel =
                      new CloudSocketChannel(
                          cloudHttpEndpoint3.getAbstractSocketStre(this.doomsDay.nativeBridge),
                          this.index);
                  this.cloudSocketChannel.getInt(cloudHttpEndpoint3);
                  byteValue = 1;
                  this.cloudHttpEndpoint = cloudHttpEndpoint3;
                  break;
                }
              }
            }
          } catch (Throwable exception2) {
            if (this.cloudSocketChannel != null) {
              this.cloudSocketChannel.execute();
              this.cloudSocketChannel = null;
            }

            ClientLog.applyThrowable(exception2);
            ClientLog.setThrowable(exception2);
          }
        }

        if (byteValue == 0) {
          this.update();
        }

        if (this.cloudSocketChannel != null) {
          this.address = this.doomsDay.readLong();
          if (this.cloudHttpEndpoint.getProtectedString2() != null) {
            ClientLog.applyProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_CONNECTED_TO)
                    .appendCallMarker(this.cloudHttpEndpoint.getIpAddressParser())
                    .appendProtectedCharSeque(StringTable.STR_COLON)
                    .appendInt(this.cloudHttpEndpoint.capacity)
                    .appendProtectedCharSeque(StringTable.STR_DOUBLE_SPACE)
                    .appendProtectedCharSeque(this.cloudHttpEndpoint.getProtectedString2()));
          } else {
            ClientLog.applyProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_CONNECTED_TO)
                    .appendCallMarker(this.cloudHttpEndpoint.getIpAddressParser())
                    .appendProtectedCharSeque(StringTable.STR_COLON)
                    .appendInt(this.cloudHttpEndpoint.capacity));
          }

          int size = this.cloudSocketChannel.size;
          this.enabled = (this.cloudSocketChannel.getInt() != 0);
          if (9 < size) {
            UnsafeMemory.setByteArray(this.cloudSocketChannel.getByteArray(size - 9));
          }

          this.cloudTimeoutMonitor = new CloudTimeoutMonitor(this);
          this.cloudTimeoutMonitor.tick();
          this.cloudReceiveThread = new CloudReceiveThread(this);
          this.cloudReceiveThread.tick();
          return this.cloudSocketChannel;
        } else {
          return null;
        }
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
      return null;
    }
  }

  private ByteBufferWriter getByteBufferWriter(CloudPacket cloudPacket) {
    ByteBufferWriter byteBufferWriter;
    int intValue = (byteBufferWriter = new ByteBufferWriter()).buildInt();
    byteBufferWriter.setLong(0L);
    cloudPacket.setByteBufferWriter(byteBufferWriter);
    int intValue2 = byteBufferWriter.buildInt();
    byteBufferWriter.applyInt(intValue, cloudPacket.getInt());
    byteBufferWriter.applyInt(
        intValue + 2, CloudReconnectDelayHelper.createInt(byteBufferWriter, intValue2));
    byteBufferWriter.updateInt(intValue + 4, intValue2 - 8);
    return byteBufferWriter;
  }

  public final void setCloudPacket(CloudPacket cloudPacket) {
    synchronized (this.protectedAppendable) {
      if (this.cloudSocketChannel == null) {
        if (cloudPacket instanceof DisconnectNoticePacket) {
          return;
        }

        this.getCloudSocketChannel();
      }

      if (this.cloudSocketChannel != null) {
        try {
          this.cloudSocketChannel.setByteBufferWriter(this.getByteBufferWriter(cloudPacket));
        } catch (Throwable exception) {
          this.applyThrowable(exception, this.cloudSocketChannel);
        }

        if (!(cloudPacket instanceof DisconnectNoticePacket)) {
          if (!this.enabled) {
            this.execute();
          }
        }
      }
    }
  }

  public final void applyCloudPacketEncoder(
      CloudPacketEncoder cloudPacketEncoder, CloudResponseHandler cloudResponseHandler) {
    synchronized (this.protectedAppendable) {
      if (this.cloudSocketChannel == null) {
        this.getCloudSocketChannel();
      }

      if (this.cloudSocketChannel == null) {
        if (cloudResponseHandler != null) {
          cloudResponseHandler.applyCloudInboundPacket(
              null, new ClientRuntimeException(StringTable.STR_NOT_CONNECTED));
          cloudResponseHandler.enabled = true;
        }
      } else {
        ByteBufferWriter byteBufferWriter = this.getByteBufferWriter(cloudPacketEncoder);
        if (cloudResponseHandler != null) {
          synchronized (this.fastHashMap) {
            this.fastHashMap.createObject(
                new VarIntCodec(cloudPacketEncoder.index), cloudResponseHandler);
          }
        }

        try {
          this.cloudSocketChannel.setByteBufferWriter(byteBufferWriter);
        } catch (Throwable exception) {
          this.applyThrowable(exception, this.cloudSocketChannel);
        }
      }
    }
  }

  public final void updateCloudPacketEncoder(
      CloudPacketEncoder cloudPacketEncoder, CloudResponseHandler cloudResponseHandler) {
    synchronized (this.protectedAppendable) {
      if (this.cloudSocketChannel == null) {
        this.getCloudSocketChannel();
      }

      if (this.cloudSocketChannel == null) {
        cloudResponseHandler.applyCloudInboundPacket(
            null, new ClientRuntimeException(StringTable.STR_NOT_CONNECTED));
        cloudResponseHandler.enabled = true;
        return;
      }

      ByteBufferWriter byteBufferWriter = this.getByteBufferWriter(cloudPacketEncoder);
      synchronized (this.fastHashMap) {
        this.fastHashMap.createObject(
            new VarIntCodec(cloudPacketEncoder.index), cloudResponseHandler);
      }

      try {
        this.cloudSocketChannel.setByteBufferWriter(byteBufferWriter);
      } catch (Throwable exception) {
        this.applyThrowable(exception, this.cloudSocketChannel);
      }
    }

    synchronized (cloudResponseHandler) {
      try {
        if (cloudResponseHandler.enabled) {
          return;
        }

        cloudResponseHandler.wait(cloudResponseHandler.getInt() + 500);
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }
  }

  private void setThrowable(Throwable throwable) {
    try {
      synchronized (this.fastHashMap) {
        if (this.fastHashMap.getInt() > 0) {
          ChatLineFilter chatLineFilter = this.fastHashMap.getChatLineFilter();

          while (chatLineFilter.isActive()) {
            CloudResponseHandler object2 =
                (CloudResponseHandler) chatLineFilter.getCollectionPredicat().object2;

            try {
              object2.applyCloudInboundPacket(null, throwable);
            } catch (Exception exception) {
              ClientLog.applyThrowable(exception);
            }

            synchronized (object2) {
              object2.enabled = true;

              try {
                object2.notifyAll();
              } catch (Throwable exception2) {
              }
            }
          }

          this.fastHashMap.execute();
        }
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public final void applyThrowable(Throwable exception, CloudSocketChannel cloudSocketChannel2) {
    synchronized (this.protectedAppendable) {
      try {
        if (this.cloudSocketChannel == null) {
          return;
        }

        if (this.cloudSocketChannel != cloudSocketChannel2) {
          cloudSocketChannel2.execute();
          return;
        }

        try {
          if (this.cloudTimeoutMonitor != null) {
            this.cloudTimeoutMonitor.update();
          }
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
        }

        try {
          if (this.cloudReceiveThread != null) {
            this.cloudReceiveThread.update();
          }
        } catch (Throwable exception3) {
          ClientLog.applyThrowable(exception3);
        }

        try {
          this.setThrowable(exception);
        } catch (Throwable exception4) {
          ClientLog.applyThrowable(exception4);
        }

        try {
          ClientLog.setThrowable(exception);
          ClientLog.applyThrowable(exception);
        } catch (Throwable exception5) {
          ClientLog.applyThrowable(exception5);
        }

        if (this.cloudSocketChannel != null) {
          this.cloudSocketChannel.execute();
        }
      } catch (Throwable exception6) {
        ClientLog.applyThrowable(exception6);
      }

      this.cloudSocketChannel = null;
    }
  }

  public final void refresh() {
    this.active = true;
  }

  public final void execute() {
    synchronized (this.protectedAppendable) {
      if (this.cloudSocketChannel != null) {
        if (this.cloudReceiveThread != null && this.cloudReceiveThread.isReady()) {
          new CloudKeepAliveTask(this).tick();
        } else {
          this.clearState();
        }
      }
    }
  }

  private void clearState() {
    synchronized (this.protectedAppendable) {
      if (this.cloudSocketChannel != null) {
        try {
          this.cloudSocketChannel.setByteBufferWriter(
              this.getByteBufferWriter(new DisconnectNoticePacket()));
        } catch (Throwable exception) {
          this.applyThrowable(exception, this.cloudSocketChannel);
        }

        this.cloudSocketChannel.execute();
        this.cloudSocketChannel = null;
      }

      try {
        if (this.cloudTimeoutMonitor != null) {
          this.cloudTimeoutMonitor.update();
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }

      try {
        if (this.cloudReceiveThread != null) {
          this.cloudReceiveThread.update();
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }

      try {
        this.setThrowable(new CloudException(StringTable.STR_DISCONNECT));
      } catch (Throwable exception4) {
        ClientLog.applyThrowable(exception4);
      }
    }
  }

  public final void tick() {
    try {
      if (this.cloudTimeoutMonitor != null && this.cloudTimeoutMonitor.isActive()) {
        this.cloudTimeoutMonitor.dispatch();
      }

      for (int index2 = 0; index2 < 30; index2++) {
        synchronized (this.fastArrayList2) {
          if (this.fastArrayList2.getIndex() == 0) {
            break;
          }

          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_NOT_ZERO_COUNT).appendInt(index2));
        }

        this.doomsDay.nativeBridge.sleep(600L);
      }

      if (this.cloudReceiveThread.isActive()) {
        this.cloudReceiveThread.onUpdate();
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final int getInt() {
    return this.sessionNonceHelper.getInt();
  }

  public static void setCloudClient(CloudClient cloudClient) {
    cloudClient.clearState();
  }
}
