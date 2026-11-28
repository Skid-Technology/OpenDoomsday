package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class SymbolStruct {
  public final int index;
  public final int count;
  private int size;

  public SymbolStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_SYMBOL);
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_BODY).address;
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LENGTH).address;
    this.size = vmTypeRegistry.index;
  }
}
