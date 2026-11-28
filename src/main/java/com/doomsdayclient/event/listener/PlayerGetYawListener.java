package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.PlayerGetYawHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.util.collections.FastArrayList;

public class PlayerGetYawListener extends PlayerGetYawHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public AimAssist aimAssist;
  public AimAssist aimAssist2;

  public PlayerGetYawListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.aimAssist = moduleManager.aimAssist;
    this.aimAssist2 = moduleManager.aimAssist2;
    playerGetYawHook = this;
  }

  @Override
  public float getFloat(Object value) {
    try {
      if (this.aimAssist != null && this.aimAssist.initialized) {
        return this.aimAssist.createFloat(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.aimAssist, exception);
    }

    try {
      if (this.aimAssist2 != null && this.aimAssist2.initialized) {
        return this.aimAssist2.createFloat(value);
      }
    } catch (Throwable exception2) {
      this.eventDispatchGuard.applyModuleFactory(this.aimAssist2, exception2);
    }

    return super.getFloat(value);
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
