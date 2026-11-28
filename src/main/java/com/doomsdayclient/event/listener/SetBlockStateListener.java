package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SetBlockStateHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.BlockESP;

public class SetBlockStateListener extends SetBlockStateHook {
  private final EventDispatchGuard eventDispatchGuard;
  public BlockESP blockESP;

  public SetBlockStateListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.blockESP = moduleManager.blockESP;
    setBlockStateHook = this;
  }

  @Override
  public Object getObject(Object value) {
    HookProfiler.setObject(this);
    return Boolean.FALSE;
  }
}
