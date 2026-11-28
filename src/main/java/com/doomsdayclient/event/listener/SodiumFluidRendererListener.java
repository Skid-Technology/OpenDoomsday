package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SodiumFluidRendererHook;
import com.doomsdayclient.module.render.Xray;

public class SodiumFluidRendererListener extends SodiumFluidRendererHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public SodiumFluidRendererListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.xray = doomsDay.moduleManager.xray;
    sodiumFluidRendererHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.checkObject(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return false;
  }
}
