package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostUpdateLightHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Brightness;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostUpdateLightListener extends PostUpdateLightHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Brightness brightness;

  public PostUpdateLightListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.brightness = moduleManager.brightness;
    postUpdateLightHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    if (this.brightness != null && this.brightness.initialized) {
      try {
        this.brightness.execute28();
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.brightness, exception);
      }
    }
  }
}
