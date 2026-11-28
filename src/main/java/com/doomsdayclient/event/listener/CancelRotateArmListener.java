package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CancelRotateArmHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.collections.FastArrayList;

public class CancelRotateArmListener extends CancelRotateArmHook {
  public final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Freecam freecam;

  public CancelRotateArmListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    cancelRotateArmHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);

    try {
      if (this.freecam != null && this.freecam.initialized) {
        return this.freecam.isActive();
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
    }

    return false;
  }
}
