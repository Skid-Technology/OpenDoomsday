package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsCurrentViewEntityHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;

public class IsCurrentViewEntityListener extends IsCurrentViewEntityHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Freecam freecam;

  public IsCurrentViewEntityListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    isCurrentViewEntityHook = this;
  }

  @Override
  public boolean[] getBooleanArray(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.freecam != null && this.freecam.initialized) {
        return this.freecam.getBooleanArray(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
    }

    return null;
  }
}
