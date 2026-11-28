package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.EventMarker;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GetFovModifierDoubleHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.StaticFOV;

public class GetFovModifierDoubleListener extends GetFovModifierDoubleHook {
  private final EventDispatchGuard eventDispatchGuard;
  public StaticFOV staticFOV;

  public GetFovModifierDoubleListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.staticFOV = moduleManager.staticFOV;
    getFovModifierDoubleHook = this;
  }

  @Override
  public double createDouble(double doubleValue, EventMarker eventMarker, boolean flag) {
    HookProfiler.setObject(this);

    try {
      if (this.staticFOV != null && this.staticFOV.initialized) {
        return this.staticFOV.createDouble(doubleValue, flag);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.staticFOV, exception);
    }

    return doubleValue;
  }
}
