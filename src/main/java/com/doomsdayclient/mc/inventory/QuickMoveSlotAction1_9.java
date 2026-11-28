package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSoC;

public class QuickMoveSlotAction1_9 extends QuickMoveSlotAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else {
      this.mcAA.MC_FIELDkA.MC_METHODkF(
          super.count,
          super.size,
          super.length,
          MC_CLASSoC.MC_METHODjF()[super.capacity],
          (MC_CLASSNA) super.object);
      this.enabled = true;
      return false;
    }
  }
}
