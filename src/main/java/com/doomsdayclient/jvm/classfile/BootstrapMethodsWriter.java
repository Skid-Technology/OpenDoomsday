package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class BootstrapMethodsWriter extends VmStructAccessor {
  public BootstrapMethodsWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int readInt() {
    long address2 = super.address;
    return HotSpotVmStructs.UNSAFE.getInt(address2);
  }

  public final void applyInt(int intValue, AnnotationAttributeWriter annotationAttributeWriter) {
    long sum =
        super.address
            + super.hotSpotVmStructs.klassArrayStruct.count
            + intValue * super.hotSpotVmStructs.count;
    if (annotationAttributeWriter == null) {
      super.hotSpotVmStructs.writeLong(sum, 0L);
    } else {
      super.hotSpotVmStructs.writeLong(sum, annotationAttributeWriter.address);
    }
  }

  public final ClassFileReconstructor readClassFileReconstru(int intValue) {
    long sum =
        super.address
            + super.hotSpotVmStructs.klassArrayStruct.count
            + intValue * super.hotSpotVmStructs.count;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ClassFileReconstructor(address2, super.hotSpotVmStructs);
  }

  private int getInt() {
    return super.hotSpotVmStructs.klassArrayStruct.count
        + this.readInt() * super.hotSpotVmStructs.count;
  }

  public final BootstrapMethodsWriter append() {
    long longValue = super.hotSpotVmStructs.getLong(this.getInt());
    super.hotSpotVmStructs.writeLong(super.address, longValue, this.getInt());
    return new BootstrapMethodsWriter(super.hotSpotVmStructs, longValue);
  }
}
