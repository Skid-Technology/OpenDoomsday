package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSZA;

public class MouseCursorDeltaAccess1_20_2 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return A.MC_METHODLB(0.3F + MC_CLASS0A.MC_METHODKB((MC_CLASSZA) livingEntity), 0.0F, 1.0F);
  }
}
