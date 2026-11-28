package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class DrawContextFactory extends VersionedAccessor {
  public static DrawContextFactory getDrawContextFactory(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (DrawContextFactory) Reflector.getObject(DrawContext1_20.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        return (DrawContextFactory) Reflector.getObject(DrawContext1_21_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        return (DrawContextFactory) Reflector.getObject(DrawContext1_21_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        return (DrawContextFactory) Reflector.getObject(DrawContext1_21_5.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V26_3)) {
        return (DrawContextFactory) Reflector.getObject(DrawContext1_21_6.class);
      }

      return new DrawContextFactory();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(DrawContextFactory.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public Object getObject(Object value) {
    return value;
  }
}
