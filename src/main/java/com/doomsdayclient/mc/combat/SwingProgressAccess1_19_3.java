package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;

public class SwingProgressAccess1_19_3 extends SwingProgressAccess {
  @Override
  public float createFloat(Object livingEntity, float floatValue) {
    MC_CLASSFA livingEntity2 = (MC_CLASSFA) livingEntity;
    return MC_CLASSGA.MC_METHODDA(floatValue, livingEntity2.MC_FIELDDA, livingEntity2.MC_FIELDEA);
  }

  @Override
  public float computeFloat(Object livingEntity, float floatValue) {
    MC_CLASSFA livingEntity2;
    return (livingEntity2 = (MC_CLASSFA) livingEntity).MC_FIELDFA
        - livingEntity2.MC_FIELDEA * (1.0F - floatValue);
  }
}
