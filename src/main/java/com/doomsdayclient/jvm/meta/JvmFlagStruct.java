package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class JvmFlagStruct {
  public final long address;
  public final long handle;
  public final int index;
  public final int count;
  private int size;
  public final int length;

  public JvmFlagStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry;
    if ((vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_FLAG)) == null) {
      vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_JVMFLAG);
    }

    this.address = vmTypeRegistry.getVmStructField(StringTable.STR_FLAGS2).address;
    this.handle = vmTypeRegistry.getVmStructField(StringTable.STR_NUMFLAGS).address;
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ADDR).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NAME2).address;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_TYPE2).address;
    this.length = vmTypeRegistry.index;
  }
}
