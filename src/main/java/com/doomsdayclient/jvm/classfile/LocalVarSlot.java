package com.doomsdayclient.jvm.classfile;

public final class LocalVarSlot extends AbstractVarSlot {
  private int count;
  private int size;

  public LocalVarSlot(byte[] bytes2) {
    super(bytes2);
  }

  public final boolean isActive() {
    int intValue;
    if ((intValue = this.getByte() & 255) == 0) {
      return false;
    } else {
      if (intValue == 255) {
        this.count = this.count + this.getInt();
        this.size = this.size + this.getInt();
      } else {
        this.count += intValue >> 3;
        this.size += intValue & 7;
      }

      return true;
    }
  }

  public final int getCount() {
    return this.count;
  }

  public final int getSize() {
    return this.size;
  }
}
