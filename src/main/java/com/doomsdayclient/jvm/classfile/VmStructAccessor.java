package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class VmStructAccessor {
  public long address;
  public HotSpotVmStructs hotSpotVmStructs;

  public VmStructAccessor(HotSpotVmStructs hotSpotVmStructs2) {
    this.hotSpotVmStructs = hotSpotVmStructs2;
  }

  public final long getAddress() {
    return this.address;
  }
}
