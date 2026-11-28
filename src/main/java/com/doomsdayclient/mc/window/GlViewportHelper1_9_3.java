package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASSnB;

public class GlViewportHelper1_9_3 extends GlViewportHelper {
  @Override
  public void applyObject(Object renderChunk, int intValue, int intValue2, int intValue3) {
    ((MC_CLASSnB) renderChunk).MC_METHODvC(intValue, intValue2, intValue3);
  }
}
