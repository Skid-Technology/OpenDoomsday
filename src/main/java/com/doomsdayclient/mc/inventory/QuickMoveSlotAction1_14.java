package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSaD;

public class QuickMoveSlotAction1_14 extends QuickMoveSlotAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else {
      this.mcAA.MC_FIELDnA.MC_METHODJH(
          super.count,
          super.size,
          super.length,
          MC_CLASSaD.MC_METHODoJ()[super.capacity],
          (MC_CLASSGA) super.object);
      this.enabled = true;
      return false;
    }
  }
}
