package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNA;

public class ContainerSlotMoveHelper1_8_9 extends ContainerSlotMoveHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object createObject(Object entityPlayerSP, Object interactionTarget2, int intValue) {
    MC_CLASSKA entityPlayerSP2 = (MC_CLASSKA) entityPlayerSP;
    MC_CLASSIA interactionTarget = (MC_CLASSIA) interactionTarget2;
    MC_CLASSNA currentEquippedItem = entityPlayerSP2.MC_METHOD3B();
    return this.mcAA.MC_FIELDKA.MC_METHOD2B(
        entityPlayerSP2, interactionTarget, currentEquippedItem);
  }

  @Override
  public Object createObject(Object value, Object value2, int intValue, Object value3) {
    throw new ClientIllegalArgumentException();
  }
}
