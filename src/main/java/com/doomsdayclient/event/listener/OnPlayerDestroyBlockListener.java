package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnPlayerDestroyBlockHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.NoGlitchBlock;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnPlayerDestroyBlockListener extends OnPlayerDestroyBlockHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public NoGlitchBlock noGlitchBlock;
  public EventDispatchGuard eventDispatchGuard;

  public OnPlayerDestroyBlockListener(DoomsDay doomsDay) {
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noGlitchBlock = moduleManager.noGlitchBlock;
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    onPlayerDestroyBlockHook = this;
  }

  @Override
  public boolean[] getBooleanArray(Object value) {
    HookProfiler.setObject(this);
    return this.noGlitchBlock != null && this.noGlitchBlock.initialized
        ? this.noGlitchBlock.getBooleanArray(value)
        : null;
  }
}
