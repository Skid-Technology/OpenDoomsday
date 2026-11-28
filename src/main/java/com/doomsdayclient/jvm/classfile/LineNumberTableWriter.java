package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class LineNumberTableWriter extends VmStructAccessor {
  public LineNumberTableWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final long readLong() {
    if (super.hotSpotVmStructs.compiledMethodBlobStruct.size == 0) {
      long sum = super.address + super.hotSpotVmStructs.compiledMethodBlobStruct.length;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      long sum2 = super.address + super.hotSpotVmStructs.compiledMethodBlobStruct.size;
      return super.address + HotSpotVmStructs.UNSAFE.getInt(sum2);
    }
  }

  public final long getLong() {
    long sum = super.address + super.hotSpotVmStructs.compiledMethodBlobStruct.delay;
    return super.address + HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final void execute() {
    if (super.hotSpotVmStructs.compiledMethodBlobStruct.width != 0) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.compiledMethodBlobStruct.width, 128);
    }
  }
}
