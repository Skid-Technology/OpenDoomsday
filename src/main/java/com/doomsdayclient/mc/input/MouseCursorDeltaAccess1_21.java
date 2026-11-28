package com.doomsdayclient.mc.input;

import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSpH;

public class MouseCursorDeltaAccess1_21 extends MouseCursorDeltaAccess {
  @Override
  public float getFloat(Object livingEntity) {
    return (float)
        MC_CLASSBD.MC_METHODvB(
            ((MC_CLASSeA) livingEntity).MC_METHODFP(MC_CLASSpH.MC_FIELDDH), 0.0, 1.0);
  }
}
