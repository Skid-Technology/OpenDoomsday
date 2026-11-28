package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSOA;

public class GameScreenStateAccess1_8 extends GameScreenStateAccess {
  @Override
  public Object getObject() {
    return MC_CLASSAA.MC_METHODAA().MC_FIELDiA;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(0L, KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSOA currentScreen;
    if ((currentScreen = MC_CLASSAA.MC_METHODAA().MC_FIELDiA) != null) {
      currentScreen.MC_METHODPH(
          MC_CLASSAA.MC_METHODAA(), currentScreen.MC_FIELDUA, currentScreen.MC_FIELDTA);
    }
  }
}
