package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSAA;

public class AttackCooldown1_14 extends AttackCooldownAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public AttackCooldown1_14() {
    super.index = 1;
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDAA.MC_FIELDtK;
  }

  @Override
  public boolean isValid() {
    return false;
  }
}
