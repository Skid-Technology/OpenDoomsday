package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.RenderEntityHook;
import com.doomsdayclient.module.combat.Hitboxes;

public class RenderEntityListener extends RenderEntityHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Hitboxes hitboxes;

  public RenderEntityListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.hitboxes = doomsDay.moduleManager.hitboxes;
    renderEntityHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    byte byteValue = 0;
    if (this.hitboxes != null && this.hitboxes.initialized) {
      try {
        if (this.hitboxes.matchesObject5(value)) {
          byteValue = 1;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.hitboxes, exception);
      }
    }

    return ((byteValue != 0));
  }
}
