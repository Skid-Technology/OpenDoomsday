package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SetMotionMultiplierHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoSlowDown;

public class SetMotionMultiplierListener extends SetMotionMultiplierHook {
  private final EventDispatchGuard eventDispatchGuard;
  public NoSlowDown noSlowDown;

  public SetMotionMultiplierListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noSlowDown = moduleManager.noSlowDown;
    setMotionMultiplierHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.noSlowDown != null && this.noSlowDown.initialized) {
        return this.noSlowDown.supportsObject(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.noSlowDown, exception);
    }

    return false;
  }
}
