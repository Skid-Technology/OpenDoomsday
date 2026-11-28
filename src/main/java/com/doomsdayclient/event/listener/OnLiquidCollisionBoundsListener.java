package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnLiquidCollisionBoundsHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.WaterWalk;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnLiquidCollisionBoundsListener extends OnLiquidCollisionBoundsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public WaterWalk waterWalk;

  public OnLiquidCollisionBoundsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.waterWalk = moduleManager.waterWalk;
    onLiquidCollisionBoundsHoo = this;
  }

  public Object[] createObjectArray(Object value, Object value2, Object value3, Object value4) {
    HookProfiler.setObject(this);
    if (this.waterWalk != null && this.waterWalk.initialized) {
      try {
        return this.waterWalk.createObjectArray(this, value, value2, value3, value4);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.waterWalk, exception);
      }
    }

    return null;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    return this.createObjectArray(value, value2, value3, value4);
  }
}
