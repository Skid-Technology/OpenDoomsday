package com.doomsdayclient.mapping;

public class MappingPoolChunk {
  public final int index;
  public final int count;
  public final int size;
  public char[] chars;

  public MappingPoolChunk(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  public int getInt() {
    return this.size - this.count;
  }
}
