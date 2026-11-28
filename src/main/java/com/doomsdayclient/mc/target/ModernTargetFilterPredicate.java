package com.doomsdayclient.mc.target;

import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASSPA;

public class ModernTargetFilterPredicate implements Predicate {
  private final ModernTargetFilter modernTargetFilter;

  public ModernTargetFilterPredicate(ModernTargetFilter modernTargetFilter2) {
    this.modernTargetFilter = modernTargetFilter2;
  }

  @Override
  public boolean test(Object entity2) {
    MC_CLASSPA entity;
    if (this.modernTargetFilter.index < this.modernTargetFilter.count) {
      return false;
    } else if ((entity = (MC_CLASSPA) entity2) == ModernTargetFilter.mcAA.MC_FIELDFA) {
      if (this.modernTargetFilter.enabled) {
        return false;
      } else {
        return (!(this.modernTargetFilter.index < 5));
      }
    } else if (entity == this.modernTargetFilter.object) {
      return false;
    } else {
      return (!entity.MC_METHODVE()
          && entity.MC_METHODvD()
          && entity.MC_METHODWE()
          && entity.MC_METHODXI() != -112233);
    }
  }
}
