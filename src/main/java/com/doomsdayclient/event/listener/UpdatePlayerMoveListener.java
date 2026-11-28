package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.UpdatePlayerMoveHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class UpdatePlayerMoveListener extends UpdatePlayerMoveHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public ModuleManager moduleManager;
  public static boolean enabled;

  public UpdatePlayerMoveListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager2 = doomsDay.moduleManager;
    this.moduleManager = moduleManager2;
    this.setClientModule(moduleManager2.inventoryMove);
    this.setClientModule(moduleManager2.autoShoot);
    this.setClientModule(moduleManager2.freecam);
    this.setClientModule(moduleManager2.blinkReach);
    this.setClientModule(moduleManager2.noPush);
    this.setClientModule(moduleManager2.timer);
    this.setClientModule(moduleManager2.safeWalk);
    this.setClientModule(moduleManager2.autoArmor);
    this.setClientModule(moduleManager2.moveClickBypass);
    this.setClientModule(moduleManager2.wTap);
    this.setClientModule(moduleManager2.noSlowDown);
    this.setClientModule(moduleManager2.jumpReset);
    this.setClientModule(moduleManager2.aimAssist);
    this.setClientModule(moduleManager2.aimAssist2);
    this.setClientModule(moduleManager2.hitboxes);
    this.setClientModule(moduleManager2.silentAim);
    this.setClientModule(moduleManager2.nuker);
    this.setClientModule(moduleManager2.autoMine);
    this.setClientModule(moduleManager2.projectileHelper);
    this.setClientModule(moduleManager2.autoDrain);
    this.setClientModule(moduleManager2.targetPearl);
    this.setClientModule(moduleManager2.projectileAimbot);
    this.setClientModule(moduleManager2.sprint);
    this.setClientModule(moduleManager2.scaffold);
    this.setClientModule(moduleManager2.cobweb);
    this.setClientModule(moduleManager2.fastFall);
    this.setClientModule(moduleManager2.fastStop);
    this.setClientModule(moduleManager2.triggerBot);
    this.setClientModule(moduleManager2.backtrack);
    this.setClientModule(moduleManager2.hitSelect);
    updatePlayerMoveHook = this;
  }

  @Override
  public void setObject(Object object) {
    if (!enabled) {
      HookProfiler.setObject(this);
      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule;
        if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            clientModule.execute15();
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
            this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
          }
        }
      }

      count = 0;

      for (int index2 = this.fastArrayList.getIndex(); count < index2; count++) {
        ClientModule clientModule2;
        if ((clientModule2 = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            clientModule2.updateObject(object);
          } catch (Throwable exception2) {
            ClientLog.applyThrowable(exception2);
            this.eventDispatchGuard.applyModuleFactory(clientModule2, exception2);
          }
        }
      }

      count = 0;

      for (int index3 = this.fastArrayList.getIndex(); count < index3; count++) {
        ClientModule clientModule3;
        if ((clientModule3 = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            clientModule3.setObject2(object);
          } catch (Throwable exception3) {
            ClientLog.applyThrowable(exception3);
            this.eventDispatchGuard.applyModuleFactory(clientModule3, exception3);
          }
        }
      }

      try {
        if (this.moduleManager.attackPacketHelper != null) {
          this.moduleManager.attackPacketHelper.execute();
          return;
        }
      } catch (Throwable exception4) {
        ClientLog.applyThrowable(exception4);
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
