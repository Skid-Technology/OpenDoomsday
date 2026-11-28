package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnCactusCollisionBoundsHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.BlockFixer;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnCactusCollisionBoundsListener extends OnCactusCollisionBoundsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public BlockFixer blockFixer;

  public OnCactusCollisionBoundsListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.blockFixer = moduleManager.blockFixer;
    onCactusCollisionBoundsHoo = this;
  }

  @Override
  public Object createObject(Object value, Object value2) {
    HookProfiler.setObject(this);

    try {
      if (this.blockFixer != null && this.blockFixer.initialized) {
        return this.blockFixer.createObjectArray(value, value2);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.blockFixer, exception);
    }

    return null;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
