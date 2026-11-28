package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSyA;

public class TargetEntityComparator1_9 extends TargetEntityComparator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public double getDouble(MC_CLASSJA entity) {
    if (this.mcAA.MC_METHODnC() == null) {
      return 0.0;
    } else {
      MC_CLASSyA vec3d;
      double difference =
          (vec3d = MC_CLASSMC.MC_METHOD5E(this.mcAA.MC_METHODnC(), super.x)).MC_FIELDGC
              - entity.MC_FIELDnC;
      double sum = vec3d.MC_FIELDHC - entity.MC_FIELDoC + entity.MC_FIELDrC + 0.3;
      double difference2 = vec3d.MC_FIELDIC - entity.MC_FIELDpC;
      return difference * difference + sum * sum + difference2 * difference2;
    }
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSJA) entity2), this.getDouble((MC_CLASSJA) entity));
  }
}
