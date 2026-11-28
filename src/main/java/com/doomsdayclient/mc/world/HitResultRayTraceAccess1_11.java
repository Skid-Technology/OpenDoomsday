package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;

public class HitResultRayTraceAccess1_11 extends HitResultRayTraceAccess {
  @Override
  public Object createObject(Object world, Object blockPos, Object iBlockState) {
    return ((MC_CLASSqA) iBlockState).MC_METHODjH((MC_CLASSPA) world, (MC_CLASSoA) blockPos);
  }
}
