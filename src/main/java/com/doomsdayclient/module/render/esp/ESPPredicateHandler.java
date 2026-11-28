package com.doomsdayclient.module.render.esp;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSPA;

public class ESPPredicateHandler implements Predicate {
  public static ESPPredicateHandler eSPPredicateHandler = new ESPPredicateHandler();

  @Override
  public boolean apply(Object entity) {
    MC_CLASSPA entity2;
    return (!(entity2 = (MC_CLASSPA) entity).MC_METHODVE() && entity2.MC_METHODWE());
  }
}
