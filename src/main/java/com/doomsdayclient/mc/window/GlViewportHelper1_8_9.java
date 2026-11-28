package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSZB;

public class GlViewportHelper1_8_9 extends GlViewportHelper {
  @Override
  public void applyObject(Object renderChunk, int intValue, int intValue2, int intValue3) {
    ((MC_CLASSZB) renderChunk).MC_METHODrC(new MC_CLASSFA(intValue, intValue2, intValue3));
  }
}
