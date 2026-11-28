package com.doomsdayclient.module.render.esp;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSHA;

public class ESPPredicateAdapter implements Predicate {
  public static ESPPredicateAdapter eSPPredicateAdapter = new ESPPredicateAdapter();

  @Override
  public boolean apply(Object entity) {
    return (entity != null && ((MC_CLASSHA) entity).MC_METHOD0D());
  }
}
