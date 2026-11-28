package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSkA;

public class TargetEntityComparator1_8_9 extends TargetEntityComparator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public double getDouble(MC_CLASSEA entity) {
    if (this.mcAA.MC_METHODrA() == null) {
      return 0.0;
    } else {
      MC_CLASSkA vec3;
      double difference =
          (vec3 = MC_CLASSLB.MC_METHODzB(this.mcAA.MC_METHODrA(), super.x)).MC_FIELDuA
              - entity.MC_FIELDFB;
      double sum = vec3.MC_FIELDvA - entity.MC_FIELDGB + entity.MC_FIELD_A + 0.3;
      double difference2 = vec3.MC_FIELDwA - entity.MC_FIELDHB;
      return difference * difference + sum * sum + difference2 * difference2;
    }
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSEA) entity2), this.getDouble((MC_CLASSEA) entity));
  }
}
