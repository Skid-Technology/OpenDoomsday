package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class ConstantPoolStruct {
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
  public final int x;
  public final int y;
  public final int z;

  public ConstantPoolStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CONSTANTPOOL);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_TAGS).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CACHE).address;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.STR_POOL_HOLDER).address;
    this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_OPERANDS).address;
    this.ticks = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LENGTH).address;
    int capacity2 = 0;

    try {
      capacity2 =
          (int) vmTypeRegistry.getVmStructField(StringTable.STR_RESOLVED_REFERENCES).address;
    } catch (Exception exception) {
    }

    this.capacity = capacity2;
    capacity2 = 0;

    try {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_REFERENCE_MAP).address;
    } catch (Exception exception2) {
    }

    this.offset = capacity2;
    capacity2 = 0;

    try {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_RESOLVED_KLASSES).address;
    } catch (Exception exception3) {
    }

    this.delay = capacity2;
    this.z = vmTypeRegistry.index;
    capacity2 = 0;

    try {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MINOR_VERSION).address;
    } catch (Exception exception4) {
    }

    this.color = capacity2;
    capacity2 = 0;

    try {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MAJOR_VERSION).address;
    } catch (Exception exception5) {
    }

    this.width = capacity2;
    capacity2 = 0;

    try {
      capacity2 =
          (int) vmTypeRegistry.getVmStructField(StringTable.STR_GENERIC_SIGNATURE_INDEX).address;
    } catch (Exception exception6) {
    }

    this.height = capacity2;
    capacity2 = 0;

    try {
      capacity2 =
          (int) vmTypeRegistry.getVmStructField(StringTable.STR_SOURCE_FILE_NAME_INDEX).address;
    } catch (Exception exception7) {
    }

    this.x = capacity2;
    if (UnsafeMemory.getInt() == 8) {
      this.y = this.z - hotSpotVmStructs.count;
    } else {
      this.y = 0;
    }
  }
}
