package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class SwingProgressAccess extends VersionedAccessor {
  public static SwingProgressAccess getSwingProgressAcces(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (SwingProgressAccess) Reflector.getObject(SwingProgressAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (SwingProgressAccess) Reflector.getObject(SwingProgressAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V26_3)) {
        return (SwingProgressAccess) Reflector.getObject(SwingProgressAccess1_19_4.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(SwingProgressAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract float createFloat(Object value, float floatValue);

  public abstract float computeFloat(Object value, float floatValue);
}
