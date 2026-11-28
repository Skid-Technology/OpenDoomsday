package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookAdapter;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.WaterWalk;
import com.doomsdayclient.util.collections.FastArrayList;

public class GameCallbackHookAdapterListener extends GameCallbackHookAdapter {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public WaterWalk waterWalk;

  public GameCallbackHookAdapterListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.waterWalk = moduleManager.waterWalk;
    gameCallbackHookAdapter = this;
  }

  @Override
  public Object[] createObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);
    return null;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
