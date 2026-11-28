package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnMoveVectorHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnMoveVectorListener extends OnMoveVectorHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnMoveVectorListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.strafe);
    this.setClientModule(moduleManager.fly);
    this.setClientModule(moduleManager.scaffold);
    this.setClientModule(moduleManager.safeWalk);
    this.setClientModule(moduleManager.spider);
    this.setClientModule(moduleManager.speed);
    this.setClientModule(moduleManager.waterWalk);
    this.setClientModule(moduleManager.freecam);
    this.setClientModule(moduleManager.noSlowDown);
    onMoveVectorHook = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          value2 = clientModule.computeObject(value, value2);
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
