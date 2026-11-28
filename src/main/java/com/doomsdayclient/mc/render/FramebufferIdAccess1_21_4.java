package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSdA;

public class FramebufferIdAccess1_21_4 extends FramebufferIdAccess {
  @Override
  public int getInt(Object renderTarget) {
    return ((MC_CLASSdA) renderTarget).MC_METHOD6F();
  }
}
