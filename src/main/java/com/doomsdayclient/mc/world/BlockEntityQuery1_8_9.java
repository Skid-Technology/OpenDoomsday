package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSkA;

public class BlockEntityQuery1_8_9 extends BlockEntityQuery {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(
      Object entityPlayerSP,
      Object worldClient,
      Object itemStack,
      Object blockPos,
      Object enumFacing,
      Object vec3,
      Object value) {
    MC_CLASSKA entityPlayerSP2 = (MC_CLASSKA) entityPlayerSP;
    MC_CLASSHA worldClient2 = (MC_CLASSHA) worldClient;
    MC_CLASSNA itemStack2 = (MC_CLASSNA) itemStack;
    MC_CLASSFA blockPos2 = (MC_CLASSFA) blockPos;
    MC_CLASSaA enumFacing2 = (MC_CLASSaA) enumFacing;
    MC_CLASSkA vec32 = (MC_CLASSkA) vec3;
    return this.mcAA.MC_FIELDKA.MC_METHODaA(
        entityPlayerSP2, worldClient2, itemStack2, blockPos2, enumFacing2, vec32);
  }
}
