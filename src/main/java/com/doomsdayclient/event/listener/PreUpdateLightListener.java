package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreUpdateLightHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Brightness;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreUpdateLightListener extends PreUpdateLightHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Brightness brightness;

  public PreUpdateLightListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.brightness = moduleManager.brightness;
    preUpdateLightHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    if (this.brightness != null && this.brightness.initialized) {
      try {
        this.brightness.execute2();
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.brightness, exception);
      }
    }
  }
}
