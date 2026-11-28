package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsAdjacentFluidSameAsHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;

public class IsAdjacentFluidSameAsListener extends IsAdjacentFluidSameAsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public IsAdjacentFluidSameAsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    isAdjacentFluidSameAsHook = this;
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.createObject(this, value, value2, value3, value4);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return null;
  }
}
