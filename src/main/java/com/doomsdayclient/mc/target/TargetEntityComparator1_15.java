package com.doomsdayclient.mc.target;

import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;

public class TargetEntityComparator1_15 extends TargetEntityComparator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public double getDouble(MC_CLASSPA entity) {
    MC_CLASS2B renderManager = this.mcAA.MC_METHODxE();
    MC_CLASSMA positionVec = entity.MC_METHODmD();
    return renderManager.MC_FIELDBD == null
        ? 0.0
        : renderManager.MC_METHODzE(
            positionVec.MC_FIELDSA,
            positionVec.MC_FIELDTA + entity.MC_METHODoD() + 0.3,
            positionVec.MC_FIELDUA);
  }

  @Override
  public int compare(Object entity, Object entity2) {
    return Double.compare(
        this.getDouble((MC_CLASSPA) entity2), this.getDouble((MC_CLASSPA) entity));
  }
}
