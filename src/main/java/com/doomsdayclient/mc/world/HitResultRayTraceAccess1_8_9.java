package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;

public class HitResultRayTraceAccess1_8_9 extends HitResultRayTraceAccess {
  @Override
  public Object createObject(Object world, Object blockPos, Object iBlockState) {
    MC_CLASSJA iBlockState2;
    return (iBlockState2 = (MC_CLASSJA) iBlockState)
        .MC_METHODIA()
        .MC_METHODgC((MC_CLASSIA) world, (MC_CLASSFA) blockPos, iBlockState2);
  }
}
