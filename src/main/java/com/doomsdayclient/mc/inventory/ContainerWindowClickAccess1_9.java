package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSoC;

public class ContainerWindowClickAccess1_9 extends ContainerWindowClickAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int index, Object entityPlayer) {
    this.mcAA.MC_FIELDkA.MC_METHODkF(
        intValue, intValue2, intValue3, MC_CLASSoC.MC_METHODjF()[index], (MC_CLASSNA) entityPlayer);
  }
}
