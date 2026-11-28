package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnApplyEntityCollisionHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoPush;

public class OnApplyEntityCollisionListener extends OnApplyEntityCollisionHook {
  private final EventDispatchGuard eventDispatchGuard;
  public NoPush noPush;

  public OnApplyEntityCollisionListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noPush = moduleManager.noPush;
    onApplyEntityCollisionHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.noPush != null && this.noPush.initialized) {
        return this.noPush.matchesObject5(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.noPush, exception);
    }

    return false;
  }
}
