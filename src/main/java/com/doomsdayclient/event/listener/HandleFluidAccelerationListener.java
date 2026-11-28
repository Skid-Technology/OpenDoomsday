package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HandleFluidAccelerationHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.WaterWalk;

public class HandleFluidAccelerationListener extends HandleFluidAccelerationHook {
  private final EventDispatchGuard eventDispatchGuard;
  public WaterWalk waterWalk;

  public HandleFluidAccelerationListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.waterWalk = moduleManager.waterWalk;
    handleFluidAccelerationHoo = this;
  }

  @Override
  public boolean[] createBooleanArray(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.waterWalk != null && this.waterWalk.initialized) {
        return this.waterWalk.createBooleanArray(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.waterWalk, exception);
    }

    return null;
  }
}
