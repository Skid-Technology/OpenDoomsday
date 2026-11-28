package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSAA;

public class AttackCooldown1_17 extends AttackCooldownAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  public AttackCooldown1_17() {
    super.index = 2;
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDxB.MC_FIELDyD;
  }

  @Override
  public boolean isValid() {
    return (this.mcAA.MC_FIELDWA != null
        && this.mcAA.MC_FIELDxB.MC_METHODaH().MC_METHOD8H()
        && this.mcAA.MC_FIELDWA.MC_METHOD9H());
  }
}
