package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSwA;

public class TargetEntityComparator1_14 extends TargetEntityComparator {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  public double getDouble(MC_CLASSOA entity) {
    MC_CLASSnA renderManager = this.mcCA.MC_METHOD7A();
    MC_CLASSwA positionVec = entity.MC_METHODnC();
    return renderManager.MC_FIELDZA == null
        ? 0.0
        : renderManager.MC_METHODiB(
            positionVec.MC_FIELDaA,
            positionVec.MC_FIELDbA + entity.MC_METHODOB() + 0.3,
            positionVec.MC_FIELDcA);
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSOA) entity2), this.getDouble((MC_CLASSOA) entity));
  }
}
