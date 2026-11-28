package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class ExceptionTableWriter extends VmStructAccessor {
  public ExceptionTableWriter(long address2, HotSpotVmStructs hotSpotVmStructs2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final void setInt(int intValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.methodCountersStruct.count, intValue);
  }

  public final void applyInt(int intValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.methodCountersStruct.index, intValue);
  }
}
