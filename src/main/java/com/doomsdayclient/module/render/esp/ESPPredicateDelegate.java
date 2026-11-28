package com.doomsdayclient.module.render.esp;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSEA;

public class ESPPredicateDelegate implements Predicate {
  public static ESPPredicateDelegate eSPPredicateDelegate = new ESPPredicateDelegate();

  public boolean matchesMcEA(MC_CLASSEA entity) {
    return (entity != null && entity.MC_METHOD7A());
  }

  @Override
  public boolean apply(Object entity) {
    return this.matchesMcEA((MC_CLASSEA) entity);
  }
}
