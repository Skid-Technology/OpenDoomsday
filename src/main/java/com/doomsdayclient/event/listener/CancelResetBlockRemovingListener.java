package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CancelResetBlockRemovingHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.SaverBreakBlock;
import com.doomsdayclient.util.collections.FastArrayList;

public class CancelResetBlockRemovingListener extends CancelResetBlockRemovingHook {
  public final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public SaverBreakBlock saverBreakBlock;

  public CancelResetBlockRemovingListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.saverBreakBlock = moduleManager.saverBreakBlock;
    cancelResetBlockRemovingHo = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);

    try {
      if (this.saverBreakBlock != null && this.saverBreakBlock.initialized) {
        return this.saverBreakBlock.isActive();
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.saverBreakBlock, exception);
    }

    return false;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
