package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.BlockFixer;
import com.doomsdayclient.util.collections.FastArrayList;

public class GameCallbackListener extends GameCallbackHook {
  private final EventDispatchGuard eventDispatchGuard;
  private FastArrayList fastArrayList = new FastArrayList();
  public BlockFixer blockFixer;

  public GameCallbackListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.blockFixer = moduleManager.blockFixer;
    gameCallbackHook = this;
  }

  @Override
  public Object[] createObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);
    Object[] objectArray = null;

    try {
      if (this.blockFixer != null && this.blockFixer.initialized) {
        objectArray =
            this.blockFixer.createObjectArray(this, value, value2, value3, value4, value5);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.blockFixer, exception);
    }

    return objectArray;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
