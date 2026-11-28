package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ShortArrayStruct {
  private int index;
  public final int count;

  public ShortArrayStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_ARRAY_U2);
    this.index = 0;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA2).address;
  }
}
