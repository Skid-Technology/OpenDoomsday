package com.doomsdayclient.util.text;

public final class AsmSignaturePrinter {
  public short port;
  public short code;

  public AsmSignaturePrinter(int port2, int code2) {
    this.port = (short) port2;
    this.code = (short) code2;
  }

  @Override
  public final String toString() {
    return this.port + " " + this.code;
  }
}
