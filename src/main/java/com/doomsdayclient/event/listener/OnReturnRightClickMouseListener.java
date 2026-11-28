package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnReturnRightClickMouseHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.CrystalOptimizer;
import com.doomsdayclient.module.world.FastPlace;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnReturnRightClickMouseListener extends OnReturnRightClickMouseHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public FastPlace fastPlace;
  public CrystalOptimizer crystalOptimizer;

  public OnReturnRightClickMouseListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.fastPlace = moduleManager.fastPlace;
    this.crystalOptimizer = moduleManager.crystalOptimizer;
    onReturnRightClickMouseHoo = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
    if (this.fastPlace != null && this.fastPlace.initialized) {
      try {
        this.fastPlace.setObject7(object);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.fastPlace, exception);
      }
    }

    if (this.crystalOptimizer != null && this.crystalOptimizer.initialized) {
      try {
        this.crystalOptimizer.setObject7(object);
        return;
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.crystalOptimizer, exception2);
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
