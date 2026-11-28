package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;

public class QuickMoveSlotAction1_13 extends QuickMoveSlotAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else {
      this.mcAA.MC_FIELDnA.MC_METHODEG(
          super.count,
          super.size,
          super.length,
          MC_CLASS9C.MC_METHODwH()[super.capacity],
          (MC_CLASSKA) super.object);
      this.enabled = true;
      return false;
    }
  }
}
