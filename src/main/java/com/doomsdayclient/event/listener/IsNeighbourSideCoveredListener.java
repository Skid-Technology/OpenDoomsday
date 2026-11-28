package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsNeighbourSideCoveredHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;

public class IsNeighbourSideCoveredListener extends IsNeighbourSideCoveredHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public IsNeighbourSideCoveredListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    isNeighbourSideCoveredHook = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.findObject(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return null;
  }
}
