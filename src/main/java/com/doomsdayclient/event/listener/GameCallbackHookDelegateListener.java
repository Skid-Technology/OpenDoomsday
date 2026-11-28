package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookDelegate;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class GameCallbackHookDelegateListener extends GameCallbackHookDelegate {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public GameCallbackHookDelegateListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.strafe);
    this.setClientModule(moduleManager.fly);
    this.setClientModule(moduleManager.step);
    this.setClientModule(moduleManager.waterWalk);
    this.setClientModule(moduleManager.scaffold);
    this.setClientModule(moduleManager.safeWalk);
    this.setClientModule(moduleManager.spider);
    this.setClientModule(moduleManager.speed);
    this.setClientModule(moduleManager.noSlowDown);
    this.setClientModule(moduleManager.freecam);
    gameCallbackHookDelegate = this;
  }

  @Override
  public Object createObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    HookProfiler.setObject(this);
    Object value2 = null;
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          value2 =
              clientModule.createObject(value2, value, doubleValue, doubleValue2, doubleValue3);
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    return value2;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
