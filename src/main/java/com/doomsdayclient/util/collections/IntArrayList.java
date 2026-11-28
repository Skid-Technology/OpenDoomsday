package com.doomsdayclient.util.collections;

import java.util.Arrays;

public final class IntArrayList {
  private static int index = 10;
  private static int count = 16;
  private int[] ints;
  private int size = 0;
  private int length = 0;

  public IntArrayList() {
    this.ints = new int[index];
    this.size = 0;
    this.length = index;
  }

  public IntArrayList(int length2) {
    try {
      this.ints = new int[length2];
    } catch (NegativeArraySizeException negativeArraySizeException) {
      throw new IllegalArgumentException();
    }

    this.length = length2;
  }

  public final int getInt(int intIndex) {
    if (intIndex >= 0 && intIndex < this.size) {
      return this.ints[intIndex];
    } else {
      throw new IndexOutOfBoundsException();
    }
  }

  public final void setInt(int intValue) {
    if (this.size == this.length) {
      int length2 = this.ints.length + count;
      if (this.length != 0) {
        this.ints = Arrays.copyOf(this.ints, length2);
      } else {
        this.ints = new int[length2];
      }

      this.length = length2;
    }

    this.ints[this.size] = intValue;
    this.size++;
  }

  public final int getSize() {
    return this.size;
  }

  public final boolean matchesInt(int intValue) {
    for (int intIndex = 0; intIndex < this.size; intIndex++) {
      if (this.ints[intIndex] == intValue) {
        return true;
      }
    }

    return false;
  }

  @Override
  public final String toString() {
    String text = "[";

    for (int intIndex = 0; intIndex < this.size; intIndex++) {
      if (intIndex != 0) {
        text = text + " ";
      }

      text = text + this.ints[intIndex];
      if (intIndex != this.size - 1) {
        text = text + ",";
      }
    }

    return text + "]";
  }

  public final int[] getIntArray() {
    return Arrays.copyOf(this.ints, this.size);
  }

  public final void update() {
    this.size = 0;
  }
}
