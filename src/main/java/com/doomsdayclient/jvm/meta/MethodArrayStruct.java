package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class MethodArrayStruct {
  private int index;
  public final int count;

  public MethodArrayStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_ARRAY_METHOD);
    this.index = 0;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA2).address;
  }
}
