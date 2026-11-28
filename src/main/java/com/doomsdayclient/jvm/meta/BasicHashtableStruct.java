package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class BasicHashtableStruct {
  private int index;
  private int count;
  private int size;

  public BasicHashtableStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_BASICHASHTABLE_MTINTERNAL);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_TABLE_SIZE).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_BUCKETS).address;
    this.size =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_HASHTABLEBUCKET_MTINTERNAL).index;
  }
}
