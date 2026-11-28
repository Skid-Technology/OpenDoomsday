package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnServerConnectHook;
import com.doomsdayclient.module.ModuleManager;

public class OnServerConnectListener extends OnServerConnectHook {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;

  public OnServerConnectListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    onServerConnectHook = this;
  }

  @Override
  public void applyString(String serverName, int intValue) {
    HookProfiler.setObject(this);
    if (this.moduleManager != null && this.moduleManager.profileManager != null) {
      try {
        this.moduleManager.profileManager.setString(serverName);
        return;
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(null, exception);
      }
    }
  }
}
