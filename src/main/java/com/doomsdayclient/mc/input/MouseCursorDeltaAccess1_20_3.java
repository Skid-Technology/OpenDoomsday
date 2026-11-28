package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASS_A;

public class MouseCursorDeltaAccess1_20_3 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSAB.MC_METHODHB(
        0.3F + MC_CLASS_A.MC_METHODGB((MC_CLASSRA) livingEntity), 0.0F, 1.0F);
  }
}
