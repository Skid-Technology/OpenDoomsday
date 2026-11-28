package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASSwD;

public class EntityDataAccess1_13_1 extends EntityDataAccess1_13 {
  @Override
  public boolean isValid() {
    return (super.mcAA.MC_FIELDAA.MC_FIELDYG == MC_CLASSwD.MC_FIELDiG);
  }

  @Override
  public boolean isReady() {
    return (super.mcAA.MC_FIELDAA.MC_FIELDYG == MC_CLASSwD.MC_FIELDZG);
  }

  @Override
  public boolean isSupported() {
    return (super.mcAA.MC_FIELDAA.MC_FIELDYG == MC_CLASSwD.MC_FIELDjG);
  }
}
