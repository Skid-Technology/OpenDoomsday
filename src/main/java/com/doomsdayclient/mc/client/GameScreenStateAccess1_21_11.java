package com.doomsdayclient.mc.client;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASScA;

public class GameScreenStateAccess1_21_11 extends GameScreenStateAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object getObject() {
    return Vec3dAccess.getObject9();
  }

  @Override
  public boolean isActive() {
    return KeyboardDevice.matchesLong(
        this.mcAA.MC_METHODhB().MC_METHODiB(), KeyCode.keyNameRegistry23);
  }

  @Override
  public void execute() {
    MC_CLASScA screen;
    if ((screen = (MC_CLASScA) Vec3dAccess.getObject9()) != null) {
      screen.MC_METHODqO(screen.MC_FIELD9G, screen.MC_FIELD0G);
    }
  }
}
