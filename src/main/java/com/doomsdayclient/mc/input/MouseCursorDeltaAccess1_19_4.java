package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;

public class MouseCursorDeltaAccess1_19_4 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSTB.MC_METHODEC(
        0.3F + MC_CLASSSB.MC_METHODDC((MC_CLASS5A) livingEntity), 0.0F, 1.0F);
  }
}
