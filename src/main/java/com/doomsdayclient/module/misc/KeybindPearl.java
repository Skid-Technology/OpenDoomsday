package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.keybindpearl.KeybindPearlMode1_13;
import com.doomsdayclient.module.misc.keybindpearl.KeybindPearlMode1_14;
import com.doomsdayclient.module.misc.keybindpearl.KeybindPearlMode1_17;
import com.doomsdayclient.module.misc.keybindpearl.KeybindPearlMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.StringTable;

public class KeybindPearl extends ClientModule {
  public final BooleanSetting keybindPearl =
      this.getBooleanSetting(StringTable.STR_INSTANT).appendBoolean(false);
  public final KeybindSetting pearlBind =
      this.findKeybindSetting(StringTable.STR_PEARLBIND)
          .appendProtectedString2(StringTable.STR_PEARL_BIND)
          .appendKeyNameRegistry(KeyCode.keyNameRegistry35)
          .configure();

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static KeybindPearl getKeybindPearl(ModuleManager moduleManager2) {
    return new KeybindPearl(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      KeybindPearl moduleFactory3 = null;
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (KeybindPearl) createObject(KeybindPearlMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (KeybindPearl) createObject(KeybindPearlMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (KeybindPearl) createObject(KeybindPearlMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (KeybindPearl) createObject(KeybindPearlMode1_17.class, this);
      }

      return moduleFactory3;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(KeybindPearl.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private KeybindPearl(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_KEYBINDPEARL, (byte) 5);
  }

  public KeybindPearl(KeybindPearl keybindPearl2) {
    super(keybindPearl2);
  }

  @Override
  public void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == this.pearlBind.getKeyNameRegistry()) {
      this.execute2();
    }
  }

  public void execute2() {
    KeybindPearl keybindPearl2;
    if ((keybindPearl2 = (KeybindPearl) this.append()) != null) {
      keybindPearl2.execute2();
    }
  }

  public void execute28() {
    KeybindPearl keybindPearl2;
    if ((keybindPearl2 = (KeybindPearl) this.append()) != null) {
      keybindPearl2.execute28();
    }
  }

  public int getInt() {
    KeybindPearl keybindPearl2;
    return (keybindPearl2 = (KeybindPearl) this.append()) != null ? keybindPearl2.getInt() : -1;
  }
}
