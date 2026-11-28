package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSyA;

public class BlockEntityQuery1_11 extends BlockEntityQuery {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(
      Object entityPlayerSP,
      Object worldClient,
      Object value,
      Object blockPos,
      Object enumFacing,
      Object vec3d,
      Object number) {
    MC_CLASSDA entityPlayerSP2 = (MC_CLASSDA) entityPlayerSP;
    MC_CLASSgA worldClient2 = (MC_CLASSgA) worldClient;
    MC_CLASSoA blockPos2 = (MC_CLASSoA) blockPos;
    MC_CLASS_A enumFacing2 = (MC_CLASS_A) enumFacing;
    MC_CLASSyA vec3d2 = (MC_CLASSyA) vec3d;
    if (number instanceof Number) {
      vec3d = MC_CLASSrB.MC_METHODmF()[((Number) number).intValue()];
    } else {
      vec3d = (MC_CLASSrB) number;
    }

    return this.mcAA.MC_FIELDkA.MC_METHOD5C(
        entityPlayerSP2, worldClient2, blockPos2, enumFacing2, vec3d2, (MC_CLASSrB) vec3d);
  }
}
