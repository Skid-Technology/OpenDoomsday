package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSaC;

public class FramebufferIdAccess1_13 extends FramebufferIdAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSaC) framebuffer).MC_FIELDkI;
  }
}
