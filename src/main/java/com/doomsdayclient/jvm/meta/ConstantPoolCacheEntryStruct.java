package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ConstantPoolCacheEntryStruct {
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  public final int capacity;

  public ConstantPoolCacheEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry;
    if ((vmTypeRegistry =
            hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CONSTANTPOOLCACHEENTRY))
        == null) {
      this.index = 0;
      this.count = 0;
      this.size = 0;
      this.length = 0;
      this.capacity = 0;
    } else {
      this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INDICES).address;
      this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_F110).address;
      this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_F26).address;
      this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FLAGS).address;
      this.capacity = vmTypeRegistry.index;
    }
  }
}
