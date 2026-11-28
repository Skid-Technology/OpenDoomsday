package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ResolvedIndyEntryStruct {
  public final int index;
  public final int count;
  public final int size;
  private int length;
  private int capacity;
  private int offset;
  public final int delay;

  private ResolvedIndyEntryStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_RESOLVEDINDYENTRY);
    this.delay = vmTypeRegistry.index;
    this.index = 0;
    this.count = 8;
    this.length = 12;
    this.capacity = 14;
    this.offset = 15;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CPOOL_INDEX).address;
  }

  public static ResolvedIndyEntryStruct getResolvedIndyEntryS(HotSpotVmStructs hotSpotVmStructs) {
    return hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_RESOLVEDINDYENTRY) == null
        ? null
        : new ResolvedIndyEntryStruct(hotSpotVmStructs);
  }
}
