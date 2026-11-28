package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnRenderBlockModelHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnRenderBlockModelListener extends OnRenderBlockModelHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Xray xray;

  public OnRenderBlockModelListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    onRenderBlockModelHook = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.xray != null && this.xray.initialized) {
      try {
        Object value3 = null;
        Object value4 = null;
        Object value5 = null;
        Object value6 = null;
        return this.xray.createObject(value6, value5, value4, value, value2, value3, false);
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
