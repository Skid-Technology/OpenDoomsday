package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASSlE;
import net.minecraft.obf.MC_CLASSmB;

public class EntityReachCalculator1_18 extends EntityReachCalculator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public double createDouble(Object axis, Object aabb, Object items, double doubleValue) {
    MC_CLASSlE axis2 = (MC_CLASSlE) axis;
    MC_CLASSmB aabb2 = (MC_CLASSmB) aabb;
    return MC_CLASSZE.MC_METHODBP(axis2, aabb2, (Iterable) items, doubleValue);
  }
}
