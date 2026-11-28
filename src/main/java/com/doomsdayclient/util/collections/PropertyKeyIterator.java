package com.doomsdayclient.util.collections;

public final class PropertyKeyIterator {
  private long[] longs = new long[64];
  private int index;
  private int count;

  public final void setLong(long longValue) {
    if (this.index >= this.longs.length) {
      this.index = 0;
    }

    this.longs[this.index++] = longValue;
    if (this.count < this.longs.length) {
      this.count++;
    }
  }
}
