package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.VisGraphGetVisibleFacingHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.collections.FastArrayList;

public class VisGraphGetVisibleFacingListener extends VisGraphGetVisibleFacingHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Freecam freecam;

  public VisGraphGetVisibleFacingListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    visGraphGetVisibleFacingHo = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.freecam != null && this.freecam.initialized) {
      try {
        return this.freecam.createObjectArray(value, value2);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception);
      }
    }

    return null;
  }
}
