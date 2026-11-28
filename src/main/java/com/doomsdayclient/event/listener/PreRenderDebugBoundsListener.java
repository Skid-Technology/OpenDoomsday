package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreRenderDebugBoundsHook;
import com.doomsdayclient.module.combat.Hitboxes;

public class PreRenderDebugBoundsListener extends PreRenderDebugBoundsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Hitboxes hitboxes;

  public PreRenderDebugBoundsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.hitboxes = doomsDay.moduleManager.hitboxes;
    preRenderDebugBoundsHook = this;
  }

  @Override
  public void applyObject(Object value, Object value2, Object value3) {
    HookProfiler.setObject(this);
    if (this.hitboxes != null && this.hitboxes.initialized) {
      try {
        this.hitboxes.applyObject(value, value2, value3);
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.hitboxes, exception);
      }
    }
  }
}
