package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreProcessKeybindsHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreProcessKeybindsListener extends PreProcessKeybindsHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public static boolean enabled;

  public PreProcessKeybindsListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.setClientModule(doomsDay2.moduleManager.noGlitchBlock);
    this.setClientModule(doomsDay2.moduleManager.triggerBot);
    this.setClientModule(doomsDay2.moduleManager.nuker);
    this.setClientModule(doomsDay2.moduleManager.aimAssist2);
    this.setClientModule(doomsDay2.moduleManager.autoClicker);
    this.setClientModule(doomsDay2.moduleManager.antiMisclick);
    this.setClientModule(doomsDay2.moduleManager.sprint);
    this.setClientModule(doomsDay2.moduleManager.hitSelect);
    this.setClientModule(doomsDay2.moduleManager.shieldBreaker);
    this.setClientModule(doomsDay2.moduleManager.autoMine);
    this.setClientModule(doomsDay2.moduleManager.projectileHelper);
    this.setClientModule(doomsDay2.moduleManager.projectileAimbot);
    this.setClientModule(doomsDay2.moduleManager.targetPearl);
    this.setClientModule(doomsDay2.moduleManager.silentAim);
    this.setClientModule(doomsDay2.moduleManager.autoShoot);
    this.setClientModule(doomsDay2.moduleManager.cobweb);
    preProcessKeybindsHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    if (!enabled) {
      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule;
        if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            clientModule.execute20();
          } catch (Throwable exception) {
            this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
          }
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
