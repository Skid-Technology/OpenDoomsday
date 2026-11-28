package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsPotionActiveHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.NoBadEffects;
import com.doomsdayclient.util.collections.FastArrayList;

public class IsPotionActiveListener extends IsPotionActiveHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoBadEffects noBadEffects;

  public IsPotionActiveListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noBadEffects = moduleManager.noBadEffects;
    isPotionActiveHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.noBadEffects != null && this.noBadEffects.initialized) {
      try {
        return this.noBadEffects.supportsObject(value, value2);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noBadEffects, exception);
      }
    }

    return false;
  }
}
