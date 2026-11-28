package com.doomsdayclient.mc.target;

import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;

public class MidTargetFilterPredicate implements Predicate {
  private final MidTargetFilter midTargetFilter;

  public MidTargetFilterPredicate(MidTargetFilter midTargetFilter2) {
    this.midTargetFilter = midTargetFilter2;
  }

  @Override
  public boolean test(Object entity2) {
    MC_CLASSHA entity;
    if (this.midTargetFilter.index < this.midTargetFilter.count) {
      return false;
    } else if ((entity = (MC_CLASSHA) entity2) == MidTargetFilter.mcAA.MC_FIELDAA) {
      if (this.midTargetFilter.enabled) {
        return false;
      } else {
        return (!(this.midTargetFilter.index < 5));
      }
    } else if (entity == this.midTargetFilter.object) {
      return false;
    } else if (entity instanceof MC_CLASSKA && ((MC_CLASSKA) entity).MC_METHODEJ()) {
      return false;
    } else {
      return (entity.MC_METHODaD() && entity.MC_METHOD0D() && entity.MC_METHODoG() != -112233);
    }
  }
}
