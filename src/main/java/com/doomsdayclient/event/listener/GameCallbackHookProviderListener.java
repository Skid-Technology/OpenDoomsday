package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookProvider;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ESP;
import com.doomsdayclient.module.render.ItemESP;

public class GameCallbackHookProviderListener extends GameCallbackHookProvider {
  private final EventDispatchGuard eventDispatchGuard;
  public ESP eSP;
  public ItemESP itemESP;

  public GameCallbackHookProviderListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.eSP = moduleManager.eSP;
    this.itemESP = moduleManager.itemESP;
    gameCallbackHookProvider = this;
  }

  @Override
  public boolean matchesObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    HookProfiler.setObject(this);
    if (this.eSP != null && this.eSP.initialized) {
      try {
        return this.eSP.matchesObject(
            value,
            value2,
            value3,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.eSP, exception);
      }
    }

    if (this.itemESP != null && this.itemESP.initialized) {
      try {
        return this.itemESP.matchesObject(
            value,
            value2,
            value3,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6);
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.itemESP, exception2);
      }
    }

    return false;
  }
}
