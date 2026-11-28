package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.ViewFrustrumPreUpdateChunkPositionsHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;

public class ViewFrustrumPreUpdateChunkPositionsListener
    extends ViewFrustrumPreUpdateChunkPositionsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Freecam freecam;

  public ViewFrustrumPreUpdateChunkPositionsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    viewFrustrumPreUpdateChunk = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    if (this.freecam != null && this.freecam.initialized) {
      try {
        return this.freecam.matchesObject5(value);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
      }
    }

    return false;
  }
}
