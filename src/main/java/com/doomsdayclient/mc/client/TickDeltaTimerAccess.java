package com.doomsdayclient.mc.client;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class TickDeltaTimerAccess extends VersionedAccessor {
  public float x = 50.0F;

  public static TickDeltaTimerAccess getTickDeltaTimerAcce(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_4)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_10, minecraftVersion, MinecraftVersion.V1_10_2)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_10.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_11_2)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_11.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_12, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_12.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        return (TickDeltaTimerAccess) Reflector.getObject(TickDeltaTimerAccessAdapter1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(TickDeltaTimerAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void setFloat(float floatValue);

  public abstract float getFloat();

  public void applyObject(Object value, Object value2) {}
}
