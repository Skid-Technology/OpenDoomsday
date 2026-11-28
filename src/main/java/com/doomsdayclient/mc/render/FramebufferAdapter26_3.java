package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASSjF;

public class FramebufferAdapter26_3 extends MC_CLASSdG {
  public FramebufferAdapter26_3(
      String text, Object gpuFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(
        15,
        text,
        (MC_CLASSjF) gpuFormat,
        intValue,
        intValue2,
        1,
        intValue3,
        intValue4,
        GlFramebufferPool26_1.getMcgG());
  }
}
