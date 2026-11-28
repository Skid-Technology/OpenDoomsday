package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreAddCollisionBoxToListHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.Spider;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreAddCollisionBoxToListListener extends PreAddCollisionBoxToListHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Spider spider;

  public PreAddCollisionBoxToListListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.spider = moduleManager.spider;
    preAddCollisionBoxToListHo = this;
  }

  @Override
  public void applyObject(
      Object value, Object value2, Object value3, Object value4, Object value5, Object value6) {
    HookProfiler.setObject(this);
    if (this.spider != null && this.spider.initialized) {
      try {
        this.spider.applyObject(value, value2, value3, value4, value5, value6);
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.spider, exception);
      }
    }
  }
}
