package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSnA;

public class FramebufferIdAccess1_21_2 extends FramebufferIdAccess {
  @Override
  public int getInt(Object renderTarget) {
    return ((MC_CLASSnA) renderTarget).MC_METHODoF();
  }
}
