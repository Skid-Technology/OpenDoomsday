package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;

public class PlayerMovementState1_14 extends PlayerMovementState {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean isActive() {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    return (this.mcAA.MC_FIELDFA != null
        && this.mcAA.MC_FIELDjA != null
        && this.mcAA.MC_FIELDjA.MC_METHODDP(
            (int) positionVec.MC_FIELDTA >> 4, (int) positionVec.MC_FIELDTA >> 4));
  }
}
