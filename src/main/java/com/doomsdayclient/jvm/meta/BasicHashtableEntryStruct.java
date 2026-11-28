package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class BasicHashtableEntryStruct {
  private int index;
  private int count;

  public BasicHashtableEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_BASICHASHTABLEENTRY_MTINTERNAL);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_HASH).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEXT).address;
  }
}
