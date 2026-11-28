package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnNewMouseButtonEvent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnNewMouseButtonListener extends OnNewMouseButtonEvent {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnNewMouseButtonListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager2 = doomsDay.moduleManager;
    this.moduleManager = moduleManager2;
    this.setClientModule(moduleManager2.elytraSwap);
    this.setClientModule(moduleManager2.keybindFriend);
    this.setClientModule(moduleManager2.keybindPearl);
    this.setClientModule(moduleManager2.aimAssist);
    this.setClientModule(moduleManager2.aimAssist2);
    this.setClientModule(moduleManager2.antiMisclick);
    this.setClientModule(moduleManager2.itemScroller);
    this.setClientModule(moduleManager2.refill);
    onNewMouseButtonEvent = this;
  }

  @Override
  public boolean matchesLong(long longValue, int intValue, int intValue2, int intValue3) {
    HookProfiler.setObject(this);
    intValue = -intValue - 100;
    byte byteValue = 0;

    try {
      if (this.moduleManager.clickGui != null && this.moduleManager.clickGui.initialized) {
        try {
          KeyNameRegistry keyNameRegistry;
          if ((keyNameRegistry = KeyCode.getKeyNameRegistry(intValue)) != null
              && this.moduleManager.clickGui.matchesLong(longValue, keyNameRegistry, intValue2)) {
            return true;
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(this.moduleManager.clickGui, exception);
        }
      }

      if (this.moduleManager.terminal != null && this.moduleManager.terminal.initialized) {
        try {
          KeyNameRegistry keyNameRegistry2;
          if ((keyNameRegistry2 = KeyCode.getKeyNameRegistry(intValue)) != null
              && this.moduleManager.terminal.matchesLong(longValue, keyNameRegistry2, intValue2)) {
            return true;
          }
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(this.moduleManager.terminal, exception2);
        }
      }

      if (intValue2 == 1) {
        if (this.moduleManager.minecraftBridge.gameScreenStateAccess != null) {
          Object value;
          if ((value = this.moduleManager.minecraftBridge.gameScreenStateAccess.getObject())
              == null) {
            if (intValue2 == 1) {
              this.setInt(intValue);
            }
          } else if (this.moduleManager.minecraftBridge.keyBindingQuery != null) {
            if (!this.moduleManager.minecraftBridge.keyBindingQuery.isActive()) {
              this.applyObject(value, intValue);
            }
          } else {
            this.applyObject(value, intValue);
          }
        } else if (intValue2 == 1) {
          this.setInt(intValue);
        }
      }

      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule;
        if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            KeyNameRegistry keyNameRegistry3;
            if ((keyNameRegistry3 = KeyCode.getKeyNameRegistry(intValue)) != null
                && clientModule.matchesKeyNameRegistry(keyNameRegistry3, intValue2)) {
              byteValue = 1;
              break;
            }
          } catch (Throwable exception3) {
            this.eventDispatchGuard.applyModuleFactory(clientModule, exception3);
          }
        }
      }
    } catch (Throwable exception4) {
      ClientLog.applyThrowable(exception4);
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
          && clickGui.keybindSetting.getKeyNameRegistry().index == intValue) {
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
          && terminal.keybindSetting.getKeyNameRegistry().index == intValue) {
        try {
          terminal.refresh();
          return;
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(terminal, exception2);
        }
      }
    }
  }

  public void setInt(int intValue) {
    int count = 0;

    for (int index = this.moduleManager.fastArrayList.getIndex(); count < index; count++) {
      ModuleFactory moduleFactory;
      if ((moduleFactory = (ModuleFactory) this.moduleManager.fastArrayList.getObject(count))
                  .keybindSetting
              != null
          && moduleFactory.keybindSetting.getKeyNameRegistry() != null
          && moduleFactory.keybindSetting.getKeyNameRegistry().index == intValue) {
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
          if ((keyNameRegistry = KeyCode.getKeyNameRegistry(intValue)) != null) {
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
