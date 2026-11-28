package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class MethodResetAction extends VmStructAccessor {
  public MethodResetAction(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final void readValue() {
    long address2 = super.address;
    int count = HotSpotVmStructs.UNSAFE.getInt(address2);

    for (int index = 0; index < count; index++) {
      super.hotSpotVmStructs.writeLong(super.address + 4L + index, (byte) 0);
    }
  }
}
