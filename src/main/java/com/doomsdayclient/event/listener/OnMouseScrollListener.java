package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnMouseScrollHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnMouseScrollListener extends OnMouseScrollHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public ClickGui clickGui;
  public Terminal terminal;

  public OnMouseScrollListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.clickGui = moduleManager.clickGui;
    this.terminal = moduleManager.terminal;
    onMouseScrollHook = this;
  }

  @Override
  public boolean matchesLong(long longValue, double doubleValue, double doubleValue2) {
    HookProfiler.setObject(this);
    if (this.clickGui != null && this.clickGui.initialized) {
      try {
        if (this.clickGui.supportsLong(longValue, doubleValue, doubleValue2)) {
          return true;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.clickGui, exception);
      }
    }

    if (this.terminal != null && this.terminal.initialized) {
      try {
        if (this.terminal.supportsLong(longValue, doubleValue, doubleValue2)) {
          return true;
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.terminal, exception2);
      }
    }

    return false;
  }
}
