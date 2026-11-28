package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostMotionUpdateHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostMotionUpdateListener extends PostMotionUpdateHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public ModuleManager moduleManager;
  public double x;

  public PostMotionUpdateListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager2 = doomsDay.moduleManager;
    this.setClientModule(moduleManager2.sneak);
    this.setClientModule(moduleManager2.noSlowDown);
    this.setClientModule(moduleManager2.step);
    this.setClientModule(moduleManager2.waterWalk);
    this.setClientModule(moduleManager2.speed);
    this.setClientModule(moduleManager2.scaffold);
    this.setClientModule(moduleManager2.timer);
    this.setClientModule(moduleManager2.elytraSwap);
    this.setClientModule(moduleManager2.autoArmor);
    this.setClientModule(moduleManager2.autoTotem);
    this.setClientModule(moduleManager2.aimAssist);
    this.setClientModule(moduleManager2.aimAssist2);
    this.setClientModule(moduleManager2.criticals);
    this.setClientModule(moduleManager2.hitboxes);
    this.setClientModule(moduleManager2.silentAim);
    this.setClientModule(moduleManager2.nuker);
    this.setClientModule(moduleManager2.cobweb);
    this.setClientModule(moduleManager2.projectileAimbot);
    this.setClientModule(moduleManager2.targetPearl);
    this.setClientModule(moduleManager2.autoDrain);
    this.moduleManager = moduleManager2;
    postMotionUpdateHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      if (this.moduleManager.minecraftBridge.playerMovementState == null
          || this.moduleManager.minecraftBridge.playerMovementState.isActive()) {
        int count = 0;

        for (int index = this.fastArrayList.getIndex(); count < index; count++) {
          ClientModule clientModule;
          if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
            try {
              clientModule.execute24();
            } catch (Throwable exception) {
              this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
            }
          }
        }

        return;
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
