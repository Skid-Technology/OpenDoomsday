package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSWA;

public class InventorySlotFilter1_17 extends InventorySlotFilter {
  @Override
  public int getInt(Object options) {
    return ((MC_CLASSWA) options).MC_FIELDHA;
  }

  @Override
  public boolean matchesObject(Object options) {
    return ((MC_CLASSWA) options).MC_FIELDIA;
  }
}
