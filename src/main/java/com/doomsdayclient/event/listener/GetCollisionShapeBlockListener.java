package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GetCollisionShapeBlockHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class GetCollisionShapeBlockListener extends GetCollisionShapeBlockHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public GetCollisionShapeBlockListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.blockFixer);
    this.setClientModule(moduleManager.waterWalk);
    getCollisionShapeBlockHook = this;
  }

  @Override
  public Object createObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);
    Object value6 = null;

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(index);

      try {
        if (clientModule.initialized
            && (value6 = clientModule.createObject(this, value, value2, value3, value4, value5))
                != null) {
          return value6;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
      }
    }

    return value6;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
