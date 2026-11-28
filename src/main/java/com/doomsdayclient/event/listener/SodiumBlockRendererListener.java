package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SodiumBlockRendererHook;
import com.doomsdayclient.module.render.Xray;

public class SodiumBlockRendererListener extends SodiumBlockRendererHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public SodiumBlockRendererListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.xray = doomsDay.moduleManager.xray;
    sodiumBlockRendererHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.supportsObject(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return false;
  }
}
