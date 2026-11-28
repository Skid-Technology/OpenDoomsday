package com.doomsdayclient.util.collections;

import java.util.Arrays;

public class ArrayFormatter {
  private static int index = 10;
  private static int count = 16;
  private byte[] bytes;
  private int size = 0;
  private int length = 0;

  public ArrayFormatter() {
    this.bytes = new byte[index];
    this.size = 0;
    this.length = index;
  }

  public final void update() {
    if (this.size == this.length) {
      int length2 = this.bytes.length + count;
      if (this.length != 0) {
        this.bytes = Arrays.copyOf(this.bytes, length2);
      } else {
        this.bytes = new byte[length2];
      }

      this.length = length2;
    }

    this.bytes[this.size] = 1;
    this.size++;
  }

  @Override
  public String toString() {
    String text = "[";

    for (int byteIndex = 0; byteIndex < this.size; byteIndex++) {
      if (byteIndex != 0) {
        text = text + " ";
      }

      text = text + this.bytes[byteIndex];
      if (byteIndex != this.size - 1) {
        text = text + ",";
      }
    }

    return text + "]";
  }

  public final byte[] getByteArray() {
    return Arrays.copyOf(this.bytes, this.size);
  }
}
