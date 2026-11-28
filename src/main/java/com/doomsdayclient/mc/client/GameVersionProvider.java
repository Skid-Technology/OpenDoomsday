package com.doomsdayclient.mc.client;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class GameVersionProvider extends VersionedAccessor {
  private static GameVersionProvider gameVersionProvider;

  public static GameVersionProvider getGameVersionProvide() {
    if (gameVersionProvider == null) {
      gameVersionProvider = getGameVersionProvide(MinecraftVersion.minecraftVersion);
    }

    return gameVersionProvider;
  }

  public static GameVersionProvider getGameVersionProvide(MinecraftVersion minecraftVersion) {
    try {
      if (gameVersionProvider != null) {
        return gameVersionProvider;
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        gameVersionProvider = (GameVersionProvider) Reflector.getObject(GameVersion1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        gameVersionProvider = (GameVersionProvider) Reflector.getObject(GameVersion1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        gameVersionProvider = (GameVersionProvider) Reflector.getObject(GameVersion1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        gameVersionProvider = (GameVersionProvider) Reflector.getObject(GameVersion1_17.class);
      }

      return gameVersionProvider;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GameVersionProvider.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getMcAA();

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract Object buildObject();

  public abstract Object createObject();

  public abstract Object computeObject();
}
