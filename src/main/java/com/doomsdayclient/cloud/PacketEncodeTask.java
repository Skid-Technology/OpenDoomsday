package com.doomsdayclient.cloud;

import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class PacketEncodeTask extends BridgeWorkerTask {
  private final CloudPacketEncoder cloudPacketEncoder;
  private final int index;

  public PacketEncodeTask(CloudPacketEncoder cloudPacketEncoder2, int index2) {
    super();
    this.cloudPacketEncoder = cloudPacketEncoder2;
    this.index = index2;
  }

  @Override
  public final void execute() {
    this.cloudPacketEncoder.cloudClient.doomsDay.nativeBridge.sleep(this.index);
    this.cloudPacketEncoder.execute();
  }
}
