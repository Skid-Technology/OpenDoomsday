package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookFactory;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ESP;
import com.doomsdayclient.module.render.ItemESP;
import com.doomsdayclient.module.render.StorageESP;

public class GameCallbackHookFactoryListener extends GameCallbackHookFactory {
  private final EventDispatchGuard eventDispatchGuard;
  public ESP eSP;
  public ItemESP itemESP;
  public StorageESP storageESP;

  public GameCallbackHookFactoryListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.eSP = moduleManager.eSP;
    this.itemESP = moduleManager.itemESP;
    this.storageESP = moduleManager.storageESP;
    gameCallbackHookFactory = this;
  }

  @Override
  public boolean[] createBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    HookProfiler.setObject(this);
    if (this.eSP != null && this.eSP.initialized) {
      try {
        return this.eSP.createBooleanArray(value, value2, doubleValue, doubleValue2, doubleValue3);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.eSP, exception);
      }
    }

    if (this.itemESP != null && this.itemESP.initialized) {
      try {
        return this.itemESP.createBooleanArray(
            value, value2, doubleValue, doubleValue2, doubleValue3);
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.itemESP, exception2);
      }
    }

    if (this.storageESP != null && this.storageESP.initialized) {
      try {
        return this.storageESP.createBooleanArray(
            value, value2, doubleValue, doubleValue2, doubleValue3);
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.storageESP, exception3);
      }
    }

    return null;
  }
}
