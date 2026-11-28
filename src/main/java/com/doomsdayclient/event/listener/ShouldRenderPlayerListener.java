package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.ShouldRenderPlayerHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;

public class ShouldRenderPlayerListener extends ShouldRenderPlayerHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Freecam freecam;

  public ShouldRenderPlayerListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    shouldRenderPlayerHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.freecam != null && this.freecam.initialized) {
      try {
        return this.freecam.supportsObject(value, value2);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
      }
    }

    return false;
  }
}
