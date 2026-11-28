package com.doomsdayclient.module.render.esp;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSJA;

public class ESPPredicate implements Predicate {
  public static ESPPredicate eSPPredicate = new ESPPredicate();

  @Override
  public boolean apply(Object entity) {
    return (entity != null && ((MC_CLASSJA) entity).MC_METHODuD());
  }
}
