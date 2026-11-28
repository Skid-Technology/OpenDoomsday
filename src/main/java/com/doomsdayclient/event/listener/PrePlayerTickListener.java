package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PrePlayerTickHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.Criticals;
import com.doomsdayclient.module.combat.LagTap;
import com.doomsdayclient.module.movement.Boost;
import com.doomsdayclient.module.player.FreeLook;
import com.doomsdayclient.util.collections.FastArrayList;

public class PrePlayerTickListener extends PrePlayerTickHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public Criticals criticals;
  public FreeLook freeLook;
  public LagTap lagTap;
  public Boost boost;
  public boolean enabled;

  public PrePlayerTickListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.criticals = moduleManager.criticals;
    this.freeLook = moduleManager.freeLook;
    this.lagTap = moduleManager.lagTap;
    this.boost = moduleManager.boost;
    prePlayerTickHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    if (this.criticals != null && this.criticals.initialized) {
      try {
        if (this.criticals.matchesObject5(value)) {
          return true;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.criticals, exception);
      }
    }

    if (this.freeLook != null && this.freeLook.initialized) {
      try {
        if (this.freeLook.matchesObject5(value)) {
          return true;
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.freeLook, exception2);
      }
    }

    if (this.lagTap != null && this.lagTap.initialized) {
      try {
        if (this.lagTap.matchesObject5(value)) {
          return true;
        }
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.lagTap, exception3);
      }
    }

    if (this.boost != null && this.boost.initialized) {
      try {
        if (this.boost.matchesObject5(value)) {
          return true;
        }
      } catch (Throwable exception4) {
        this.eventDispatchGuard.applyModuleFactory(this.boost, exception4);
      }
    }

    return false;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
