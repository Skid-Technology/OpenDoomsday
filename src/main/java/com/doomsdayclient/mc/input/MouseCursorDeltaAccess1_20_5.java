package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSRB;

public class MouseCursorDeltaAccess1_20_5 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSPB.MC_METHODdB(
        0.3F + MC_CLASSRB.MC_METHODcB((MC_CLASSRA) livingEntity), 0.0F, 1.0F);
  }
}
