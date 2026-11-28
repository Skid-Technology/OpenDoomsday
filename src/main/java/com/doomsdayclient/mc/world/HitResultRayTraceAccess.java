package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class HitResultRayTraceAccess extends VersionedAccessor {
  public static HitResultRayTraceAccess getHitResultRayTraceA(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (HitResultRayTraceAccess) Reflector.getObject(HitResultRayTraceAccess1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_4)) {
        return (HitResultRayTraceAccess) Reflector.getObject(HitResultRayTraceAccess1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_10, minecraftVersion, MinecraftVersion.V1_10_2)) {
        return (HitResultRayTraceAccess) Reflector.getObject(HitResultRayTraceAccess1_10.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (HitResultRayTraceAccess) Reflector.getObject(HitResultRayTraceAccess1_11.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(HitResultRayTraceAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object createObject(Object value, Object value2, Object value3);
}
