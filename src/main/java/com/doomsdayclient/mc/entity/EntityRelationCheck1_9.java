package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASSqA;

public class EntityRelationCheck1_9 extends EntityRelationCheck {
  @Override
  public boolean matchesObject(Object value, Object iBlockState) {
    return ((MC_CLASSqA) iBlockState).MC_METHODFD();
  }
}
