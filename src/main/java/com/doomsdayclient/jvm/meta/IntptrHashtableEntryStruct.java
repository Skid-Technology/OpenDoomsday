package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class IntptrHashtableEntryStruct {
  private int index;

  public IntptrHashtableEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_INTPTRHASHTABLEENTRY);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LITERAL).address;
  }
}
