package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSQC;

public class FramebufferIdAccess1_8 extends FramebufferIdAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSQC) framebuffer).MC_FIELDQI;
  }
}
