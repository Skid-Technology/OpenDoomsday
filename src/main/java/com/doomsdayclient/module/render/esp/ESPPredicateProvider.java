package com.doomsdayclient.module.render.esp;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSVA;

public class ESPPredicateProvider implements Predicate {
  public static ESPPredicateProvider eSPPredicateProvider = new ESPPredicateProvider();

  @Override
  public boolean apply(Object entity) {
    MC_CLASSVA entity2;
    return (!(entity2 = (MC_CLASSVA) entity).MC_METHODPF() && entity2.MC_METHODQF());
  }
}
