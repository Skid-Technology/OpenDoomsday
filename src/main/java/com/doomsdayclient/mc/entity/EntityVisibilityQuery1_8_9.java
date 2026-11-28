package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASSPB;

public class EntityVisibilityQuery1_8_9 extends EntityVisibilityQuery {
  @Override
  public boolean matchesObject(Object blockChest) {
    return (((MC_CLASSPB) blockChest).MC_FIELDgB == 1);
  }
}
