package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSkA;

public class ItemDamageCalculation1_8_9 extends ItemDamageCalculation {
  @Override
  public Object createObject(
      Object iBlockState, Object world, Object blockPos, Object vec3, Object vec32) {
    return ((MC_CLASSJA) iBlockState)
        .MC_METHODIA()
        .MC_METHODhC(
            (MC_CLASSIA) world, (MC_CLASSFA) blockPos, (MC_CLASSkA) vec3, (MC_CLASSkA) vec32);
  }
}
