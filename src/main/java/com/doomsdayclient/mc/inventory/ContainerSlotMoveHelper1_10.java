package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSHA;

public class ContainerSlotMoveHelper1_10 extends ContainerSlotMoveHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(Object entityPlayerSP, Object worldClient, int index) {
    MC_CLASSBA entityPlayerSP2 = (MC_CLASSBA) entityPlayerSP;
    MC_CLASSCA worldClient2 = (MC_CLASSCA) worldClient;
    MC_CLASSHA enumHand = MC_CLASSHA.MC_METHODDA()[index];
    MC_CLASSDA heldItem = entityPlayerSP2.MC_METHODEA(enumHand);
    return this.mcAA.MC_FIELDAA.MC_METHODCA(entityPlayerSP2, worldClient2, heldItem, enumHand);
  }

  @Override
  public Object createObject(Object value, Object value2, int intValue, Object value3) {
    throw new ClientIllegalArgumentException();
  }
}
