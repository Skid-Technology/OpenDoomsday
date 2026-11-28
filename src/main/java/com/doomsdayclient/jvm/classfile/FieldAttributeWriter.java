package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class FieldAttributeWriter extends VmStructAccessor {
  public FieldAttributeWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int readInt() {
    long address2 = super.address;
    return HotSpotVmStructs.UNSAFE.getInt(address2);
  }

  public final int readInt(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.shortArrayStruct.count + (intValue << 1);
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public final boolean matchesFieldAttributeWrit(FieldAttributeWriter fieldAttributeWriter) {
    if (fieldAttributeWriter == null) {
      return false;
    } else {
      int count = this.readInt();
      int intValue = fieldAttributeWriter.readInt();
      if (count != intValue) {
        return false;
      } else {
        for (int index = 0; index < count; index++) {
          if (this.readInt(index) != fieldAttributeWriter.readInt(index)) {
            return false;
          }
        }

        return true;
      }
    }
  }

  public final FieldAttributeWriter append() {
    long longValue =
        super.hotSpotVmStructs.getLong(
            super.hotSpotVmStructs.shortArrayStruct.count + (this.readInt() << 1));
    super.hotSpotVmStructs.writeLong(
        super.address,
        longValue,
        super.hotSpotVmStructs.shortArrayStruct.count + (this.readInt() << 1));
    return new FieldAttributeWriter(super.hotSpotVmStructs, longValue);
  }
}
