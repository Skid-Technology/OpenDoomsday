package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class ConstantPoolPatcher extends VmStructAccessor {
  public ConstantPoolPatcher(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int getInt() {
    return super.hotSpotVmStructs.getInt(
        super.address + super.hotSpotVmStructs.resolvedIndyEntryStruct.size);
  }

  public final int readInt() {
    return super.hotSpotVmStructs.getInt(
        super.address + super.hotSpotVmStructs.resolvedIndyEntryStruct.count);
  }

  public final void setConstantPoolPatche(ConstantPoolPatcher constantPoolPatche) {
    super.hotSpotVmStructs.writeLong(
        constantPoolPatche.address,
        super.address,
        super.hotSpotVmStructs.resolvedIndyEntryStruct.delay);
  }

  public final boolean readBoolean() {
    long address2 = super.address;
    return (HotSpotVmStructs.UNSAFE.getAddress(address2) != 0L);
  }
}
