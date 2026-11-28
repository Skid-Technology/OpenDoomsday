package com.doomsdayclient.mc.target;

import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASSVA;

public class LatestTargetFilterPredicate implements Predicate {
  private final LatestTargetFilter latestTargetFilter;

  public LatestTargetFilterPredicate(LatestTargetFilter latestTargetFilter2) {
    this.latestTargetFilter = latestTargetFilter2;
  }

  @Override
  public boolean test(Object entity2) {
    MC_CLASSVA entity;
    if (this.latestTargetFilter.index < this.latestTargetFilter.count) {
      return false;
    } else if ((entity = (MC_CLASSVA) entity2) == LatestTargetFilter.mcAA.MC_FIELDWA) {
      if (this.latestTargetFilter.enabled) {
        return false;
      } else {
        return (!(this.latestTargetFilter.index < this.latestTargetFilter.size));
      }
    } else if (entity == this.latestTargetFilter.object) {
      return false;
    } else {
      return (!entity.MC_METHODPF()
          && entity.MC_METHODzD()
          && entity.MC_METHODQF()
          && entity.MC_METHOD8B() != -112233);
    }
  }
}
