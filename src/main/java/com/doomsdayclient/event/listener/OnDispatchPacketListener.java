package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnDispatchPacketHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnDispatchPacketListener extends OnDispatchPacketHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public volatile boolean enabled;

  public OnDispatchPacketListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.doomsDay = doomsDay2;
    ModuleManager moduleManager;
    if ((moduleManager = doomsDay2.moduleManager) != null) {
      this.setModuleManager(moduleManager);
    }

    onDispatchPacketHook = this;
  }

  private void setModuleManager(ModuleManager moduleManager) {
    this.setClientModule(moduleManager.noGlitchBlock);
    this.setClientModule(moduleManager.xCarry);
    this.setClientModule(moduleManager.antiHunger);
    this.setClientModule(moduleManager.hitboxes);
    this.setClientModule(moduleManager.blinkReach);
    this.setClientModule(moduleManager.sprint);
    this.setClientModule(moduleManager.inventoryMove);
    this.setClientModule(moduleManager.waterWalk);
    this.setClientModule(moduleManager.speed);
    this.setClientModule(moduleManager.step);
    this.setClientModule(moduleManager.freecam);
    this.setClientModule(moduleManager.scaffold);
    this.setClientModule(moduleManager.pingSpoof);
    this.setClientModule(moduleManager.antiKB);
    this.setClientModule(moduleManager.blink);
    this.setClientModule(moduleManager.fakeLag);
    this.setClientModule(moduleManager.timer);
    this.setClientModule(moduleManager.autoArmor);
    this.setClientModule(moduleManager.moveClickBypass);
    this.setClientModule(moduleManager.chestStealer);
    this.setClientModule(moduleManager.wTap);
    this.setClientModule(moduleManager.lagTap);
    this.setClientModule(moduleManager.refill);
    this.setClientModule(moduleManager.autoTotem);
    this.setClientModule(moduleManager.crystalOptimizer);
    this.setClientModule(moduleManager.nuker);
    this.setClientModule(moduleManager.noFall);
    this.setClientModule(moduleManager.fastBreak);
    this.setClientModule(moduleManager.cobweb);
    this.setClientModule(moduleManager.noSwing);
    this.setClientModule(moduleManager.aimAssist);
    this.setClientModule(moduleManager.aimHelper);
    this.setClientModule(moduleManager.triggerBot);
    this.setClientModule(moduleManager.aimAssist2);
    this.setClientModule(moduleManager.freeLook);
    this.setClientModule(moduleManager.backtrack);
    this.setClientModule(moduleManager.silentAim);
    this.setClientModule(moduleManager.maceDamage);
    this.setClientModule(moduleManager.hitSelect);
    this.setClientModule(moduleManager.reach);
    this.setClientModule(moduleManager.shieldBreaker);
    this.setClientModule(moduleManager.projectileHelper);
    this.setClientModule(moduleManager.targetPearl);
    this.setClientModule(moduleManager.maceSwap);
    this.setClientModule(moduleManager.autoDrain);
    this.setClientModule(moduleManager.fastPlace);
    this.setClientModule(moduleManager.boost);
  }

  @Override
  public Object createObject(Object value, Object value2) {
    try {
      HookProfiler.setObject(this);

      try {
        if (!this.enabled
            && this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.clientSpoofer.initialized) {
          this.enabled = true;
          synchronized (this.doomsDay.moduleManager.clientSpoofer) {
            if (this.doomsDay.moduleManager.clientSpoofer.moduleFactory2 == null) {
              ClientLog.setProtectedCharSeque(StringTable.STR_FORCE_INIT_CLIENTSPOOFER);
              this.doomsDay.moduleManager.clientSpoofer.build();
            }
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.minecraftBridge != null
            && this.doomsDay.moduleManager.minecraftBridge.minecraftGameBridge != null) {
          this.doomsDay.moduleManager.minecraftBridge.minecraftGameBridge.setObject4(value2);
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }

      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.serverBrandProvider != null) {
          this.doomsDay.moduleManager.serverBrandProvider.applyObject(value, value2);
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }

      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.clientSpoofer != null
            && this.doomsDay.moduleManager.clientSpoofer.initialized
            && this.doomsDay.moduleManager.clientSpoofer.createObject(value, value2) == null) {
          return null;
        }
      } catch (Throwable exception4) {
        if (this.doomsDay.moduleManager == null) {
          this.eventDispatchGuard.applyModuleFactory(null, exception4);
        } else {
          this.eventDispatchGuard.applyModuleFactory(
              this.doomsDay.moduleManager.clientSpoofer, exception4);
        }
      }

      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

        try {
          if (clientModule.initialized && clientModule.createObject(value, value2) == null) {
            return null;
          }
        } catch (Throwable exception5) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception5);
        }
      }

      count = 0;

      for (int index2 = this.fastArrayList.getIndex(); count < index2; count++) {
        ClientModule clientModule2 = (ClientModule) this.fastArrayList.getObject(count);

        try {
          if (clientModule2.initialized) {
            clientModule2.applyObject(value, value2);
          }
        } catch (Throwable exception6) {
          this.eventDispatchGuard.applyModuleFactory(clientModule2, exception6);
        }
      }

      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.chatScreenAdapter != null) {
          this.doomsDay.moduleManager.chatScreenAdapter.applyObject(value, value2);
        }
      } catch (Throwable exception7) {
        ClientLog.applyThrowable(exception7);
      }
    } catch (Throwable exception8) {
      this.eventDispatchGuard.applyModuleFactory(null, exception8);
    }

    return value2;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
