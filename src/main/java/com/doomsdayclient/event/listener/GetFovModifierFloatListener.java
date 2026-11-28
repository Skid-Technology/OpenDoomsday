package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.EventMarker;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GetFovModifierFloatHook;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.StaticFOV;

public class GetFovModifierFloatListener extends GetFovModifierFloatHook {
  private final EventDispatchGuard eventDispatchGuard;
  public StaticFOV staticFOV;

  public GetFovModifierFloatListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.staticFOV = moduleManager.staticFOV;
    getFovModifierFloatHook = this;
  }

  @Override
  public float createFloat(float floatValue, EventMarker eventMarker, boolean flag) {
    HookProfiler.setObject(this);

    try {
      if (this.staticFOV != null && this.staticFOV.initialized) {
        return this.staticFOV.createFloat(floatValue, flag, false);
      }
    } catch (Throwable exception) {
      this.eventDispatchGuard.applyModuleFactory(this.staticFOV, exception);
    }

    return floatValue;
  }

  public static float getFloat(float floatValue) {
    try {
      GetFovModifierFloatListener getFovModifierFloatHook2;
      if (getFovModifierFloatHook instanceof GetFovModifierFloatListener
          && (getFovModifierFloatHook2 = (GetFovModifierFloatListener) getFovModifierFloatHook)
                  .staticFOV
              != null
          && getFovModifierFloatHook2.staticFOV.initialized) {
        return getFovModifierFloatHook2.staticFOV.createFloat(floatValue, true, true);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return floatValue;
  }
}
