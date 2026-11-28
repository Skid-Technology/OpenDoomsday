package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnSlowDownHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoSlowDown;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnSlowDownListener extends OnSlowDownHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoSlowDown noSlowDown;

  public OnSlowDownListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noSlowDown = moduleManager.noSlowDown;
    onSlowDownHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    if (this.noSlowDown != null && this.noSlowDown.initialized) {
      try {
        this.noSlowDown.execute2();
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noSlowDown, exception);
      }
    }
  }
}
