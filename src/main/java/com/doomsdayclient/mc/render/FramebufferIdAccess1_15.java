package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSjA;

public class FramebufferIdAccess1_15 extends FramebufferIdAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSjA) framebuffer).MC_FIELDPA;
  }
}
