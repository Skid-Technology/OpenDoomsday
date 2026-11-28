package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSpA;

public class SwingProgressAccess1_17 extends SwingProgressAccess {
  @Override
  public float createFloat(Object livingEntity, float floatValue) {
    MC_CLASSHA livingEntity2 = (MC_CLASSHA) livingEntity;
    return MC_CLASSpA.MC_METHODeB(floatValue, livingEntity2.MC_FIELDqA, livingEntity2.MC_FIELDrA);
  }

  @Override
  public float computeFloat(Object livingEntity, float floatValue) {
    MC_CLASSHA livingEntity2;
    return (livingEntity2 = (MC_CLASSHA) livingEntity).MC_FIELDsA
        - livingEntity2.MC_FIELDrA * (1.0F - floatValue);
  }
}
