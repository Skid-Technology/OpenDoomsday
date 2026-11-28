package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class PerfDataEntryStruct {
  public final int index;
  public final int count;
  private int size;
  private int length;
  private int capacity;
  private int offset;
  private int delay;
  public final int ticks;

  public PerfDataEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_PERFDATAENTRY);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ENTRY_LENGTH).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NAME_OFFSET).address;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_VECTOR_LENGTH).address;
    this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA_TYPE).address;
    this.capacity = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FLAGS2).address;
    this.offset = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA_UNITS).address;
    this.delay = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA_VARIABILITY).address;
    this.ticks = (int) vmTypeRegistry.getVmStructField(StringTable.STR_DATA_OFFSET).address;
  }
}
