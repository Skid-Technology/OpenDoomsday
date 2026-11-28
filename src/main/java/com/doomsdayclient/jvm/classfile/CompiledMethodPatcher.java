package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class CompiledMethodPatcher extends VmStructAccessor {
  public CompiledMethodPatcher(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final long readLong() {
    long sum = super.address + super.hotSpotVmStructs.jvmFlagStruct.index;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final boolean readBoolean() {
    long longValue = this.readLong();
    return (HotSpotVmStructs.UNSAFE.getByte(longValue) != 0);
  }

  public final void setBoolean(boolean booleanValue) {
    if (booleanValue) {
      super.hotSpotVmStructs.writeLong(this.readLong(), (byte) 1);
    } else {
      super.hotSpotVmStructs.writeLong(this.readLong(), (byte) 0);
    }
  }
}
