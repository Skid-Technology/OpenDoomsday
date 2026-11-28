package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class MovementFixAdapter {
  public ModuleManager moduleManager;
  public static boolean enabled;

  public static MovementFixAdapter getMovementFixAdapter(ModuleManager moduleManager2) {
    MovementFixAdapter movementFixAdapter = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        movementFixAdapter =
            (MovementFixAdapter) Reflector.getObject(MovementStrafeCorrection1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        movementFixAdapter =
            (MovementFixAdapter) Reflector.getObject(MovementStrafeCorrection1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        movementFixAdapter = (MovementFixAdapter) Reflector.getObject(MovementFix1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        movementFixAdapter = (MovementFixAdapter) Reflector.getObject(MovementFix1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_21_1)) {
        movementFixAdapter = (MovementFixAdapter) Reflector.getObject(MovementFix1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V26_3)) {
        movementFixAdapter = (MovementFixAdapter) Reflector.getObject(MovementFix1_21_2.class);
      }

      movementFixAdapter.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MovementFixAdapter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return movementFixAdapter;
  }

  public abstract void applyObject(Object value, Object value2, float floatValue);
}
