package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsInLavaHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.WaterWalk;

public class IsInLavaListener extends IsInLavaHook {
  private final EventDispatchGuard eventDispatchGuard;
  public WaterWalk waterWalk;

  public IsInLavaListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.waterWalk = moduleManager.waterWalk;
    isInLavaHook = this;
  }

  @Override
  public boolean[] getBooleanArray(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.waterWalk != null && this.waterWalk.initialized) {
        return this.waterWalk.getBooleanArray(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.waterWalk, exception);
    }

    return null;
  }
}
