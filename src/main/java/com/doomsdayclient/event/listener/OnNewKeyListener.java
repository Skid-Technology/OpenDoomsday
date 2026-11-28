package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnNewKeyEvent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.client.GameScreenStateAccess;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.util.collections.FastArrayList;

public class OnNewKeyListener extends OnNewKeyEvent {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnNewKeyListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager2 = doomsDay.moduleManager;
    this.moduleManager = moduleManager2;
    this.setClientModule(moduleManager2.elytraSwap);
    this.setClientModule(moduleManager2.aimAssist);
    this.setClientModule(moduleManager2.keybindPearl);
    this.setClientModule(moduleManager2.aimAssist2);
    this.setClientModule(moduleManager2.keybindFriend);
    this.setClientModule(moduleManager2.freecam);
    this.setClientModule(moduleManager2.refill);
    onNewKeyEvent = this;
  }

  @Override
  public boolean matchesLong(
      long longValue, int intValue, int intValue2, int intValue3, int intValue4) {
    HookProfiler.setObject(this);
    boolean flag = false;

    try {
      if (this.moduleManager.doomsDay.pressed) {
        return false;
      }

      if (this.moduleManager.clickGui != null && this.moduleManager.clickGui.initialized) {
        try {
          KeyNameRegistry keyNameRegistry;
          if ((keyNameRegistry = KeyCode.getKeyNameRegistry(intValue)) != null) {
            return this.moduleManager.clickGui.matchesLong(
                longValue, keyNameRegistry, intValue3, intValue2, intValue4);
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(this.moduleManager.clickGui, exception);
        }
      }

      if (this.moduleManager.terminal != null && this.moduleManager.terminal.initialized) {
        try {
          KeyNameRegistry keyNameRegistry2;
          if ((keyNameRegistry2 = KeyCode.getKeyNameRegistry(intValue)) != null) {
            return this.moduleManager.terminal.matchesLong(
                longValue, keyNameRegistry2, intValue3, intValue2, intValue4);
          }
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(this.moduleManager.terminal, exception2);
        }
      }

      if (this.moduleManager.minecraftBridge.gameScreenStateAccess != null) {
        GameScreenStateAccess gameScreenStateAccess =
            this.moduleManager.minecraftBridge.gameScreenStateAccess;
        Object value = this.moduleManager.minecraftBridge.gameScreenStateAccess.getObject();
        boolean active = gameScreenStateAccess.isActive();
        if (value != null) {
          if (this.moduleManager.minecraftBridge.keyBindingQuery != null
              && value.hashCode() != 1843595797) {
            if (!this.moduleManager.minecraftBridge.keyBindingQuery.isActive() && !active) {
              flag = this.matchesObject(value, intValue, intValue3);
            }
          } else if (!active) {
            flag = this.matchesObject(value, intValue, intValue3);
          }
        } else {
          try {
            KeyNameRegistry[] keyNameRegistries;
            if ((keyNameRegistries = this.moduleManager.bindSetting.getKeyNameRegistries()) != null
                && keyNameRegistries.length > 0) {
              byte byteValue = 1;

              for (int keyNameRegistryIndex = 0;
                  keyNameRegistryIndex < keyNameRegistries.length;
                  keyNameRegistryIndex++) {
                if (!KeyboardDevice.matchesLong(
                    this.moduleManager.minecraftBridge.gameWindowTimer.getLong(),
                    keyNameRegistries[keyNameRegistryIndex])) {
                  byteValue = 0;
                  break;
                }
              }

              if (byteValue != 0) {
                this.moduleManager.doomsDay.setDoomsdayResourceUr(
                    this.moduleManager.doomsDay.doomsdayResourceUrlHelper);
              }
            }
          } catch (Throwable exception3) {
            ClientLog.applyThrowable(exception3);
          }

          if (intValue3 == 1 && this.matchesInt(intValue, active)) {
            flag = true;
          }
        }
      } else if (intValue3 == 1 && this.matchesInt(intValue, false)) {
        flag = true;
      }

      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule;
        if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
          try {
            KeyNameRegistry keyNameRegistry3;
            if ((keyNameRegistry3 = KeyCode.getKeyNameRegistry(intValue)) != null
                && clientModule.matchesKeyNameRegistry(keyNameRegistry3, intValue3)) {
              flag = true;
              break;
            }
          } catch (Throwable exception4) {
            this.eventDispatchGuard.applyModuleFactory(clientModule, exception4);
          }
        }
      }

      try {
        if (!flag) {
          synchronized (RenderSystemSettings.compactArrayList) {
            for (int index2 = 0;
                index2 < RenderSystemSettings.compactArrayList.getIndex();
                index2++) {
              RenderSystemSettings renderSystemSettings =
                  (RenderSystemSettings) RenderSystemSettings.compactArrayList.getObject(index2);
            }
          }
        }
      } catch (Throwable exception5) {
        ClientLog.applyThrowable(exception5);
      }
    } catch (Throwable exception6) {
      ClientLog.applyThrowable(exception6);
    }

    return ((flag));
  }

  private boolean matchesObject(Object value, int intValue, int intValue2) {
    if (this.moduleManager.clickGui != null) {
      ClickGui clickGui = this.moduleManager.clickGui;
      if (this.moduleManager.clickGui.keybindSetting != null
          && clickGui.keybindSetting.getKeyNameRegistry() != null
          && clickGui.keybindSetting.getKeyNameRegistry().index == intValue) {
        try {
          if (intValue2 == 1 && this.moduleManager.terminal.guiActionListener != value) {
            clickGui.refresh();
            if (clickGui.initialized) {
              return true;
            }
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clickGui, exception);
        }
      }
    }

    if (this.moduleManager.terminal != null) {
      Terminal terminal = this.moduleManager.terminal;
      if (this.moduleManager.terminal.keybindSetting != null
          && terminal.keybindSetting.getKeyNameRegistry() != null
          && terminal.keybindSetting.getKeyNameRegistry().index == intValue) {
        try {
          if (intValue2 == 1 && this.moduleManager.terminal.guiActionListener != value) {
            terminal.refresh();
            if (terminal.initialized) {
              return true;
            }
          }
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(terminal, exception2);
        }
      }
    }

    return false;
  }

  public boolean matchesInt(int intValue, boolean flag) {
    if (!flag) {
      int entryIndex = 0;

      for (int index = this.moduleManager.fastArrayList.getIndex();
          entryIndex < index;
          entryIndex++) {
        ModuleFactory moduleFactory;
        if ((moduleFactory = (ModuleFactory) this.moduleManager.fastArrayList.getObject(entryIndex))
                    .keybindSetting
                != null
            && moduleFactory.keybindSetting.getKeyNameRegistry() != null
            && moduleFactory.keybindSetting.getKeyNameRegistry().index == intValue) {
          try {
            moduleFactory.refresh();
            if ((moduleFactory == this.moduleManager.clickGui
                    || moduleFactory == this.moduleManager.terminal)
                && moduleFactory.initialized) {
              return true;
            }
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
            this.eventDispatchGuard.applyModuleFactory(moduleFactory, exception);
          }
        }
      }

      entryIndex = 0;

      for (int index2 = this.fastArrayList.getIndex(); entryIndex < index2; entryIndex++) {
        ClientModule clientModule;
        if ((clientModule = (ClientModule) this.fastArrayList.getObject(entryIndex)).initialized) {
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

    return false;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
