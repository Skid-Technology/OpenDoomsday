package com.doomsdayclient.jvm.meta;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmStructField;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;

public final class InstanceKlassStruct {
  public final int index;
  public final int count;
  private int size;
  private int length;
  public final int capacity;
  public final int offset;
  public final int delay;
  public final int ticks;
  public final boolean enabled;

  public InstanceKlassStruct(HotSpotVmStructs hotSpotVmStructs) {
    VmTypeRegistry vmTypeRegistry = hotSpotVmStructs.getVmTypeRegistry(StringTable.STR_KLASS);
    this.index = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NAME2).address;
    this.count = (int) vmTypeRegistry.getVmStructField(StringTable.STR_SUPER).address;
    this.size = (int) vmTypeRegistry.getVmStructField(StringTable.protectedString43).address;
    this.length = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEXT_SIBLING).address;
    this.offset = (int) vmTypeRegistry.getVmStructField(StringTable.STR_ACCESS_FLAGS).address;

    int ticks2;
    try {
      ticks2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_CLASS_LOADER_DATA).address;
    } catch (Exception exception) {
      ticks2 =
          (int)
              hotSpotVmStructs
                  .getVmTypeRegistry(StringTable.STR_INSTANCEKLASS)
                  .getVmStructField(StringTable.STR_CLASS_LOADER_DATA)
                  .address;
    }

    this.ticks = ticks2;
    VmStructField vmStructField = vmTypeRegistry.getVmStructField(StringTable.STR_JAVA_MIRROR);
    this.enabled = vmStructField.protectedString2.isValidProtectedString(StringTable.STR_OOPHANDLE);
    this.delay = (int) vmStructField.address;

    int capacity2;
    try {
      capacity2 = (int) vmTypeRegistry.getVmStructField(StringTable.STR_NEXT_LINK).address;
    } catch (Exception exception2) {
      capacity2 = this.length + (WindowsEnvironmentKeys.isValid() ? 4 : 8);
    }

    this.capacity = capacity2;
  }
}
