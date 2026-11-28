package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSVC;

public class GameScreenStateAccess1_21_4 extends GameScreenStateAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();

  @Override
  public Object getObject() {
    return this.mcIA.MC_FIELDfC;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcIA.MC_METHOD8A().MC_METHODLG(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSVC screen;
    if ((screen = MC_CLASSIA.MC_METHODDA().MC_FIELDfC) != null) {
      screen.MC_METHODMG(MC_CLASSIA.MC_METHODDA(), screen.MC_FIELDgC, screen.MC_FIELDhC);
    }
  }
}
