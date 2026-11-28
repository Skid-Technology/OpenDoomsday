package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSrC;

public class GameScreenStateAccess1_17 extends GameScreenStateAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public Object getObject() {
    return this.mcLA.MC_FIELDcC;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcLA.MC_METHODgC().MC_METHODRG(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSrC screen;
    if ((screen = MC_CLASSLA.MC_METHODBA().MC_FIELDcC) != null) {
      screen.MC_METHODSG(MC_CLASSLA.MC_METHODBA(), screen.MC_FIELDdC, screen.MC_FIELDeC);
    }
  }
}
