package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSoA;

public class PlayerMovementState1_8 extends PlayerMovementState {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean isActive() {
    return (this.mcAA.MC_FIELDDA != null
        && this.mcAA.MC_FIELDlA != null
        && this.mcAA.MC_FIELDlA.MC_METHODqJ(
            new MC_CLASSoA(this.mcAA.MC_FIELDDA.MC_FIELDoA, 0.0, this.mcAA.MC_FIELDDA.MC_FIELDqA)));
  }
}
