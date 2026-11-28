package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSrB;

public class ContainerSlotMoveHelper1_11 extends ContainerSlotMoveHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(Object entityPlayerSP, Object interactionTarget2, int index) {
    MC_CLASSDA entityPlayerSP2 = (MC_CLASSDA) entityPlayerSP;
    MC_CLASSPA interactionTarget = (MC_CLASSPA) interactionTarget2;
    MC_CLASSrB enumHand = MC_CLASSrB.MC_METHODmF()[index];
    return this.mcAA.MC_FIELDkA.MC_METHODlF(entityPlayerSP2, interactionTarget, enumHand);
  }

  @Override
  public Object createObject(Object value, Object value2, int intValue, Object value3) {
    throw new ClientIllegalArgumentException();
  }
}
