package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreUpdateCameraAndRenderHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreUpdateCameraAndRenderListener extends PreUpdateCameraAndRenderHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public static boolean enabled;
  public boolean active;

  public PreUpdateCameraAndRenderListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.setClientModule(doomsDay2.moduleManager.freecam);
    this.setClientModule(doomsDay2.moduleManager.moveClickBypass);
    this.setClientModule(doomsDay2.moduleManager.aimAssist);
    this.setClientModule(doomsDay2.moduleManager.aimAssist2);
    this.setClientModule(doomsDay2.moduleManager.aimHelper);
    this.setClientModule(doomsDay2.moduleManager.noGlitchBlock);
    this.setClientModule(doomsDay2.moduleManager.inventoryMove);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      this.setClientModule(doomsDay2.moduleManager.clickGui);
      this.setClientModule(doomsDay2.moduleManager.terminal);
    }

    this.active =
        MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_13, MinecraftVersion.V1_20_4);
    preUpdateCameraAndRenderHo = this;
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    HookProfiler.setObject(this);
    if (!booleanValue || this.active) {
      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.chatScreenAdapter != null) {
          this.doomsDay.moduleManager.chatScreenAdapter.setFastArrayList(this.fastArrayList);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      if (!booleanValue) {
        int count = 0;

        for (int index = this.fastArrayList.getIndex(); count < index; count++) {
          ClientModule clientModule;
          if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
            try {
              if (clientModule.isActive2()) {
                return;
              }
            } catch (Throwable exception2) {
              this.eventDispatchGuard.applyModuleFactory(clientModule, exception2);
            }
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
