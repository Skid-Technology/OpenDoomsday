package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class JarEntryClassSource extends VmStructAccessor {
  public JarEntryClassSource(long address2, HotSpotVmStructs hotSpotVmStructs2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final Object readObject() {
    long address2;
    if (super.hotSpotVmStructs.instanceKlassStruct.enabled) {
      long sum = super.address + super.hotSpotVmStructs.classLoaderDataStruct.index;
      address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      address2 = super.address + super.hotSpotVmStructs.classLoaderDataStruct.index;
    }

    return address2 == 0L ? null : super.hotSpotVmStructs.getObject(address2);
  }
}
