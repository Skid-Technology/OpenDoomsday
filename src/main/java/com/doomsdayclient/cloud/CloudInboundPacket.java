package com.doomsdayclient.cloud;

public abstract class CloudInboundPacket extends CloudPacket {
  public int index;

  public final int getIndex() {
    return this.index;
  }
}
