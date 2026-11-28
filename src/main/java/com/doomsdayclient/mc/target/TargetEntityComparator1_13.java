package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSwC;

public class TargetEntityComparator1_13 extends TargetEntityComparator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public double getDouble(MC_CLASSHA entity) {
    if (this.mcAA.MC_METHODvC() == null) {
      return 0.0;
    } else {
      MC_CLASS4A vec3d;
      double difference =
          (vec3d = MC_CLASSwC.MC_METHODQF(this.mcAA.MC_METHODvC(), super.x)).MC_FIELDDC
              - entity.MC_FIELDoC;
      double sum = vec3d.MC_FIELDEC - entity.MC_FIELDpC + entity.MC_FIELDsC + 0.3;
      double difference2 = vec3d.MC_FIELDFC - entity.MC_FIELDqC;
      return difference * difference + sum * sum + difference2 * difference2;
    }
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSHA) entity2), this.getDouble((MC_CLASSHA) entity));
  }
}
