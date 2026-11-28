package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnWebCollisionBoundsHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.BlockFixer;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnWebCollisionBoundsListener extends OnWebCollisionBoundsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public BlockFixer blockFixer;

  public OnWebCollisionBoundsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.blockFixer = moduleManager.blockFixer;
    onWebCollisionBoundsHook = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.blockFixer != null && this.blockFixer.initialized) {
      try {
        return this.blockFixer.computeObjectArray(value, value2);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.blockFixer, exception);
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
