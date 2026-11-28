package com.doomsdayclient.mc.physics;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class EntityReachCalculator extends VersionedAccessor {
  public static EntityReachCalculator getEntityReachCalcula(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (EntityReachCalculator) Reflector.getObject(EntityReachCalculator1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V26_3)) {
        return (EntityReachCalculator) Reflector.getObject(EntityReachCalculator1_18.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EntityReachCalculator.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract double createDouble(
      Object value, Object value2, Object value3, double doubleValue);
}
