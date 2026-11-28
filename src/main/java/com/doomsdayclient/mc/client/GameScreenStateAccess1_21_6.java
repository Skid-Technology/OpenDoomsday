package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSPB;

public class GameScreenStateAccess1_21_6 extends GameScreenStateAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();

  @Override
  public Object getObject() {
    return this.mcHA.MC_FIELDnB;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcHA.MC_METHOD2B().MC_METHOD3B(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSPB screen;
    if ((screen = MC_CLASSHA.MC_METHODBA().MC_FIELDnB) != null) {
      screen.MC_METHOD4B(MC_CLASSHA.MC_METHODBA(), screen.MC_FIELDfB, screen.MC_FIELDoB);
    }
  }
}
