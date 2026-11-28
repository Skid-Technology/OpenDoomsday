package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSTC;

public class GameScreenStateAccess1_21_5 extends GameScreenStateAccess {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();

  @Override
  public Object getObject() {
    return this.mcMA.MC_FIELDFD;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcMA.MC_METHODCE().MC_METHODtF(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSTC screen;
    if ((screen = MC_CLASSMA.MC_METHODPA().MC_FIELDFD) != null) {
      screen.MC_METHODuF(MC_CLASSMA.MC_METHODPA(), screen.MC_FIELDGD, screen.MC_FIELDHD);
    }
  }
}
