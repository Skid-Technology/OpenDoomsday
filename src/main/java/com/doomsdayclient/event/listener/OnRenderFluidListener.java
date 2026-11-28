package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnRenderFluidHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;

public class OnRenderFluidListener extends OnRenderFluidHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public OnRenderFluidListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    onRenderFluidHook = this;
  }

  @Override
  public boolean matchesObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);
    if (this.xray != null && this.xray.initialized) {
      try {
        return this.xray.matchesObject(value, value2, value3, value4, value5);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
      }
    }

    return false;
  }
}
