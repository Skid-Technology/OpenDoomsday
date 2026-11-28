package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;

public class ContainerWindowClickAccess1_8_9 extends ContainerWindowClickAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, Object entityPlayer) {
    this.mcAA.MC_FIELDKA.MC_METHOD1B(
        intValue, intValue2, intValue3, intValue4, (MC_CLASSLA) entityPlayer);
  }
}
