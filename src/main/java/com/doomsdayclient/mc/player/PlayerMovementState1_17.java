package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSAA;

public class PlayerMovementState1_17 extends PlayerMovementState {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public boolean isActive() {
    return (this.mcAA.MC_FIELDWA != null
        && this.mcAA.MC_FIELDiB != null
        && this.mcAA.MC_FIELDiB.MC_METHODEP(
            this.mcAA.MC_FIELDWA.MC_METHODCP(), this.mcAA.MC_FIELDWA.MC_METHODDP()));
  }
}
