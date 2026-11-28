package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSeA;

public class GameScreenStateAccess1_21_9 extends GameScreenStateAccess {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();

  @Override
  public Object getObject() {
    return this.mcMA.MC_FIELDFA;
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcMA.MC_METHODRA().MC_METHODSA(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASSeA screen;
    if ((screen = MC_CLASSMA.MC_METHODCA().MC_FIELDFA) != null) {
      screen.MC_METHODTA(MC_CLASSMA.MC_METHODCA(), screen.MC_FIELDGA, screen.MC_FIELDHA);
    }
  }
}
