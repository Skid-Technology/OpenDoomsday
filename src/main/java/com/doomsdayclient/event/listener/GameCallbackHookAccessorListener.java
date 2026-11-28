package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookAccessor;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.NameTags;

public class GameCallbackHookAccessorListener extends GameCallbackHookAccessor {
  private final EventDispatchGuard eventDispatchGuard;
  public NameTags nameTags;

  public GameCallbackHookAccessorListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.nameTags = moduleManager.nameTags;
    gameCallbackHookAccessor = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    boolean flag = false;
    if (this.nameTags != null && this.nameTags.initialized) {
      try {
        flag = this.nameTags.matchesObject5(value);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.nameTags, exception);
      }
    }

    return ((flag));
  }
}
