package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.ClickMouseHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.module.combat.AntiMisclick;
import com.doomsdayclient.module.combat.AutoClicker;
import com.doomsdayclient.module.combat.TriggerBot;
import com.doomsdayclient.module.world.Nuker;

public class ClickMouseListener extends ClickMouseHook {
  private final EventDispatchGuard eventDispatchGuard;
  public AimAssist aimAssist;
  public AntiMisclick antiMisclick;
  public Nuker nuker;
  public TriggerBot triggerBot;
  public AutoClicker autoClicker;
  public static boolean enabled;

  public ClickMouseListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.aimAssist = moduleManager.aimAssist2;
    this.antiMisclick = moduleManager.antiMisclick;
    this.nuker = moduleManager.nuker;
    this.triggerBot = moduleManager.triggerBot;
    this.autoClicker = moduleManager.autoClicker;
    clickMouseHook = this;
  }

  @Override
  public boolean matchesObject(Object value) {
    HookProfiler.setObject(this);
    if (enabled) {
      return false;
    } else {
      boolean flag = false;

      try {
        if (this.aimAssist != null && this.aimAssist.initialized) {
          flag = this.aimAssist.matchesBoolean(value != null, false);
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.aimAssist, exception);
      }

      try {
        if (this.antiMisclick != null && this.antiMisclick.initialized) {
          flag = this.antiMisclick.matchesBoolean(value != null, ((flag)));
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.antiMisclick, exception2);
      }

      try {
        if (this.triggerBot != null && this.triggerBot.initialized) {
          flag = this.triggerBot.matchesBoolean(value != null, ((flag)));
        }
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.triggerBot, exception3);
      }

      try {
        if (this.autoClicker != null && this.autoClicker.initialized) {
          flag = this.autoClicker.matchesBoolean(value != null, ((flag)));
        }
      } catch (Throwable exception4) {
        this.eventDispatchGuard.applyModuleFactory(this.autoClicker, exception4);
      }

      try {
        if (this.nuker != null && this.nuker.initialized) {
          flag = this.nuker.matchesBoolean(value != null, ((flag)));
        }
      } catch (Throwable exception5) {
        this.eventDispatchGuard.applyModuleFactory(this.nuker, exception5);
      }

      return ((flag));
    }
  }
}
