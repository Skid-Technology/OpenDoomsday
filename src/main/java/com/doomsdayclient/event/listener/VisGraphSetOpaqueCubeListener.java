package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.VisGraphSetOpaqueCubeHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class VisGraphSetOpaqueCubeListener extends VisGraphSetOpaqueCubeHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Xray xray;

  public VisGraphSetOpaqueCubeListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    visGraphSetOpaqueCubeHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    return (this.xray != null && this.xray.initialized);
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
