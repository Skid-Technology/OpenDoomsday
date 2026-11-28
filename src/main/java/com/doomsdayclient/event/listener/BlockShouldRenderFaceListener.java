package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.BlockShouldRenderFaceHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.util.collections.FastArrayList;

public class BlockShouldRenderFaceListener extends BlockShouldRenderFaceHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public Xray xray;

  public BlockShouldRenderFaceListener(DoomsDay doomsDay) {
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.xray = moduleManager.xray;
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    blockShouldRenderFaceHook = this;
  }

  @Override
  public Object createObject(
      boolean flag, Object value, Object value2, Object value3, Object value4, Object value5) {
    HookProfiler.setObject(this);

    try {
      if (this.xray != null && this.xray.initialized) {
        return this.xray.createObject(flag, value, value2, value3, value4, value5);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.xray, exception);
    }

    return flag;
  }
}
