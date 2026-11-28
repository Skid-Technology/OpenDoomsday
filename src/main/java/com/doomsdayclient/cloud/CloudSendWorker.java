package com.doomsdayclient.cloud;

import com.doomsdayclient.crypto.KeyDerivationHelper;
import com.doomsdayclient.crypto.PacketPadding;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class CloudSendWorker extends BridgeWorkerTask {
  private final CloudSocketChannel cloudSocketChannel;
  private final CloudHttpEndpoint cloudHttpEndpoint;
  private final PacketPadding packetPadding;
  private final KeyDerivationHelper keyDerivationHelper;
  private final ProtectedAppendable protectedAppendable;

  public CloudSendWorker(
      CloudSocketChannel cloudSocketChannel2,
      CloudHttpEndpoint cloudHttpEndpoint2,
      PacketPadding packetPadding2,
      KeyDerivationHelper keyDerivationHelper2,
      ProtectedAppendable protectedAppendable2) {
    super(131072);
    this.cloudSocketChannel = cloudSocketChannel2;
    this.cloudHttpEndpoint = cloudHttpEndpoint2;
    this.packetPadding = packetPadding2;
    this.keyDerivationHelper = keyDerivationHelper2;
    this.protectedAppendable = protectedAppendable2;
  }

  @Override
  public final void execute() {
    try {
      CloudSocketChannel.applyCloudSocketChannel(this.cloudSocketChannel, this.cloudHttpEndpoint);
      this.packetPadding.enabled = true;
    } catch (Throwable object) {
      this.keyDerivationHelper.object = object;
    }

    this.protectedAppendable.execute();
  }
}
