package com.doomsdayclient.mc.target;

import com.google.common.base.Predicate;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSNA;

public class LegacyTargetFilterPredicate implements Predicate {
  private final LegacyTargetFilter legacyTargetFilter;

  public LegacyTargetFilterPredicate(LegacyTargetFilter legacyTargetFilter2) {
    this.legacyTargetFilter = legacyTargetFilter2;
  }

  @Override
  public boolean apply(Object entity2) {
    MC_CLASSJA entity;
    if (this.legacyTargetFilter.count < this.legacyTargetFilter.size) {
      return false;
    } else if ((entity = (MC_CLASSJA) entity2) == LegacyTargetFilter.mcAA.MC_FIELDDA) {
      if (this.legacyTargetFilter.enabled) {
        return false;
      } else {
        return (!(this.legacyTargetFilter.count < 5));
      }
    } else if (entity == this.legacyTargetFilter.object) {
      return false;
    } else if (entity instanceof MC_CLASSNA && ((MC_CLASSNA) entity).MC_METHODiI()) {
      return false;
    } else {
      return (entity.MC_METHODRG() && entity.MC_METHODuD() && entity.MC_METHODPG() != -112233);
    }
  }
}
