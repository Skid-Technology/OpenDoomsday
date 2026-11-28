package com.doomsdayclient.mc.client;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class GameSettingsHelper {
  public static GameSettingsHelper getGameSettingsHelper(ModuleManager moduleManager) {
    GameSettingsHelper gameSettingsHelper = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        gameSettingsHelper = (GameSettingsHelper) Reflector.getObject(GameSettingsHelper1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        gameSettingsHelper = (GameSettingsHelper) Reflector.getObject(GameSettingsHelper1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        gameSettingsHelper = (GameSettingsHelper) Reflector.getObject(GameSettingsHelper1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        gameSettingsHelper = (GameSettingsHelper) Reflector.getObject(GameSettingsHelper1_17.class);
      }

      gameSettingsHelper.setModuleManager(moduleManager);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GameSettingsHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return gameSettingsHelper;
  }

  public abstract void setModuleManager(ModuleManager moduleManager);

  public abstract void update();
}
