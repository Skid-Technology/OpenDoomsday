package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.ShouldSideRenderHook_1_8_8;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class ShouldSideRenderListener_1_8_8 extends ShouldSideRenderHook_1_8_8 {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Xray xray;

  public ShouldSideRenderListener_1_8_8(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    shouldSideRenderHook_1_8_8 = this;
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
