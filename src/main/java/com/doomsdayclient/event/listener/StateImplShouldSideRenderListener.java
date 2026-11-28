package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.StateImplShouldSideRenderHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class StateImplShouldSideRenderListener extends StateImplShouldSideRenderHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Xray xray;

  public StateImplShouldSideRenderListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    stateImplShouldSideRenderH = this;
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    HookProfiler.setObject(this);
    if (this.xray != null && this.xray.initialized) {
      try {
        return this.xray.createObject(this, value, value2, value3, value4);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
      }
    }

    return null;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
