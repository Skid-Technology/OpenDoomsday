package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSgA;

public class PlayerMovementState1_13 extends PlayerMovementState {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean isActive() {
    return (this.mcAA.MC_FIELDAA != null
        && this.mcAA.MC_FIELDjA != null
        && this.mcAA.MC_FIELDjA.MC_METHODXK(
            new MC_CLASSgA(this.mcAA.MC_FIELDAA.MC_FIELD2A, 0.0, this.mcAA.MC_FIELDAA.MC_FIELD4A)));
  }
}
