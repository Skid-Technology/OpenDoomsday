package com.doomsdayclient.cloud;

import com.doomsdayclient.crypto.SessionNonceHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.net.AbstractSocketStream;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class CloudConnectWorker extends BridgeWorkerTask {
  private ProtectedAppendable protectedAppendable;
  private SessionNonceHelper sessionNonceHelper;
  private CloudHttpEndpoint cloudHttpEndpoint;
  private CloudClient cloudClient;
  private AbstractSocketStream abstractSocketStream;
  private CloudSocketChannel cloudSocketChannel;

  public CloudConnectWorker(
      ProtectedAppendable protectedAppendable2,
      SessionNonceHelper sessionNonceHelper2,
      CloudHttpEndpoint cloudHttpEndpoint2,
      AbstractSocketStream abstractSocketStream2,
      CloudClient cloudClient2) {
    this.protectedAppendable = protectedAppendable2;
    this.sessionNonceHelper = sessionNonceHelper2;
    this.cloudHttpEndpoint = cloudHttpEndpoint2;
    this.abstractSocketStream = abstractSocketStream2;
    this.cloudClient = cloudClient2;
  }

  @Override
  public final void execute() {
    new ProbeUtil().getInt();

    try {
      if (this.cloudHttpEndpoint.getOffset() > 0) {
        ClientLog.applyProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_SLEEP)
                .appendInt(this.cloudHttpEndpoint.getOffset())
                .appendChar(' ')
                .appendCallMarker(this.cloudHttpEndpoint));
        this.cloudClient.doomsDay.nativeBridge.sleep(this.cloudHttpEndpoint.getOffset());
      }

      synchronized (this.cloudClient) {
        if (this.cloudClient.cloudSocketChannel != null) {
          ClientLog.applyProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_SKIP_TRY_CONNECT_TO)
                  .appendCallMarker(this.cloudHttpEndpoint));
          return;
        }
      }

      this.cloudSocketChannel =
          new CloudSocketChannel(this.abstractSocketStream, this.cloudClient.index);
      ClientLog.applyProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_TRY_TO)
              .appendCallMarker(this.cloudHttpEndpoint));
      this.cloudSocketChannel.getInt(this.cloudHttpEndpoint);
      byte byteValue = 0;
      synchronized (this.cloudClient) {
        if (this.cloudClient.cloudSocketChannel == null) {
          ClientLog.applyProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_CONNECTED_AND_SET_TO)
                  .appendCallMarker(this.cloudHttpEndpoint));
          this.cloudClient.cloudSocketChannel = this.cloudSocketChannel;
          byteValue = 1;
        }
      }

      if (byteValue != 0) {
        this.protectedAppendable.execute();
      } else {
        ClientLog.applyProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_CONNECTED_AND_CLOSE)
                .appendCallMarker(this.cloudHttpEndpoint));
        if (this.cloudSocketChannel != null) {
          this.cloudSocketChannel.execute();
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_NOT_CONNECTED_TO)
              .appendCallMarker(this.cloudHttpEndpoint));
      if (this.cloudSocketChannel != null) {
        this.cloudSocketChannel.execute();
      }
    } finally {
      try {
        synchronized (this.cloudClient.fastArrayList2) {
          this.cloudClient.fastArrayList2.containsObject(this);
        }
      } catch (Throwable exception2) {
      }

      if (this.sessionNonceHelper.readInt() == 0) {
        this.protectedAppendable.execute();
      }
    }
  }
}
