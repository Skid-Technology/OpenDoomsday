package com.doomsdayclient.jvm.classfile;

public final class KlassDescriptorCache {
  public short port;
  public short code;
  public short flags;
  public short offset;
  private short length;
  public short index;

  public KlassDescriptorCache(
      short port2, short code2, short flags2, short offset2, short length2, short index2) {
    this.port = port2;
    this.code = code2;
    this.flags = flags2;
    this.offset = offset2;
    this.length = length2;
    this.index = index2;
  }
}
