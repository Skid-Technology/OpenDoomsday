package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.ActiveRenderInfoIsThirdPersonHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.collections.FastArrayList;

public class ActiveRenderInfoIsThirdPersonListener extends ActiveRenderInfoIsThirdPersonHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public Freecam freecam;

  public ActiveRenderInfoIsThirdPersonListener(DoomsDay doomsDay) {
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    activeRenderInfoIsThirdPer = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.freecam != null && this.freecam.initialized) {
        return this.freecam.matchesObject6(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
    }

    return false;
  }
}
