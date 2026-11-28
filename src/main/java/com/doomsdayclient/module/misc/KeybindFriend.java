package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.keybindfriend.KeybindFriend1_13;
import com.doomsdayclient.module.misc.keybindfriend.KeybindFriend1_14;
import com.doomsdayclient.module.misc.keybindfriend.KeybindFriend1_17;
import com.doomsdayclient.module.misc.keybindfriend.KeybindFriend1_8_9;
import com.doomsdayclient.module.misc.keybindfriend.KeybindFriend1_9;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.StringTable;

public class KeybindFriend extends ClientModule {
  public final KeybindSetting keybindFriend =
      this.findKeybindSetting(StringTable.protectedString22)
          .configure()
          .appendKeyNameRegistry(KeyCode.keyNameRegistry35);

  public static KeybindFriend getKeybindFriend(ModuleManager moduleManager2) {
    return new KeybindFriend(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      KeybindFriend moduleFactory3 = null;
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (KeybindFriend) createObject(KeybindFriend1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (KeybindFriend) createObject(KeybindFriend1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (KeybindFriend) createObject(KeybindFriend1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (KeybindFriend) createObject(KeybindFriend1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (KeybindFriend) createObject(KeybindFriend1_17.class, this);
      }

      return moduleFactory3;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(KeybindFriend.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private KeybindFriend(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_KEYBINDFRIEND, (byte) 5);
  }

  public KeybindFriend(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == this.keybindFriend.getKeyNameRegistry()) {
      this.execute2();
    }
  }

  public void execute2() {
    KeybindFriend keybindFriend2;
    if ((keybindFriend2 = (KeybindFriend) this.append()) != null) {
      keybindFriend2.execute2();
    }
  }
}
