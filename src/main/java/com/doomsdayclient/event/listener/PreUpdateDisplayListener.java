package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreUpdateDisplayHook;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreUpdateDisplayListener extends PreUpdateDisplayHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public static boolean enabled =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17);

  public PreUpdateDisplayListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.setClientModule(doomsDay2.moduleManager.clickGui);
    this.setClientModule(doomsDay2.moduleManager.terminal);
    this.setClientModule(doomsDay2.moduleManager.nameTags);
    preUpdateDisplayHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.onUpdate();
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.chatScreenAdapter != null) {
        this.doomsDay.moduleManager.chatScreenAdapter.refresh();
        KeyboardDevice.writeDoomsDay(this.doomsDay);
        MouseDevice.onDoomsDay(this.doomsDay);
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.bitmapFontInstance != null
          && enabled) {
        this.doomsDay.moduleManager.bitmapFontInstance.update();
        return;
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
