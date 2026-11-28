package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnSetBlockStateHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.NoGlitchBlock;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnSetBlockStateListener extends OnSetBlockStateHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public NoGlitchBlock noGlitchBlock;

  public OnSetBlockStateListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.noGlitchBlock = moduleManager.noGlitchBlock;
    onSetBlockStateHook = this;
  }

  @Override
  public Object createObject(Object value, int intValue) {
    HookProfiler.setObject(this);
    if (this.noGlitchBlock != null && this.noGlitchBlock.initialized) {
      try {
        return this.noGlitchBlock.computeObject(value, intValue);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.noGlitchBlock, exception);
      }
    }

    return null;
  }
}
