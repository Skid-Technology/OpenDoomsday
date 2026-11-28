package com.doomsdayclient.util.collections;

import java.util.Arrays;

public class ShortArrayList {
  private static int index = 10;
  private static int count = 16;
  private long[] longs;
  private int size = 0;
  private int length = 0;

  public ShortArrayList() {
    this.longs = new long[index];
    this.size = 0;
    this.length = index;
  }

  public ShortArrayList(byte byteValue) {
    try {
      this.longs = new long[2];
    } catch (RuntimeException exception) {
      throw new IllegalArgumentException();
    }

    this.length = 2;
  }

  public final long getLong(int longIndex) {
    if (longIndex >= 0 && longIndex < this.size) {
      return this.longs[longIndex];
    } else {
      throw new IndexOutOfBoundsException();
    }
  }

  public final void setLong(long longValue) {
    if (this.size == this.length) {
      int length2 = this.longs.length + count;
      if (this.length != 0) {
        this.longs = Arrays.copyOf(this.longs, length2);
      } else {
        this.longs = new long[length2];
      }

      this.length = length2;
    }

    this.longs[this.size] = longValue;
    this.size++;
  }

  public final void update() {
    if (this.size <= 0) {
      throw new IndexOutOfBoundsException();
    } else {
      this.size--;

      for (int longIndex = 0; longIndex < this.size; longIndex++) {
        if (longIndex >= 0) {
          this.longs[longIndex] = this.longs[longIndex + 1];
        }
      }
    }
  }

  public final int getSize() {
    return this.size;
  }

  @Override
  public String toString() {
    String text = "[";

    for (int longIndex = 0; longIndex < this.size; longIndex++) {
      if (longIndex != 0) {
        text = text + " ";
      }

      text = text + this.longs[longIndex];
      if (longIndex != this.size - 1) {
        text = text + ",";
      }
    }

    return text + "]";
  }

  public final long[] getLongArray() {
    return Arrays.copyOf(this.longs, this.size);
  }
}
