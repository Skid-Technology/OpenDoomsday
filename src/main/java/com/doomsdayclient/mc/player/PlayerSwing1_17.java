package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSLB;

public class PlayerSwing1_17 extends PlayerSwingHandler {
  @Override
  public void applyObject(Object keyboardHandler, boolean flag) {
    ((MC_CLASSLB) keyboardHandler).MC_METHODHC(flag);
  }
}
