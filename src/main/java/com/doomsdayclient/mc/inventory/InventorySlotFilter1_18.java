package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSUA;

public class InventorySlotFilter1_18 extends InventorySlotFilter {
  @Override
  public int getInt(Object options) {
    return ((MC_CLASSUA) options).MC_FIELDGA;
  }

  @Override
  public boolean matchesObject(Object options) {
    return ((MC_CLASSUA) options).MC_FIELDHA;
  }
}
