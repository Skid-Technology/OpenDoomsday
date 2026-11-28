package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnSoulSandEntityCollisionHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoSlowDown;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnSoulSandEntityCollisionListener extends OnSoulSandEntityCollisionHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoSlowDown noSlowDown;

  public OnSoulSandEntityCollisionListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noSlowDown = moduleManager.noSlowDown;
    onSoulSandEntityCollisionH = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    if (this.noSlowDown != null && this.noSlowDown.initialized) {
      try {
        return this.noSlowDown.matchesObject5(value);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noSlowDown, exception);
      }
    }

    return false;
  }
}
