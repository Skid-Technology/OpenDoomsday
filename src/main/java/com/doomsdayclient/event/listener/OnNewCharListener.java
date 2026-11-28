package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnNewCharEvent;
import com.doomsdayclient.module.ModuleManager;

public class OnNewCharListener extends OnNewCharEvent {
  public EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;

  public OnNewCharListener(DoomsDay doomsDay) {
    this.moduleManager = doomsDay.moduleManager;
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    onNewCharEvent = this;
  }

  @Override
  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    HookProfiler.setObject(this);

    try {
      if (this.moduleManager.clickGui != null && this.moduleManager.clickGui.initialized) {
        return this.moduleManager.clickGui.matchesLong(longValue, intValue, intValue2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.moduleManager.clickGui, exception);
    }

    try {
      if (this.moduleManager.terminal != null && this.moduleManager.terminal.initialized) {
        return this.moduleManager.terminal.matchesLong(longValue, intValue, intValue2);
      }
    } catch (Throwable exception2) {
      this.eventDispatchGuard.applyModuleFactory(this.moduleManager.terminal, exception2);
    }

    return false;
  }
}
