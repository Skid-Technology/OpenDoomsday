package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;

public class HitResultRayTraceAccess1_10 extends HitResultRayTraceAccess {
  @Override
  public Object createObject(Object world, Object blockPos, Object iBlockState) {
    return ((MC_CLASSQA) iBlockState).MC_METHODPA((MC_CLASSNA) world, (MC_CLASSEA) blockPos);
  }
}
