package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;

public final class CompiledMethodBlobStruct {
  private int index;
  private int count;
  public final int size;
  public final int length;
  private int capacity;
  private int offset;
  public final int delay;
  private int ticks;
  private int color;
  public final int width;
  private int height;

  public CompiledMethodBlobStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_NMETHOD);
    VmTypeRegistry vmTypeRegistry2 = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_CODEBLOB);
    this.count = (int) vmTypeRegistry2.getVmStructField(StringTable.STR_NAME2).address;
    this.ticks = (int) vmTypeRegistry2.getVmStructField(StringTable.STR_SIZE3).address;
    int size2 = 0;
    int length2 = 0;
    int capacity2 = 0;

    try {
      size2 = (int) vmTypeRegistry2.getVmStructField(StringTable.STR_CODE_OFFSET).address;
    } catch (Exception exception) {
      length2 = (int) vmTypeRegistry2.getVmStructField(StringTable.STR_CODE_BEGIN).address;
      capacity2 = (int) vmTypeRegistry2.getVmStructField(StringTable.STR_CODE_END).address;
    }

    this.size = size2;
    this.length = length2;
    this.capacity = capacity2;
    int index2 = 0;

    try {
      index2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_METHOD2).address;
    } catch (Exception exception2) {
      try {
        index2 =
            (int)
                hotSpotVmStructs
                    .getVmTypeRegistry(StringTable.STR_COMPILEDMETHOD)
                    .getVmStructField(StringTable.STR_METHOD2)
                    .address;
      } catch (Exception exception3) {
        ClientLog.applyThrowable(exception3);
      }
    }

    this.index = index2;
    this.offset = (int) vmTypeRegistry.getVmStructField(StringTable.STR_STUB_OFFSET).address;
    this.delay = (int) vmTypeRegistry.getVmStructField(StringTable.STR_OOPS_OFFSET).address;
    if (vmTypeRegistry.getVmStructField(StringTable.STR_LOCK_COUNT) != null) {
      this.width = (int) vmTypeRegistry.getVmStructField(StringTable.STR_LOCK_COUNT).address;
    } else {
      this.width = 0;
    }

    this.height = (int) vmTypeRegistry.getVmStructField(StringTable.STR_COMP_LEVEL).address;
    this.color = vmTypeRegistry.index;
  }
}
