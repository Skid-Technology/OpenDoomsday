package com.doomsdayclient.lib.asm;

public abstract class SignatureVisitor {
  public final int index;
  public final int count;
  public final String string;
  public final String string2;
  public final String string3;
  public final long address;
  public int size;

  public SignatureVisitor(
      int index2, int count2, String string4, String string22, String string32, long address2) {
    this.index = index2;
    this.count = count2;
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.address = address2;
  }

  public final int getInt() {
    if (this.size == 0) {
      this.size = Type.findInt(this.string3);
    }

    return this.size;
  }
}
