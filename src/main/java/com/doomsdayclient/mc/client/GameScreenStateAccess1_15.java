package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;

public class GameScreenStateAccess1_15 extends GameScreenStateAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public Object getObject() {
    return this.mcHA.MC_FIELDRA;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcHA.MC_METHOD6A().MC_METHOD7A(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSCA currentScreen;
    if ((currentScreen = MC_CLASSHA.MC_METHODMA().MC_FIELDRA) != null) {
      currentScreen.MC_METHOD4A(
          MC_CLASSHA.MC_METHODMA(), currentScreen.MC_FIELDAA, currentScreen.MC_FIELDBA);
    }
  }
}
