package com.doomsdayclient.jvm;

import java.util.Arrays;

public final class VmSymbolLookup {
  private static int index = 10;
  private static int count = 16;
  public long[] longs;
  public long[] longs2;
  private int size = 0;
  private int length = 0;

  public VmSymbolLookup() {
    this.longs = new long[index];
    this.longs2 = new long[index];
    this.size = 0;
    this.length = index;
  }

  public final void applyLong(long longValue, long longValue2) {
    if (this.size == this.length) {
      int length2 = this.longs.length + count;
      if (this.length != 0) {
        this.longs = Arrays.copyOf(this.longs, length2);
        this.longs2 = Arrays.copyOf(this.longs2, length2);
      } else {
        this.longs = new long[length2];
      }

      this.length = length2;
    }

    this.longs[this.size] = longValue;
    this.longs2[this.size] = longValue2;
    this.size++;
  }

  public final int getSize() {
    return this.size;
  }
}
