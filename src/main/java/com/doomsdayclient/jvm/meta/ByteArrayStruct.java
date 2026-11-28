package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ByteArrayStruct {
  private int index;
  public final int count;
  public int size;

  public ByteArrayStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_ARRAY_U1);
    this.index = 0;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA2).address;
    this.size = vmTypeRegistry.index;
  }
}
