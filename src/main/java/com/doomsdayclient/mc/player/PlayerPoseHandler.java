package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class PlayerPoseHandler extends VersionedAccessor {
  public float x = 50.0F;

  public static PlayerPoseHandler getPlayerPoseHandler(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_8.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_1)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_15_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        return (PlayerPoseHandler) Reflector.getObject(PlayerPose1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PlayerPoseHandler.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void setObject(Object object);

  public abstract void applyObject(Object value);

  public abstract void applyObject(Object value, int intValue);

  public abstract Object getObject(Object value);
}
