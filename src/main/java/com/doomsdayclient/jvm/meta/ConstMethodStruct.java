package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;

public final class ConstMethodStruct {
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  public final int capacity;
  public final int offset;
  public final int delay;
  public final int ticks;
  public final int color;
  public final int width;
  public final int height;
  private int x;
  public final int y;
  public final int z;

  public ConstMethodStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CONSTMETHOD);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CONSTANTS).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_STACKMAP_DATA).address;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CONSTMETHOD_SIZE).address;
    int length2 = 0;
    int capacity2 = 0;

    try {
      length2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FLAGS).address;
    } catch (Exception exception) {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.protectedString42).address;
    }

    this.length = length2;
    this.capacity = capacity2;
    this.offset = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CODE_SIZE).address;
    this.delay = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NAME_INDEX).address;
    this.ticks = (int) vmTypeRegistry.getVmStructField(StringTable.STR_SIGNATURE_INDEX).address;
    this.width = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MAX_STACK).address;
    this.height = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MAX_LOCALS).address;
    this.color = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHOD_IDNUM).address;
    this.x = (int) vmTypeRegistry.getVmStructField(StringTable.STR_SIZE_OF_PARAMETERS).address;
    length2 = 0;
    if (this.size - this.count == hotSpotVmStructs.count << 1) {
      length2 = this.count + hotSpotVmStructs.count;
    }

    this.y = length2;
    this.z = vmTypeRegistry.index;
  }
}
