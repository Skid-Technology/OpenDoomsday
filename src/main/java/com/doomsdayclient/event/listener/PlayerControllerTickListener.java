package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PlayerControllerTickHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PlayerControllerTickListener extends PlayerControllerTickHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public boolean enabled;

  public PlayerControllerTickListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.setClientModule(moduleManager.hitSelect);
    this.setClientModule(moduleManager.cooldownSync);
    this.setClientModule(moduleManager.shieldBreaker);
    this.setClientModule(moduleManager.triggerBot);
    this.setClientModule(moduleManager.autoClicker);
    this.setClientModule(moduleManager.aimAssist2);
    this.setClientModule(moduleManager.autoCrystal);
    this.setClientModule(moduleManager.keybindPearl);
    this.setClientModule(moduleManager.freeLook);
    this.setClientModule(moduleManager.fakeLag);
    this.setClientModule(moduleManager.antiKB);
    this.setClientModule(moduleManager.autoTool);
    this.setClientModule(moduleManager.autoShoot);
    playerControllerTickHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.execute17();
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
