package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnHurtCamListener extends OnHurtCamHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnHurtCamListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.noHurtCam);
    onHurtCamHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    boolean active = false;
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

      try {
        if (clientModule.initialized) {
          active = clientModule.isActive6();
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
      }
    }

    return ((active));
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
