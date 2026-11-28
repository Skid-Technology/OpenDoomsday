package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreEntityTurnHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.module.combat.AimHelper;
import com.doomsdayclient.module.movement.MoveClickBypass;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreEntityTurnListener extends PreEntityTurnHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Freecam freecam;
  public MoveClickBypass moveClickBypass;
  public AimAssist aimAssist;
  public AimAssist aimAssist2;
  public AimHelper aimHelper;

  public PreEntityTurnListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.freecam = moduleManager.freecam;
    this.moveClickBypass = moduleManager.moveClickBypass;
    this.aimAssist = moduleManager.aimAssist;
    this.aimAssist2 = moduleManager.aimAssist2;
    this.aimHelper = moduleManager.aimHelper;
    preEntityTurnHook = this;
  }

  @Override
  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    HookProfiler.setObject(this);
    return false;
  }
}
