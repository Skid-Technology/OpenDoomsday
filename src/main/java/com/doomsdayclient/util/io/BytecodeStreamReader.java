package com.doomsdayclient.util.io;

public final class BytecodeStreamReader {
  public short port;
  public short code;
  public short flags;
  public short offset;

  public BytecodeStreamReader(short port2, short code2, short flags2, short offset2) {
    this.port = port2;
    this.code = code2;
    this.flags = flags2;
    this.offset = offset2;
  }
}
