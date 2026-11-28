package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.charset.StandardCharsets;

public final class ClassDumpWriter extends VmStructAccessor {
  public ClassDumpWriter(long address2, HotSpotVmStructs hotSpotVmStructs2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final long getLong() {
    return super.address + super.hotSpotVmStructs.symbolStruct.count;
  }

  public final byte readByte(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.symbolStruct.count + intValue;
    return HotSpotVmStructs.UNSAFE.getByte(sum);
  }

  public final int readInt() {
    long sum = super.address + super.hotSpotVmStructs.symbolStruct.index;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public final byte[] readByteArray() {
    int count;
    byte[] byteValues = new byte[(count = this.readInt()) + 1];

    for (int byteValueIndex = 0; byteValueIndex < count; byteValueIndex++) {
      long sum = super.address + super.hotSpotVmStructs.symbolStruct.count + byteValueIndex;
      byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum);
    }

    return byteValues;
  }

  public final byte[] getByteArray() {
    byte[] byteValues = new byte[this.readInt()];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      long sum = super.address + super.hotSpotVmStructs.symbolStruct.count + byteValueIndex;
      byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum);
    }

    return byteValues;
  }

  public final ProtectedString getProtectedString() {
    byte[] bytes = this.getByteArray();
    ProtectedString text = new ProtectedString(bytes);
    UnsafeMemory.setByteArray(bytes);
    return text;
  }

  public static String readString(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    long sum = longValue + hotSpotVmStructs2.symbolStruct.index;
    byte[] byteValues = new byte[HotSpotVmStructs.UNSAFE.getShort(sum) & '\uffff'];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      sum = longValue + hotSpotVmStructs2.symbolStruct.count + byteValueIndex;
      byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum);
    }

    String text = new String(byteValues, StandardCharsets.UTF_8);
    UnsafeMemory.setByteArray(byteValues);
    return text;
  }

  public static byte[] readByteArray(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    long sum = longValue + hotSpotVmStructs2.symbolStruct.index;
    int count;
    byte[] byteValues = new byte[(count = HotSpotVmStructs.UNSAFE.getShort(sum) & '\uffff') + 1];

    for (int byteValueIndex = 0; byteValueIndex < count; byteValueIndex++) {
      sum = longValue + hotSpotVmStructs2.symbolStruct.count + byteValueIndex;
      byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum);
    }

    return byteValues;
  }

  @Override
  public final String toString() {
    byte[] bytes = this.getByteArray();
    String text = new String(bytes, StandardCharsets.UTF_8);
    UnsafeMemory.setByteArray(bytes);
    return text;
  }

  public final boolean matchesClassDumpWriter(ClassDumpWriter classDumpWriter) {
    if (classDumpWriter.address == super.address) {
      return true;
    } else {
      int intValue = this.readInt();
      int count;
      if ((count = classDumpWriter.readInt()) != intValue) {
        return false;
      } else {
        for (int index = 0; index < count; index++) {
          if (this.readByte(index) != classDumpWriter.readByte(index)) {
            return false;
          }
        }

        return true;
      }
    }
  }

  public final boolean readBoolean(byte[] bytes) {
    if (bytes.length != this.readInt()) {
      return false;
    } else {
      for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
        long sum = super.address + super.hotSpotVmStructs.symbolStruct.count + byteIndex;
        if (HotSpotVmStructs.UNSAFE.getByte(sum) != bytes[byteIndex]) {
          return false;
        }
      }

      return true;
    }
  }
}
