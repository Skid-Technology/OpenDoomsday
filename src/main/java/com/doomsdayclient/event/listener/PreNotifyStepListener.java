package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreNotifyStepHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.Speed;
import com.doomsdayclient.module.movement.StairsSpeed;
import com.doomsdayclient.module.movement.Step;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreNotifyStepListener extends PreNotifyStepHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public Step step;
  public StairsSpeed stairsSpeed;
  public Speed speed;

  public PreNotifyStepListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.step = moduleManager.step;
    this.stairsSpeed = moduleManager.stairsSpeed;
    this.speed = moduleManager.speed;
    preNotifyStepHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);
    if (this.step != null && this.step.initialized) {
      try {
        this.step.setObject(object);
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.step, exception);
      }
    }

    if (this.stairsSpeed != null && this.stairsSpeed.initialized) {
      try {
        this.stairsSpeed.setObject(object);
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.stairsSpeed, exception2);
      }
    }

    if (this.speed != null && this.speed.initialized) {
      try {
        this.speed.setObject(object);
        return;
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.speed, exception3);
      }
    }
  }
}
