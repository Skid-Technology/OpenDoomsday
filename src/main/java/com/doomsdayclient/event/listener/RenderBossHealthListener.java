package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.RenderBossHealthHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.NoOverlay;
import com.doomsdayclient.util.collections.FastArrayList;

public class RenderBossHealthListener extends RenderBossHealthHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoOverlay noOverlay;

  public RenderBossHealthListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noOverlay = moduleManager.noOverlay;
    renderBossHealthHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    if (this.noOverlay != null && this.noOverlay.initialized) {
      try {
        return this.noOverlay.boss.isActive();
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noOverlay, exception);
      }
    }

    return false;
  }
}
