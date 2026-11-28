package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.RenderWaterOverlayHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.NoOverlay;
import com.doomsdayclient.util.collections.FastArrayList;

public class RenderWaterOverlayListener extends RenderWaterOverlayHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoOverlay noOverlay;

  public RenderWaterOverlayListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noOverlay = moduleManager.noOverlay;
    renderWaterOverlayHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    if (this.noOverlay != null && this.noOverlay.initialized) {
      try {
        return this.noOverlay.water.isActive();
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noOverlay, exception);
      }
    }

    return false;
  }
}
