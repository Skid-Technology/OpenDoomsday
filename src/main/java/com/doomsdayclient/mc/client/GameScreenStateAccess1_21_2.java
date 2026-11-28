package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSQC;

public class GameScreenStateAccess1_21_2 extends GameScreenStateAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();

  @Override
  public Object getObject() {
    return this.mcIA.MC_FIELDcC;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcIA.MC_METHODLB().MC_METHOD7F(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSQC screen;
    if ((screen = MC_CLASSIA.MC_METHODMA().MC_FIELDcC) != null) {
      screen.MC_METHOD8F(MC_CLASSIA.MC_METHODMA(), screen.MC_FIELDdC, screen.MC_FIELDeC);
    }
  }
}
