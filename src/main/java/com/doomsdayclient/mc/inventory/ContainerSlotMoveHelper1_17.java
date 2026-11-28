package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSiA;

public class ContainerSlotMoveHelper1_17 extends ContainerSlotMoveHelper {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public Object createObject(Object localPlayer, Object interactionTarget2, int index) {
    MC_CLASSTA localPlayer2 = (MC_CLASSTA) localPlayer;
    MC_CLASSeA interactionTarget = (MC_CLASSeA) interactionTarget2;
    MC_CLASSfA interactionHand = MC_CLASSfA.MC_METHODpA()[index];
    return this.mcBA.MC_FIELDPA.MC_METHODqA(localPlayer2, interactionTarget, interactionHand);
  }

  @Override
  public Object createObject(
      Object localPlayer, Object clientLevel, int index, Object blockHitResult) {
    return this.mcBA.MC_FIELDPA.MC_METHODrA(
        (MC_CLASSTA) localPlayer,
        (MC_CLASSEA) clientLevel,
        MC_CLASSfA.MC_METHODpA()[index],
        (MC_CLASSiA) blockHitResult);
  }
}
