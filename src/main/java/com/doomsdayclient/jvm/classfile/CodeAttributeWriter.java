package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmSymbolLookup;

public final class CodeAttributeWriter extends VmStructAccessor {
  public CodeAttributeWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int readInt() {
    long address2 = super.address;
    return HotSpotVmStructs.UNSAFE.getInt(address2);
  }

  public final MethodAttributeWriter readMethodAttributeWri(int intValue) {
    long sum =
        super.address
            + super.hotSpotVmStructs.methodArrayStruct.count
            + intValue * super.hotSpotVmStructs.count;
    return new MethodAttributeWriter(
        super.hotSpotVmStructs, HotSpotVmStructs.UNSAFE.getAddress(sum));
  }

  public final void applyVmSymbolLookup(
      VmSymbolLookup vmSymbolLookup, int intValue, MethodAttributeWriter methodAttributeWriter) {
    vmSymbolLookup.applyLong(
        super.address
            + super.hotSpotVmStructs.methodArrayStruct.count
            + intValue * super.hotSpotVmStructs.count,
        methodAttributeWriter.address);
  }

  public final void applyInt(int intValue, MethodAttributeWriter methodAttributeWriter) {
    super.hotSpotVmStructs.writeLong(
        super.address
            + super.hotSpotVmStructs.methodArrayStruct.count
            + intValue * super.hotSpotVmStructs.count,
        methodAttributeWriter.address);
  }
}
