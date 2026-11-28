package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSjA;

public class MouseCursorDeltaAccess1_20 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSGB.MC_METHODeB(
        0.3F + MC_CLASSFB.MC_METHODdB((MC_CLASSjA) livingEntity), 0.0F, 1.0F);
  }
}
