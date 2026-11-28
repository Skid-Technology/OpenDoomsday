package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class EquippedHandsAccess extends VersionedAccessor {
  public static EquippedHandsAccess getEquippedHandsAcces(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (EquippedHandsAccess) Reflector.getObject(EquippedHandsAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (EquippedHandsAccess) Reflector.getObject(EquippedHandsAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V26_3)) {
        return (EquippedHandsAccess) Reflector.getObject(EquippedHandsAccess1_19_4.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EquippedHandsAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract Object getObject(Object value);

  public abstract Object createObject(Object value, Object value2);

  public abstract Object computeObject(Object value, Object value2);
}
