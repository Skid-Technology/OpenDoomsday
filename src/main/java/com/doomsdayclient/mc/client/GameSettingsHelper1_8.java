package com.doomsdayclient.mc.client;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.module.ModuleManager;
import net.minecraft.obf.MC_CLASSAA;
import org.lwjgl.opengl.Display;

public class GameSettingsHelper1_8 extends GameSettingsHelper {
  public ModuleManager moduleManager;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public long address;
  public boolean enabled;

  @Override
  public void update() {
    boolean enabled2 = Display.isActive();
    if (this.enabled != enabled2) {
      if (!enabled2) {
        this.address = DoomsDay.getLong();
      }

      this.enabled = enabled2;
    }

    if (this.address != 0L && !enabled2 && DoomsDay.getLong() - this.address > 500L) {
      this.address = 0L;
      this.moduleManager.tick();
    }
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }
}
