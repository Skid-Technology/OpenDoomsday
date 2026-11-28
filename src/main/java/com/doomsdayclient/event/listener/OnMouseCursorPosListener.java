package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnMouseCursorPosCallback;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnMouseCursorPosListener extends OnMouseCursorPosCallback {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public ClickGui clickGui;
  public Terminal terminal;
  public Freecam freecam;

  public OnMouseCursorPosListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.clickGui = moduleManager.clickGui;
    this.terminal = moduleManager.terminal;
    this.freecam = moduleManager.freecam;
    onMouseCursorPosCallback = this;
  }

  @Override
  public boolean matchesDouble(double doubleValue, double doubleValue2) {
    HookProfiler.setObject(this);
    if (this.clickGui != null && this.clickGui.initialized) {
      try {
        if (this.clickGui.matchesLong(0L, doubleValue, doubleValue2)) {
          return true;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.clickGui, exception);
      }
    }

    if (this.terminal != null && this.terminal.initialized) {
      try {
        if (this.terminal.matchesLong(0L, doubleValue, doubleValue2)) {
          return true;
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.terminal, exception2);
      }
    }

    if (this.freecam != null) {
      try {
        if (this.freecam.matchesDouble(doubleValue, doubleValue2)) {
          return true;
        }
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception3);
      }
    }

    return false;
  }
}
