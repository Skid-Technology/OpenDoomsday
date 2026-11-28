package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnIsAmbienOcclusionEnabledHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;

public class OnIsAmbienOcclusionEnabledListener extends OnIsAmbienOcclusionEnabledHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public OnIsAmbienOcclusionEnabledListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    onIsAmbienOcclusionEnabled = this;
  }

  @Override
  public boolean[] getBooleanArray() {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.getFlags();
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return null;
  }
}
