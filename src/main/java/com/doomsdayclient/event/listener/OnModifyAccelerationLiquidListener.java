package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnModifyAccelerationLiquidHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.NoPush;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnModifyAccelerationLiquidListener extends OnModifyAccelerationLiquidHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoPush noPush;

  public OnModifyAccelerationLiquidListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noPush = moduleManager.noPush;
    onModifyAccelerationLiquid = this;
  }

  @Override
  public Object createObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);
    if (this.noPush != null && this.noPush.initialized) {
      try {
        return this.noPush.createObject(this, value, value2, value3, value4, value5);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noPush, exception);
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
