package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HandleMaterialAccelerationHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.WaterWalk;

public class HandleMaterialAccelerationListener extends HandleMaterialAccelerationHook {
  private final EventDispatchGuard eventDispatchGuard;
  public WaterWalk waterWalk;

  public HandleMaterialAccelerationListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.waterWalk = moduleManager.waterWalk;
    handleMaterialAcceleration = this;
  }

  @Override
  public Object getObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.waterWalk != null && this.waterWalk.initialized) {
        return this.waterWalk.createObject(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.waterWalk, exception);
    }

    return null;
  }
}
