package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SodiumOcclusionCacheHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class SodiumOcclusionCacheListener extends SodiumOcclusionCacheHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public SodiumOcclusionCacheListener(DoomsDay doomsDay) {
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    sodiumOcclusionCacheHook = this;
  }

  @Override
  public boolean matchesBoolean(
      boolean flag, Object value, Object value2, Object value3, Object value4) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.matchesBoolean(flag, value, value2, value3, value4);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return flag;
  }
}
