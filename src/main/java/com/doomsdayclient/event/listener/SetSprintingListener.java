package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SetSprintingHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class SetSprintingListener extends SetSprintingHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public SetSprintingListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.sprint);
    this.setClientModule(moduleManager.scaffold);
    setSprintingHook = this;
  }

  @Override
  public boolean matchesObject(Object value, boolean flag) {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

      try {
        if (clientModule.initialized) {
          flag = clientModule.matchesObject(value, flag);
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
      }
    }

    return flag;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
