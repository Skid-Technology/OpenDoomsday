package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSYD;

public class FramebufferAdapter26_2 extends MC_CLASSYD {
  public FramebufferAdapter26_2(
      String text, Object gpuFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(
        15,
        text,
        (MC_CLASSOD) gpuFormat,
        intValue,
        intValue2,
        1,
        intValue3,
        intValue4,
        GlFramebufferPool1_21_5.getMcbD());
  }
}
