package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class MethodCountersStruct {
  public final int index;
  public final int count;

  public MethodCountersStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_METHODCOUNTERS);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INVOCATION_COUNTER).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_BACKEDGE_COUNTER).address;
  }
}
