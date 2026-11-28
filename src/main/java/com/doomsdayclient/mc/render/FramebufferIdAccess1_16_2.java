package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSjC;

public class FramebufferIdAccess1_16_2 extends FramebufferIdAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSjC) framebuffer).MC_METHODFI();
  }
}
