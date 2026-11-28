package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSVA;

public class TargetEntityComparator1_17 extends TargetEntityComparator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  public double getDouble(MC_CLASSVA entity) {
    MC_CLASS8A entityRenderDispatcher = this.mcAA.MC_METHODDI();
    MC_CLASSDA position = entity.MC_METHODjB();
    return entityRenderDispatcher.MC_FIELD8D == null
        ? 0.0
        : entityRenderDispatcher
            .MC_FIELD8D
            .MC_METHODEI()
            .MC_METHODuK(
                position.MC_FIELDlA,
                position.MC_FIELDmA + entity.MC_METHODYE() + 0.3,
                position.MC_FIELDnA);
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSVA) entity2), this.getDouble((MC_CLASSVA) entity));
  }
}
