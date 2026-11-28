package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class KlassArrayStruct {
  private int index;
  public final int count;

  public KlassArrayStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_ARRAY_KLASS);
    this.index = 0;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA_0).address;
  }
}
