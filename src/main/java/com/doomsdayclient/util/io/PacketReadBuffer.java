package com.doomsdayclient.util.io;

public class PacketReadBuffer {
  public final boolean enabled;
  public static PacketReadBuffer packetReadBuffer = new PacketReadBuffer(true);
  public static PacketReadBuffer packetReadBuffer2 = new PacketReadBuffer(false);

  private PacketReadBuffer(boolean enabled2) {
    this.enabled = enabled2;
  }

  public static PacketReadBuffer getPacketReadBuffer(boolean flag) {
    return flag ? packetReadBuffer : packetReadBuffer2;
  }
}
