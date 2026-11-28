package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnJumpHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.Sprint;
import com.doomsdayclient.module.movement.WaterWalk;
import com.doomsdayclient.module.player.Scaffold;

public class OnJumpListener extends OnJumpHook {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;
  public WaterWalk waterWalk;
  public Sprint sprint;
  public Scaffold scaffold;

  public OnJumpListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    this.waterWalk = this.moduleManager.waterWalk;
    this.sprint = this.moduleManager.sprint;
    this.scaffold = this.moduleManager.scaffold;
    onJumpHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
  }
}
