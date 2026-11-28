package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.sneak.SneakMode1_13;
import com.doomsdayclient.module.player.sneak.SneakMode1_14;
import com.doomsdayclient.module.player.sneak.SneakMode1_17;
import com.doomsdayclient.module.player.sneak.SneakMode1_8;
import com.doomsdayclient.text.StringTable;

public class Sneak extends ClientModule {
  public Sneak(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.protectedString34, (byte) 1);
  }

  public Sneak(Sneak sneak) {
    super(sneak);
  }

  public static Sneak getSneak(ModuleManager moduleManager2) {
    return new Sneak(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && !MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_2));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Sneak moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Sneak) createObject(SneakMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Sneak) createObject(SneakMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Sneak) createObject(SneakMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Sneak) createObject(SneakMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Sneak.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
