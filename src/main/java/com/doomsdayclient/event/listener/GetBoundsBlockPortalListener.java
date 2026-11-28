package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GetBoundsBlockPortalHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.PortalFix;
import com.doomsdayclient.util.collections.FastArrayList;

public class GetBoundsBlockPortalListener extends GetBoundsBlockPortalHook {
  public final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public PortalFix portalFix;

  public GetBoundsBlockPortalListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.portalFix = moduleManager.portalFix;
    getBoundsBlockPortalHook = this;
  }

  @Override
  public Object getObject(Object value) {
    HookProfiler.setObject(this);

    try {
      if (this.portalFix != null && this.portalFix.initialized) {
        return this.portalFix.getObjectArray(value);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.portalFix, exception);
    }

    return null;
  }
}
