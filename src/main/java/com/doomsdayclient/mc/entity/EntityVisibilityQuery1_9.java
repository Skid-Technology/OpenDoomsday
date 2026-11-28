package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASS9C;

public class EntityVisibilityQuery1_9 extends EntityVisibilityQuery {
  @Override
  public boolean matchesObject(Object blockChest) {
    return (((MC_CLASS5C) blockChest).MC_FIELDrE == MC_CLASS9C.MC_FIELDsE);
  }
}
