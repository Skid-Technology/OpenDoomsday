package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreRenderEntitiesHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreRenderEntitiesListener extends PreRenderEntitiesHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public PreRenderEntitiesListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.eSP);
    this.setClientModule(moduleManager.itemESP);
    this.setClientModule(moduleManager.storageESP);
    this.setClientModule(moduleManager.freecam);
    this.setClientModule(moduleManager.chams);
    this.setClientModule(moduleManager.nameTags);
    this.setClientModule(moduleManager.antiInvis);
    this.setClientModule(moduleManager.fakeLag);
    preRenderEntitiesHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)) != null
          && clientModule.initialized) {
        try {
          clientModule.execute3();
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
