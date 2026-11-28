package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSUB;

public class MouseCursorDeltaAccess1_19_3 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSGA.MC_METHODDC(
        0.3F + MC_CLASSUB.MC_METHODCC((MC_CLASSFA) livingEntity), 0.0F, 1.0F);
  }
}
