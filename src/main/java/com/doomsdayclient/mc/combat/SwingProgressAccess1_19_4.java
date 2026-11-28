package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSeA;

public class SwingProgressAccess1_19_4 extends SwingProgressAccess {
  @Override
  public float createFloat(Object livingEntity, float floatValue) {
    return ((MC_CLASSeA) livingEntity).MC_FIELDRH.MC_METHODNP(floatValue);
  }

  @Override
  public float computeFloat(Object livingEntity, float floatValue) {
    return ((MC_CLASSeA) livingEntity).MC_FIELDRH.MC_METHODOP(floatValue);
  }
}
