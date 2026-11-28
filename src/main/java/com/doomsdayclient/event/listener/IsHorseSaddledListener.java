package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsHorseSaddledHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.EntityControl;
import com.doomsdayclient.util.collections.FastArrayList;

public class IsHorseSaddledListener extends IsHorseSaddledHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public EntityControl entityControl;

  public IsHorseSaddledListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.entityControl = moduleManager.entityControl;
    isHorseSaddledHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.entityControl != null && this.entityControl.initialized) {
        return this.entityControl.matchesObject6(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.entityControl, exception);
    }

    return false;
  }
}
