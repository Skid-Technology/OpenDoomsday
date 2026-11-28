package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IsPushedEntityByWaterHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoPush;

public class IsPushedEntityByWaterListener extends IsPushedEntityByWaterHook {
  private final EventDispatchGuard eventDispatchGuard;
  public NoPush noPush;

  public IsPushedEntityByWaterListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noPush = moduleManager.noPush;
    isPushedEntityByWaterHook = this;
  }

  @Override
  public Object getObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.noPush != null && this.noPush.initialized) {
        return this.noPush.createObject(this, value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.noPush, exception);
    }

    return null;
  }
}
