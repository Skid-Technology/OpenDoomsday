package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class FramebufferIdAccess extends VersionedAccessor {
  private static FramebufferIdAccess framebufferIdAccess;

  public static FramebufferIdAccess getFramebufferIdAcces(MinecraftVersion minecraftVersion) {
    if (framebufferIdAccess == null) {
      framebufferIdAccess = findFramebufferIdAcces(minecraftVersion);
    }

    return framebufferIdAccess;
  }

  private static FramebufferIdAccess findFramebufferIdAcces(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_8.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_1)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_16_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_21_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_21_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V26_3)) {
        return (FramebufferIdAccess) Reflector.getObject(FramebufferIdAccess1_21_5.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FramebufferIdAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public static int findInt(Object value) {
    FramebufferIdAccess framebufferIdAcces;
    return (framebufferIdAcces = getFramebufferIdAcces(MinecraftVersion.minecraftVersion)) != null
        ? framebufferIdAcces.getInt(value)
        : -1;
  }

  public abstract int getInt(Object value);
}
