package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnReceivePacketHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnReceivePacketListener extends OnReceivePacketHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;

  public OnReceivePacketListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.doomsDay = doomsDay2;
    this.setClientModule(moduleManager.worldTime);
    this.setClientModule(moduleManager.weather);
    this.setClientModule(moduleManager.nameTags);
    this.setClientModule(moduleManager.hitSelect);
    this.setClientModule(moduleManager.antiKB);
    this.setClientModule(moduleManager.backtrack);
    this.setClientModule(moduleManager.fakeLag);
    this.setClientModule(moduleManager.misplace);
    this.setClientModule(moduleManager.step);
    this.setClientModule(moduleManager.velocity);
    this.setClientModule(moduleManager.jumpReset);
    this.setClientModule(moduleManager.noRotate);
    this.setClientModule(moduleManager.speed);
    this.setClientModule(moduleManager.scaffold);
    this.setClientModule(moduleManager.gappleRegen);
    this.setClientModule(moduleManager.moveClickBypass);
    this.setClientModule(moduleManager.autoTotem);
    this.setClientModule(moduleManager.noChangeHotbar);
    this.setClientModule(moduleManager.chestStealer);
    this.setClientModule(moduleManager.crystalOptimizer);
    this.setClientModule(moduleManager.freecam);
    this.setClientModule(moduleManager.pingSpoof);
    this.setClientModule(moduleManager.autoFish);
    this.setClientModule(moduleManager.sprint);
    this.setClientModule(moduleManager.blockESP);
    this.setClientModule(moduleManager.safeWalk);
    this.setClientModule(moduleManager.fastFall);
    this.setClientModule(moduleManager.fastStop);
    this.setClientModule(moduleManager.noBadEffects);
    this.setClientModule(moduleManager.blinkReach);
    this.setClientModule(moduleManager.projectiles);
    this.setClientModule(moduleManager.targetPearl);
    this.setClientModule(moduleManager.autoDrain);
    this.setClientModule(moduleManager.inventoryMove);
    this.setClientModule(moduleManager.nameProtect);
    onReceivePacketHook = this;
  }

  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(index)) != value2
          && clientModule != value3
          && clientModule != value4
          && clientModule.initialized) {
        try {
          if (clientModule.getObject(value) == null) {
            return null;
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    return value;
  }

  public Object createObject(Object value, Object value2, Object value3) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(index)) != value2
          && clientModule != value3
          && clientModule.initialized) {
        try {
          if (clientModule.getObject(value) == null) {
            return null;
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    return value;
  }

  public Object createObject(Object value, Object value2) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(index)) != value2
          && clientModule.initialized) {
        try {
          if (clientModule.getObject(value) == null) {
            return null;
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    return value;
  }

  @Override
  public Object getObject(Object value) {
    try {
      try {
        HookProfiler.setObject(this);
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.blockStateAdapter != null) {
          this.doomsDay.moduleManager.blockStateAdapter.setObject(value);
        }

        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.chatScreenAdapter != null) {
          this.doomsDay.moduleManager.chatScreenAdapter.setObject(value);
        }

        if (this.createObject(value, null) == null) {
          return null;
        }
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(null, exception);
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    return value;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
