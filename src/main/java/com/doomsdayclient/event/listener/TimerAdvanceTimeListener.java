package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.TimerAdvanceTimeHook;
import com.doomsdayclient.mc.client.TickDeltaTimerAccess;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class TimerAdvanceTimeListener extends TimerAdvanceTimeHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public TickDeltaTimerAccess tickDeltaTimerAccess;

  public TimerAdvanceTimeListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.tickDeltaTimerAccess = moduleManager.minecraftBridge.tickDeltaTimerAccess;
    timerAdvanceTimeHook = this;
  }

  @Override
  public void applyObject(Object value, Object value2) {
    HookProfiler.setObject(this);
    if (this.tickDeltaTimerAccess != null) {
      this.tickDeltaTimerAccess.applyObject(value, value2);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
