package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreMotionUpdateHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreMotionUpdateListener extends PreMotionUpdateHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public ModuleManager moduleManager;

  public PreMotionUpdateListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    this.setClientModule(this.moduleManager.sneak);
    this.setClientModule(this.moduleManager.noSlowDown);
    this.setClientModule(this.moduleManager.sprint);
    this.setClientModule(this.moduleManager.waterWalk);
    this.setClientModule(this.moduleManager.speed);
    this.setClientModule(this.moduleManager.step);
    this.setClientModule(this.moduleManager.noSwing);
    this.setClientModule(this.moduleManager.autoTool);
    this.setClientModule(this.moduleManager.weather);
    this.setClientModule(this.moduleManager.worldTime);
    this.setClientModule(this.moduleManager.timer);
    this.setClientModule(this.moduleManager.autoRespawn);
    this.setClientModule(this.moduleManager.packetBreak);
    this.setClientModule(this.moduleManager.spider);
    this.setClientModule(this.moduleManager.stairsSpeed);
    this.setClientModule(this.moduleManager.freecam);
    this.setClientModule(this.moduleManager.scaffold);
    this.setClientModule(this.moduleManager.hitboxes);
    this.setClientModule(this.moduleManager.silentAim);
    this.setClientModule(this.moduleManager.triggerBot);
    this.setClientModule(this.moduleManager.gappleRegen);
    this.setClientModule(this.moduleManager.autoTotem);
    this.setClientModule(this.moduleManager.elytraSwap);
    this.setClientModule(this.moduleManager.autoArmor);
    this.setClientModule(this.moduleManager.moveClickBypass);
    this.setClientModule(this.moduleManager.ghostHand);
    this.setClientModule(this.moduleManager.keybindPearl);
    this.setClientModule(this.moduleManager.chestStealer);
    this.setClientModule(this.moduleManager.noBadEffects);
    this.setClientModule(this.moduleManager.noJumpDelay);
    this.setClientModule(this.moduleManager.crystalOptimizer);
    this.setClientModule(this.moduleManager.saverBreakBlock);
    this.setClientModule(this.moduleManager.aimAssist);
    this.setClientModule(this.moduleManager.aimAssist2);
    this.setClientModule(this.moduleManager.shieldBreaker);
    this.setClientModule(this.moduleManager.autoFish);
    this.setClientModule(this.moduleManager.criticals);
    this.setClientModule(this.moduleManager.nuker);
    this.setClientModule(this.moduleManager.autoClicker);
    this.setClientModule(this.moduleManager.inventoryMove);
    this.setClientModule(this.moduleManager.clientModule);
    this.setClientModule(this.moduleManager.clientModule2);
    preMotionUpdateHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.execute6();
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
