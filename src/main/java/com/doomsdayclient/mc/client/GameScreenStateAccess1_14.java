package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;

public class GameScreenStateAccess1_14 extends GameScreenStateAccess {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public Object getObject() {
    return this.mcCA.MC_FIELDCC;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcCA.MC_FIELDAA.MC_METHODDA(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSHA currentScreen;
    if ((currentScreen = MC_CLASSCA.MC_METHODCA().MC_FIELDCC) != null) {
      currentScreen.MC_METHODgD(
          MC_CLASSCA.MC_METHODCA(), currentScreen.MC_FIELDBA, currentScreen.MC_FIELDCA);
    }
  }
}
