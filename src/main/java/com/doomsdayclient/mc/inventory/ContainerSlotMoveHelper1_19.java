package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSFD;

public class ContainerSlotMoveHelper1_19 extends ContainerSlotMoveHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object createObject(Object localPlayer, Object value, int index) {
    MC_CLASSBA localPlayer2 = (MC_CLASSBA) localPlayer;
    MC_CLASSFD hand = MC_CLASSFD.MC_METHODuO()[index];
    return this.mcAA.MC_FIELDvB.MC_METHODvO(localPlayer2, hand);
  }

  @Override
  public Object createObject(Object localPlayer, Object value, int index, Object c) {
    return this.mcAA.MC_FIELDvB.MC_METHODwO(
        (MC_CLASSBA) localPlayer, MC_CLASSFD.MC_METHODuO()[index], (C) c);
  }
}
