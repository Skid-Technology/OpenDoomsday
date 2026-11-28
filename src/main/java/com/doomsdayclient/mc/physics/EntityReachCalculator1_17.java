package com.doomsdayclient.mc.physics;

import com.doomsdayclient.collections.SplittingStreamCollector;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;

public class EntityReachCalculator1_17 extends EntityReachCalculator {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public double createDouble(
      Object axis, Object aabb, Object splittingStreamCollector, double doubleValue) {
    MC_CLASSFA axis2 = (MC_CLASSFA) axis;
    MC_CLASSDA aabb2 = (MC_CLASSDA) aabb;
    SplittingStreamCollector splittingStreamCollector2 =
        (SplittingStreamCollector) splittingStreamCollector;
    return MC_CLASSGA.MC_METHODCA(axis2, aabb2, splittingStreamCollector2.getStream(), doubleValue);
  }
}
