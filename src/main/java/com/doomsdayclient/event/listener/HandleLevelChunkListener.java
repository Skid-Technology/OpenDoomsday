package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HandleLevelChunkHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.BlockESP;

public class HandleLevelChunkListener extends HandleLevelChunkHook {
  private final EventDispatchGuard eventDispatchGuard;
  public BlockESP blockESP;

  public HandleLevelChunkListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.blockESP = moduleManager.blockESP;
    handleLevelChunkHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
  }
}
