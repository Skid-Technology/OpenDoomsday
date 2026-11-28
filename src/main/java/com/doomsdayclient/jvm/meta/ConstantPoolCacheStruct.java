package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmStructField;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ConstantPoolCacheStruct {
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  public final int capacity;
  public final int offset;

  public ConstantPoolCacheStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry;
    if ((vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CONSTANTPOOLCACHE))
            .getVmStructField(StringTable.STR_LENGTH)
        != null) {
      this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LENGTH).address;
    } else {
      this.index = 0;
    }

    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CONSTANT_POOL).address;
    this.offset = vmTypeRegistry.index;
    int size2 = 0;

    try {
      size2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_RESOLVED_REFERENCES).address;
    } catch (Exception exception) {
    }

    this.size = size2;
    size2 = 0;

    try {
      size2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_REFERENCE_MAP).address;
    } catch (Exception exception2) {
    }

    this.length = size2;
    size2 = 0;
    VmStructField vmStructField;
    if ((vmStructField = vmTypeRegistry.getVmStructField(StringTable.STR_RESOLVED_INDY_ENTRIES))
        != null) {
      size2 = (int) vmStructField.address;
    }

    this.capacity = size2;
  }
}
