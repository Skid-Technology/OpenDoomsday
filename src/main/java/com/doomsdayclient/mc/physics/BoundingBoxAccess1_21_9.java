package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSMA;

public class BoundingBoxAccess1_21_9 extends ModernBoundingBoxAccess1_21_5 {
  private MC_CLASSMA mcMA2 = MC_CLASSMA.MC_METHODHA();

  @Override
  public void updateObject(Object blockPos, Object direction) {
    this.mcMA2.MC_FIELDDA.MC_METHODmD((MC_CLASSDC) blockPos, (MC_CLASSEC) direction);
  }
}
