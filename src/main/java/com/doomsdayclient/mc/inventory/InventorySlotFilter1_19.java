package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSLD;

public class InventorySlotFilter1_19 extends InventorySlotFilter {
  @Override
  public int getInt(Object options) {
    return (Integer) ((MC_CLASSLD) options).MC_METHODlO().MC_METHODpG();
  }

  @Override
  public boolean matchesObject(Object options) {
    return (Boolean) ((MC_CLASSLD) options).MC_METHODmO().MC_METHODpG();
  }
}
