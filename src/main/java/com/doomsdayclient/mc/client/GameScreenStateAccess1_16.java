package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSZA;

public class GameScreenStateAccess1_16 extends GameScreenStateAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object getObject() {
    return this.mcAA.MC_FIELDRA;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcAA.MC_METHODDA().MC_METHODEA(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSZA currentScreen;
    if ((currentScreen = MC_CLASSAA.MC_METHODAA().MC_FIELDRA) != null) {
      currentScreen.MC_METHODaJ(
          MC_CLASSAA.MC_METHODAA(), currentScreen.MC_FIELDfA, currentScreen.MC_FIELDgA);
    }
  }
}
