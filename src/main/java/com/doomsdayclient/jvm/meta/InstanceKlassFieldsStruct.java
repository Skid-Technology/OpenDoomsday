package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class InstanceKlassFieldsStruct {
  public final int index;
  public final int count;
  private int size;
  public final int length;
  public final int capacity;
  private int offset;
  public final int delay;
  public final int ticks;
  public final int color;
  public final int width;
  public final int height;
  public final int x;
  public final int y;
  public final int z;
  public final int keyCode;
  public final int button;
  public final int slot;
  private int mode;
  private int state;
  public final int flags;
  private int limit;
  public final int step;
  public final int depth;
  public final int level;

  public InstanceKlassFieldsStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry =
        hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_INSTANCEKLASS);

    int index2;
    try {
      index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MISC_FLAGS).address;
    } catch (Exception exception) {
      try {
        index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MINOR_VERSION).address - 2;
      } catch (Exception exception2) {
        index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INIT_STATE).address + 3;
      }
    }

    this.index = index2;
    index2 = UnsafeMemory.getInt();

    int count2;
    try {
      count2 =
          hotSpotVmStructs.getNumber(StringTable.STR_INSTANCEKLASS_MISC_HAS_BEEN_REDEFI).intValue();
    } catch (Exception exception3) {
      if (index2 >= 21) {
        count2 = 1024;
      } else if (index2 == 8) {
        count2 = 128;
      } else {
        count2 = 512;
      }
    }

    this.count = count2;
    if (index2 <= 16) {
      this.size = 8;
    } else {
      this.size = 0;
    }

    this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHODS).address;
    this.capacity = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CONSTANTS).address;
    this.offset = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INIT_STATE).address;
    this.flags = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHODS_JMETHOD_IDS).address;
    this.step =
        (int) vmTypeRegistry.getVmStructField(StringTable.STR_BREAKPOINTS).address
            + hotSpotVmStructs.count;
    this.limit = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHOD_ORDERING).address;
    this.depth = this.step + hotSpotVmStructs.count;

    try {
      index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_VTABLE_LEN).address;
    } catch (Exception exception4) {
      index2 =
          (int)
              hotSpotVmStructs
                  .getVmTypeRegistry(StringTable.STR_KLASS)
                  .getVmStructField(StringTable.STR_VTABLE_LEN)
                  .address;
    }

    this.button = index2;
    this.slot = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ITABLE_LEN).address;
    int y2 = 0;

    try {
      y2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_GENERIC_SIGNATURE_INDEX).address;
    } catch (Exception exception5) {
    }

    this.y = y2;
    int z2 = 0;

    try {
      z2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_SOURCE_FILE_NAME_INDEX).address;
    } catch (Exception exception6) {
    }

    this.z = z2;
    this.keyCode = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INNER_CLASSES).address;
    int delay2 = 0;

    try {
      delay2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_JAVA_FIELDS_COUNT).address;
    } catch (Exception exception7) {
    }

    this.delay = delay2;
    int ticks2 = 0;
    index2 = 0;

    try {
      ticks2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FIELDS).address;
    } catch (Exception exception8) {
      index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FIELDINFO_STREAM).address;
    }

    this.ticks = ticks2;
    this.color = index2;
    this.width = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LOCAL_INTERFACES).address;
    int height2 = 0;

    try {
      height2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MINOR_VERSION).address;
    } catch (Exception exception9) {
    }

    this.height = height2;
    int x2 = 0;

    try {
      x2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_MAJOR_VERSION).address;
    } catch (Exception exception10) {
    }

    this.x = x2;
    int mode2 = 0;

    try {
      mode2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEST_MEMBERS).address;
    } catch (Exception exception11) {
    }

    this.mode = mode2;
    int state2 = 0;

    try {
      state2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEST_HOST_INDEX).address;
    } catch (Exception exception12) {
    }

    this.state = state2;
    this.level = vmTypeRegistry.index;
  }
}
