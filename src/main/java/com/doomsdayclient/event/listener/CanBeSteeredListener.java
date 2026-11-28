package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CanBeSteeredHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.EntityControl;
import com.doomsdayclient.util.collections.FastArrayList;

public class CanBeSteeredListener extends CanBeSteeredHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public EntityControl entityControl;

  public CanBeSteeredListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.entityControl = moduleManager.entityControl;
    canBeSteeredHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.entityControl != null && this.entityControl.initialized) {
        return this.entityControl.matchesObject5(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.entityControl, exception);
    }

    return false;
  }
}
