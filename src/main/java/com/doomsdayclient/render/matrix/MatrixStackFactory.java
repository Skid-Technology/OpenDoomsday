package com.doomsdayclient.render.matrix;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public final class MatrixStackFactory {
  public static MatrixStackAccessor getMatrixStackAccesso() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStackAdapter.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_13.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_14.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_15.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_17.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_21_2.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_21_4.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStackViewAdapter1_21_5.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_21_6.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStack1_21_9.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStackViewAdapter26_1.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStackViewAdapter26_2.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        return (MatrixStackAccessor) Reflector.getObject(MatrixStackViewAdapter26_3.class);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }
}
