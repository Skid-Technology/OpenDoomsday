package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class MethodStruct {
  public final int index;
  private int count;
  public final int size;
  private int length;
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
  public int slot;
  public final int mode;

  public MethodStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_METHOD);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CONSTMETHOD2).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHOD_DATA).address;
    this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_I2I_ENTRY).address;
    this.capacity =
        (int) vmTypeRegistry.getVmStructField(StringTable.STR_FROM_COMPILED_ENTRY).address;
    this.offset =
        (int) vmTypeRegistry.getVmStructField(StringTable.STR_FROM_INTERPRETED_ENTRY).address;
    this.delay = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CODE3).address;
    this.ticks = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHOD_COUNTERS).address;
    this.height = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ACCESS_FLAGS).address;
    this.width = (int) vmTypeRegistry.getVmStructField(StringTable.STR_VTABLE_INDEX).address;
    this.z = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INTRINSIC_ID).address;
    int color2 = 0;

    try {
      color2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ADAPTER).address;
    } catch (Exception exception) {
      if (this.height - this.ticks == hotSpotVmStructs.count << 1) {
        color2 = this.ticks + hotSpotVmStructs.count;
      }
    }

    this.color = color2;
    this.x = vmTypeRegistry.index;

    byte mode2;
    try {
      color2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_FLAGS).address;
      mode2 = 2;
    } catch (Exception exception2) {
      if (UnsafeMemory.getInt() >= 21) {
        color2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INTRINSIC_ID).address - 4;
        mode2 = 4;
      } else {
        color2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_INTRINSIC_ID).address + 1;
        mode2 = 1;
      }
    }

    this.mode = mode2;
    this.size = color2;
    int y2 = 32;

    try {
      y2 = hotSpotVmStructs.getNumber(StringTable.STR_METHOD_DONT_INLINE).intValue();
    } catch (Exception exception3) {
      if (UnsafeMemory.getInt() >= 21) {
        y2 = 4096;
      }
    }

    this.y = y2;
    int keyCode2 = 0;
    VmTypeRegistry vmTypeRegistry2 = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_NMETHOD);

    try {
      keyCode2 =
          (int) vmTypeRegistry2.getVmStructField(StringTable.STR_MARKED_FOR_DEOPTIMIZATION).address;
    } catch (Exception exception4) {
      try {
        keyCode2 = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CODEBLOB).index;
      } catch (Exception exception5) {
      }
    }

    this.keyCode = keyCode2;
    if (UnsafeMemory.getInt() == 21) {
      this.button = 104;
    } else {
      this.button = 0;
    }
  }
}
