package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class InnerClassesAttributeWriter extends VmStructAccessor {
  public InnerClassesAttributeWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final long getLong() {
    return super.address + super.hotSpotVmStructs.byteArrayStruct.count;
  }

  public final int readInt() {
    long address2 = super.address;
    return HotSpotVmStructs.UNSAFE.getInt(address2);
  }

  public final int readInt(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.byteArrayStruct.count + intValue;
    return HotSpotVmStructs.UNSAFE.getByte(sum) & 0xFF;
  }

  public final byte readByte(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.byteArrayStruct.count + intValue;
    return HotSpotVmStructs.UNSAFE.getByte(sum);
  }

  public final int getInt(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.byteArrayStruct.count + intValue;
    int highByte = (HotSpotVmStructs.UNSAFE.getByte(sum) & 255) << 8;
    long sum2 = sum + 1L;
    return highByte | HotSpotVmStructs.UNSAFE.getByte(sum2) & 0xFF;
  }

  public final void applyInt(int intValue, int byteValue) {
    byte byteValue2 = (byte) (byteValue >> 8);
    byte byteValue3 = (byte) byteValue;
    long sum = super.address + super.hotSpotVmStructs.byteArrayStruct.count + intValue;
    super.hotSpotVmStructs.writeLong(sum, byteValue2);
    super.hotSpotVmStructs.writeLong(sum + 1L, byteValue3);
  }

  public final InnerClassesAttributeWriter append() {
    long longValue =
        super.hotSpotVmStructs.getLong(
            super.hotSpotVmStructs.byteArrayStruct.size + this.readInt());
    super.hotSpotVmStructs.writeLong(
        super.address, longValue, super.hotSpotVmStructs.byteArrayStruct.size + this.readInt());
    return new InnerClassesAttributeWriter(super.hotSpotVmStructs, longValue);
  }
}
