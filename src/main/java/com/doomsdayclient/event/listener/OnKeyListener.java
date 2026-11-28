package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnKeyEvent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.util.collections.FastArrayList;
import org.lwjgl.input.Keyboard;

public class OnKeyListener extends OnKeyEvent {
  private final EventDispatchGuard eventDispatchGuard;
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList = new FastArrayList();

  public OnKeyListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    this.setClientModule(this.moduleManager.elytraSwap);
    this.setClientModule(this.moduleManager.aimAssist);
    this.setClientModule(this.moduleManager.aimAssist2);
    this.setClientModule(this.moduleManager.keybindPearl);
    this.setClientModule(this.moduleManager.keybindFriend);
    this.setClientModule(this.moduleManager.refill);
    onKeyEvent = this;
  }

  @Override
  public boolean isActive() {
    HookProfiler.setObject(this);
    boolean active = false;

    try {
      if (this.moduleManager.doomsDay.pressed) {
        return false;
      }

      int eventKey = Keyboard.getEventKey();
      if (this.moduleManager.clickGui != null && this.moduleManager.clickGui.initialized) {
        return this.moduleManager.clickGui.isActive4();
      }

      if (this.moduleManager.terminal != null && this.moduleManager.terminal.initialized) {
        return this.moduleManager.terminal.isActive4();
      }

      if (eventKey != 0) {
        byte byteValue = 0;
        if (Keyboard.getEventKeyState()) {
          byteValue = 1;
          if (this.moduleManager.minecraftBridge.gameScreenStateAccess != null) {
            Object keyNameRegistry;
            if ((keyNameRegistry =
                    this.moduleManager.minecraftBridge.gameScreenStateAccess.getObject())
                == null) {
              try {
                if (this.moduleManager.minecraftBridge.gameScreenStateAccess.isActive()) {
                  return false;
                }

                KeyNameRegistry[] keyNameRegistries;
                if ((keyNameRegistries = this.moduleManager.bindSetting.getKeyNameRegistries())
                        != null
                    && keyNameRegistries.length > 0) {
                  byte byteValue2 = 1;

                  for (int keyNameRegistryIndex = 0;
                      keyNameRegistryIndex < keyNameRegistries.length;
                      keyNameRegistryIndex++) {
                    if (!KeyboardDevice.matchesLong(0L, keyNameRegistries[keyNameRegistryIndex])) {
                      byteValue2 = 0;
                      break;
                    }
                  }

                  if (byteValue2 != 0) {
                    this.moduleManager.doomsDay.setDoomsdayResourceUr(
                        this.moduleManager.doomsDay.doomsdayResourceUrlHelper);
                  }
                }
              } catch (Throwable exception) {
                ClientLog.applyThrowable(exception);
              }

              int count = 0;

              for (int index = this.moduleManager.fastArrayList.getIndex();
                  count < index;
                  count++) {
                ModuleFactory moduleFactory;
                if ((moduleFactory =
                                (ModuleFactory) this.moduleManager.fastArrayList.getObject(count))
                            .keybindSetting
                        != null
                    && moduleFactory.keybindSetting.getKeyNameRegistry() != null
                    && moduleFactory.keybindSetting.getKeyNameRegistry().count == eventKey) {
                  try {
                    moduleFactory.refresh();
                    if ((moduleFactory == this.moduleManager.clickGui
                            || moduleFactory == this.moduleManager.terminal)
                        && moduleFactory.initialized) {
                      active = true;
                      break;
                    }
                  } catch (Throwable exception2) {
                    this.eventDispatchGuard.applyModuleFactory(moduleFactory, exception2);
                  }
                }
              }

              count = 0;

              for (int index2 = this.fastArrayList.getIndex(); count < index2; count++) {
                ClientModule clientModule;
                if ((clientModule = (ClientModule) this.fastArrayList.getObject(count))
                    .initialized) {
                  try {
                    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(eventKey)) != null) {
                      clientModule.setKeyNameRegistry((KeyNameRegistry) keyNameRegistry);
                    }
                  } catch (Throwable exception3) {
                    this.eventDispatchGuard.applyModuleFactory(clientModule, exception3);
                  }
                }
              }
            } else if (this.moduleManager.minecraftBridge.keyBindingQuery == null
                || keyNameRegistry.hashCode() == 1843595797
                || !this.moduleManager.minecraftBridge.keyBindingQuery.isActive()) {
              active = this.matchesObject(keyNameRegistry, eventKey);
            }
          }
        }

        if (eventKey != -1) {
          int count2 = 0;

          for (int index3 = this.fastArrayList.getIndex(); count2 < index3; count2++) {
            ClientModule clientModule2;
            if ((clientModule2 = (ClientModule) this.fastArrayList.getObject(count2)).initialized) {
              try {
                if (clientModule2.matchesKeyNameRegistry(
                    KeyCode.findKeyNameRegistry(eventKey), byteValue)) {
                  active = true;
                  break;
                }
              } catch (Throwable exception4) {
                this.eventDispatchGuard.applyModuleFactory(clientModule2, exception4);
              }
            }
          }
        }
      }
    } catch (Throwable exception5) {
      ClientLog.applyThrowable(exception5);
    }

    return ((active));
  }

  private boolean matchesObject(Object value, int intValue) {
    if (this.moduleManager.clickGui != null
        && this.moduleManager.clickGui.guiActionListener != value
        && this.moduleManager.terminal.guiActionListener != value) {
      ClickGui clickGui = this.moduleManager.clickGui;
      if (this.moduleManager.clickGui.keybindSetting != null
          && clickGui.keybindSetting.getKeyNameRegistry() != null
          && clickGui.keybindSetting.getKeyNameRegistry().count == intValue) {
        try {
          clickGui.refresh();
          if (clickGui.initialized) {
            return true;
          }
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
          if (terminal.initialized) {
            return true;
          }
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(terminal, exception2);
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
