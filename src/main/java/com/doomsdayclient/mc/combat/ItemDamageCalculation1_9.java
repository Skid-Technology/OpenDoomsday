package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSyA;

public class ItemDamageCalculation1_9 extends ItemDamageCalculation {
  @Override
  public Object createObject(
      Object iBlockState, Object world, Object blockPos, Object vec3d, Object vec3d2) {
    return ((MC_CLASSqA) iBlockState)
        .MC_METHODiH(
            (MC_CLASSPA) world, (MC_CLASSoA) blockPos, (MC_CLASSyA) vec3d, (MC_CLASSyA) vec3d2);
  }
}
