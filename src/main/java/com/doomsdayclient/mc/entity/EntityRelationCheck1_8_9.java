package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASSOA;

public class EntityRelationCheck1_8_9 extends EntityRelationCheck {
  @Override
  public boolean matchesObject(Object block, Object value) {
    return ((MC_CLASSOA) block).MC_METHODkA();
  }
}
