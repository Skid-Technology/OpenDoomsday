package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSgA;

public class ContainerSlotMoveHelper1_18 extends ContainerSlotMoveHelper {
  public MC_CLASSTA mcTA = MC_CLASSTA.MC_METHODGA();

  @Override
  public Object createObject(Object localPlayer, Object interactionTarget2, int index) {
    MC_CLASSPA localPlayer2 = (MC_CLASSPA) localPlayer;
    MC_CLASScA interactionTarget = (MC_CLASScA) interactionTarget2;
    MC_CLASSdA interactionHand = MC_CLASSdA.MC_METHODoA()[index];
    return this.mcTA.MC_FIELDOA.MC_METHODpA(localPlayer2, interactionTarget, interactionHand);
  }

  @Override
  public Object createObject(
      Object localPlayer, Object clientLevel, int index, Object blockHitResult) {
    return this.mcTA.MC_FIELDOA.MC_METHODqA(
        (MC_CLASSPA) localPlayer,
        (MC_CLASSRA) clientLevel,
        MC_CLASSdA.MC_METHODoA()[index],
        (MC_CLASSgA) blockHitResult);
  }
}
