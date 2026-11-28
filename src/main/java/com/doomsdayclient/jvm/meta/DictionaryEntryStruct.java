package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class DictionaryEntryStruct {
  private int index;

  public DictionaryEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_DICTIONARYENTRY);
    int index2 = 0;

    try {
      index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LOADER_DATA).address;
    } catch (Exception exception) {
    }

    this.index = index2;
  }
}
