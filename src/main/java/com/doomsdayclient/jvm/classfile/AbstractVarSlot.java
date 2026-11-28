package com.doomsdayclient.jvm.classfile;

public class AbstractVarSlot extends TypedSlot {
  public AbstractVarSlot(byte[] bytes2) {
    super(bytes2);
  }

  public final byte getByte() {
    return (byte) this.getShort();
  }

  public final int getInt() {
    int encoded = this.getShort();
    if (encoded >= 192) {
      int start = super.index - 1;
      int shift = 6;
      for (int index = 1; index <= 4; index++, shift += 6) {
        int next = super.bytes[start + index] & 255;
        encoded += next << shift;
        if (next < 192 || index == 4) {
          this.setIndex(start + index + 1);
          break;
        }
      }
    }
    return encoded >>> 1 ^ -(encoded & 1);
  }

  private short getShort() {
    short shortValue = (short) (super.bytes[super.index] & 255);
    super.index++;
    return shortValue;
  }
}
