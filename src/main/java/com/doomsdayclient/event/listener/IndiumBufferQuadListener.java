package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.IndiumBufferQuadHook;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class IndiumBufferQuadListener extends IndiumBufferQuadHook {
  public FastArrayList fastArrayList = new FastArrayList();
  private final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public IndiumBufferQuadListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.xray = doomsDay.moduleManager.xray;
    indiumBufferQuadHook = this;
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.containsObject(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return false;
  }
}
