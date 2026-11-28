package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.autorespawn.AutoRespawnMode1_13;
import com.doomsdayclient.module.player.autorespawn.AutoRespawnMode1_14;
import com.doomsdayclient.module.player.autorespawn.AutoRespawnMode1_17;
import com.doomsdayclient.module.player.autorespawn.AutoRespawnMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class AutoRespawn extends ClientModule {
  public final BooleanSetting autoRespawn = this.getBooleanSetting(StringTable.STR_INSTANT);

  public AutoRespawn(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTORESPAWN, (byte) 1);
  }

  public AutoRespawn(AutoRespawn autoRespawn2) {
    super(autoRespawn2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoRespawn getAutoRespawn(ModuleManager moduleManager2) {
    return new AutoRespawn(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoRespawn moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoRespawn) createObject(AutoRespawnMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoRespawn) createObject(AutoRespawnMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoRespawn) createObject(AutoRespawnMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoRespawn) createObject(AutoRespawnMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoRespawn.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
