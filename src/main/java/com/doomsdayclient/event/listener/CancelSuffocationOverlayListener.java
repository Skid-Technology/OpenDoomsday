package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CancelSuffocationOverlayHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.module.render.NoOverlay;
import com.doomsdayclient.util.collections.FastArrayList;

public class CancelSuffocationOverlayListener extends CancelSuffocationOverlayHook {
  public final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Freecam freecam;
  public NoOverlay noOverlay;

  public CancelSuffocationOverlayListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    this.noOverlay = moduleManager.noOverlay;
    cancelSuffocationOverlayHo = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);

    try {
      if (this.freecam != null && this.freecam.initialized) {
        return this.freecam.isActive3();
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
    }

    try {
      if (this.noOverlay != null && this.noOverlay.initialized) {
        return this.noOverlay.insideBlock.isActive();
      }
    } catch (Throwable exception2) {
      this.eventDispatchGuard.applyModuleFactory(this.noOverlay, exception2);
    }

    return false;
  }
}
