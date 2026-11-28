package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;

public class BlockEntityQuery1_10 extends BlockEntityQuery {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(
      Object entityPlayerSP,
      Object worldClient,
      Object itemStack,
      Object blockPos,
      Object enumFacing,
      Object vec3d,
      Object number) {
    MC_CLASSBA entityPlayerSP2 = (MC_CLASSBA) entityPlayerSP;
    MC_CLASSCA worldClient2 = (MC_CLASSCA) worldClient;
    MC_CLASSDA itemStack2 = (MC_CLASSDA) itemStack;
    MC_CLASSEA blockPos2 = (MC_CLASSEA) blockPos;
    MC_CLASSFA enumFacing2 = (MC_CLASSFA) enumFacing;
    MC_CLASSGA vec3d2 = (MC_CLASSGA) vec3d;
    if (number instanceof Number) {
      number = MC_CLASSHA.MC_METHODDA()[((Number) number).intValue()];
    }

    return this.mcAA.MC_FIELDAA.MC_METHODBA(
        entityPlayerSP2,
        worldClient2,
        itemStack2,
        blockPos2,
        enumFacing2,
        vec3d2,
        (MC_CLASSHA) number);
  }
}
