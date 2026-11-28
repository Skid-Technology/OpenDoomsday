package com.doomsdayclient.lib.png;

public final class PngRowBuffer {
  public final byte[] bytes;
  public final int index;
  private int count;

  public PngRowBuffer(byte[] bytes2, int index2, int count2) {
    this.bytes = bytes2;
    this.index = index2;
    this.count = count2;
  }
}
