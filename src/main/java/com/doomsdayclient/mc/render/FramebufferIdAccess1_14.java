package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSfB;

public class FramebufferIdAccess1_14 extends FramebufferIdAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSfB) framebuffer).MC_FIELDqB;
  }
}
