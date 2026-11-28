package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoPush;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnPushOutOfBlocksListener extends OnPushOutOfBlocksHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoPush noPush;

  public OnPushOutOfBlocksListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noPush = moduleManager.noPush;
    onPushOutOfBlocksHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    if (this.noPush != null && this.noPush.initialized) {
      try {
        return this.noPush.isActive();
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noPush, exception);
      }
    }

    return false;
  }
}
