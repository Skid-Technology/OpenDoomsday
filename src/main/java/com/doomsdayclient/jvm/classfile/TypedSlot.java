package com.doomsdayclient.jvm.classfile;

public class TypedSlot {
  public byte[] bytes;
  public int index;

  public TypedSlot(byte[] bytes2) {
    this.bytes = bytes2;
    this.index = 0;
  }

  public final void setIndex(int index2) {
    this.index = index2;
  }
}
