package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnMouseEvent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.util.collections.FastArrayList;
import org.lwjgl.input.Mouse;

public class OnMouseListener extends OnMouseEvent {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnMouseListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    this.setClientModule(this.moduleManager.elytraSwap);
    this.setClientModule(this.moduleManager.keybindFriend);
    this.setClientModule(this.moduleManager.keybindPearl);
    this.setClientModule(this.moduleManager.aimAssist);
    this.setClientModule(this.moduleManager.aimAssist2);
    this.setClientModule(this.moduleManager.itemScroller);
    this.setClientModule(this.moduleManager.refill);
    onMouseEvent = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    byte byteValue = 0;

    try {
      if (this.moduleManager.clickGui != null
          && this.moduleManager.clickGui.initialized
          && this.moduleManager.clickGui.isActive3()) {
        return true;
      }

      if (this.moduleManager.terminal != null
          && this.moduleManager.terminal.initialized
          && this.moduleManager.terminal.isActive3()) {
        return true;
      }

      int eventButton = Mouse.getEventButton();
      byte byteValue2 = 0;
      if (Mouse.getEventButtonState()) {
        byteValue2 = 1;
        eventButton = -eventButton - 100;
        if (this.moduleManager.minecraftBridge.gameScreenStateAccess != null) {
          Object value;
          if ((value = this.moduleManager.minecraftBridge.gameScreenStateAccess.getObject())
              == null) {
            this.setInt(eventButton);
          } else if (this.moduleManager.minecraftBridge.keyBindingQuery == null
              || !this.moduleManager.minecraftBridge.keyBindingQuery.isActive()) {
            this.applyObject(value, eventButton);
          }
        }
      }

      if (eventButton != -1) {
        int count = 0;

        for (int index = this.fastArrayList.getIndex(); count < index; count++) {
          ClientModule clientModule;
          if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
            try {
              KeyNameRegistry keyNameRegistry;
              if ((keyNameRegistry = KeyCode.getKeyNameRegistry(eventButton)) != null
                  && clientModule.matchesKeyNameRegistry(keyNameRegistry, byteValue2)) {
                byteValue = 1;
                break;
              }
            } catch (Throwable exception) {
              this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
            }
          }
        }
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    return ((byteValue != 0));
  }

  private void applyObject(Object value, int intValue) {
    if (this.moduleManager.clickGui != null
        && this.moduleManager.clickGui.guiActionListener != value
        && this.moduleManager.terminal.guiActionListener != value) {
      ClickGui clickGui = this.moduleManager.clickGui;
      if (this.moduleManager.clickGui.keybindSetting != null
          && clickGui.keybindSetting.getKeyNameRegistry() != null
          && clickGui.keybindSetting.getKeyNameRegistry().count == intValue) {
        try {
          clickGui.refresh();
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clickGui, exception);
        }
      }
    }

    if (this.moduleManager.terminal != null
        && this.moduleManager.terminal.guiActionListener != value) {
      Terminal terminal = this.moduleManager.terminal;
      if (this.moduleManager.terminal.keybindSetting != null
          && terminal.keybindSetting.getKeyNameRegistry() != null
          && terminal.keybindSetting.getKeyNameRegistry().count == intValue) {
        try {
          terminal.refresh();
          return;
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(terminal, exception2);
        }
      }
    }
  }

  private void setInt(int intValue) {
    int count = 0;

    for (int index = this.moduleManager.fastArrayList.getIndex(); count < index; count++) {
      ModuleFactory moduleFactory;
      if ((moduleFactory = (ModuleFactory) this.moduleManager.fastArrayList.getObject(count))
                  .keybindSetting
              != null
          && moduleFactory.keybindSetting.getKeyNameRegistry() != null
          && moduleFactory.keybindSetting.getKeyNameRegistry().count == intValue) {
        try {
          moduleFactory.refresh();
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(moduleFactory, exception);
        }
      }
    }

    count = 0;

    for (int index2 = this.fastArrayList.getIndex(); count < index2; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          KeyNameRegistry keyNameRegistry;
          if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) != null) {
            clientModule.setKeyNameRegistry(keyNameRegistry);
          }
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception2);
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
