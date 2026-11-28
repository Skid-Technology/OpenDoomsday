package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GetBlockLightValueHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class GetBlockLightValueListener extends GetBlockLightValueHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Xray xray;

  public GetBlockLightValueListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    getBlockLightValueHook = this;
  }

  @Override
  public Object getObject() {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return 15;
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return null;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
