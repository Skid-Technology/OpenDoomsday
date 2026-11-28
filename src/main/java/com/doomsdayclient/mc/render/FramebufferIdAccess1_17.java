package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASS4A;

public class FramebufferIdAccess1_17 extends FramebufferIdAccess {
  @Override
  public int getInt(Object renderTarget) {
    return ((MC_CLASS4A) renderTarget).MC_METHODBG();
  }
}
