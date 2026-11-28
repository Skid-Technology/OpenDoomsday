package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CancelPortalCloseGuiHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.PortalFix;
import com.doomsdayclient.util.collections.FastArrayList;

public class CancelPortalCloseGuiListener extends CancelPortalCloseGuiHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public PortalFix portalFix;

  public CancelPortalCloseGuiListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.portalFix = moduleManager.portalFix;
    cancelPortalCloseGuiHook = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);

    try {
      if (this.portalFix != null && this.portalFix.initialized) {
        return this.portalFix.isActive();
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.portalFix, exception);
    }

    return false;
  }
}
