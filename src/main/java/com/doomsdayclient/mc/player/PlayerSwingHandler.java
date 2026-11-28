package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class PlayerSwingHandler extends VersionedAccessor {
  public static PlayerSwingHandler getPlayerSwingHandler(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (PlayerSwingHandler) Reflector.getObject(PlayerSwing1_17.class);
      }

      return new PlayerSwingHandler();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PlayerSwingHandler.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public void applyObject(Object value, boolean flag) {}
}
