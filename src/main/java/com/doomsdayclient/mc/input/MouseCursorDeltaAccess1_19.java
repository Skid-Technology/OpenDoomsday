package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSpA;

public class MouseCursorDeltaAccess1_19 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return MC_CLASSpA.MC_METHODyF(
        0.3F + MC_CLASSNC.MC_METHODxF((MC_CLASSHA) livingEntity), 0.0F, 1.0F);
  }
}
