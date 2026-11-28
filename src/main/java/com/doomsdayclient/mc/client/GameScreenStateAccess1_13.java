package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSaA;

public class GameScreenStateAccess1_13 extends GameScreenStateAccess {
  @Override
  public Object getObject() {
    return MC_CLASSAA.MC_METHODAA().MC_FIELDRA;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        MC_CLASSAA.MC_METHODAA().MC_FIELDUA.MC_METHODSA(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSaA currentScreen;
    if ((currentScreen = MC_CLASSAA.MC_METHODAA().MC_FIELDRA) != null) {
      currentScreen.MC_METHODsH(
          MC_CLASSAA.MC_METHODAA(), currentScreen.MC_FIELDeA, currentScreen.MC_FIELDfA);
    }
  }
}
