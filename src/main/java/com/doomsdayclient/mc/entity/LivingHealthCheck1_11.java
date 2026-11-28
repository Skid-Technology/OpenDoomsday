package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASS8C;

public class LivingHealthCheck1_11 extends LivingHealthCheck {
  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASS8C;
  }
}
