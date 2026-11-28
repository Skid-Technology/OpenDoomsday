package com.doomsdayclient.mc.window;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class GameWindowTimer extends VersionedAccessor {
  public static GameWindowTimer getGameWindowTimer(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_8.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_3)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14_4, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_14_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        return (GameWindowTimer) Reflector.getObject(GameWindowTimer1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GameWindowTimer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public long getLong() {
    return 0L;
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }

  public int getInt() {
    return 0;
  }

  public int readInt() {
    return 0;
  }

  public Object buildObject() {
    return null;
  }

  public int buildInt() {
    return 0;
  }

  public int createInt() {
    return 0;
  }

  public float getFloat() {
    return 1.0F;
  }

  public void applyObject(
      Object value, float floatValue, float floatValue2, int intValue, int intValue2) {}

  public void applyObject(Object value, float floatValue, float floatValue2, int intValue) {}
}
