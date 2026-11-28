package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSAA;

public class AttackCooldown1_8 extends AttackCooldownAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public AttackCooldown1_8() {
    super.index = 0;
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDAA.MC_FIELDdJ;
  }

  @Override
  public boolean isValid() {
    return false;
  }
}
