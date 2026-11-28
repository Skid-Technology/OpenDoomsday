package com.doomsdayclient.cloud;

public abstract class CloudPacketEncoder extends CloudPacket {
  public final CloudClient cloudClient;
  public final int index;

  public CloudPacketEncoder(CloudClient cloudClient2) {
    this.cloudClient = cloudClient2;
    this.index = cloudClient2.getInt();
  }

  public final void execute() {
    this.cloudClient.setCloudPacket(this);
  }

  public final void setInt(int intValue) {
    new PacketEncodeTask(this, intValue).tick();
  }
}
