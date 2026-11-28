package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ClassLoaderDataStruct {
  public final int index;
  public final int count;
  public int size;

  public ClassLoaderDataStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CLASSLOADERDATA);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CLASS_LOADER).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEXT).address;

    try {
      this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_KLASSES).address;
    } catch (Exception exception) {
    }
  }
}
