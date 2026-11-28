package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.SetBlockBoundBlockPortalHook_1_8_8;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.PortalFix;

public class SetBlockBoundBlockPortalListener_1_8_8 extends SetBlockBoundBlockPortalHook_1_8_8 {
  private final EventDispatchGuard eventDispatchGuard;
  public PortalFix portalFix;

  public SetBlockBoundBlockPortalListener_1_8_8(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.portalFix = moduleManager.portalFix;
    setBlockBoundBlockPortalHo = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
    if (this.portalFix != null && this.portalFix.initialized) {
      try {
        this.portalFix.setObject7(object);
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.portalFix, exception);
      }
    }
  }
}
