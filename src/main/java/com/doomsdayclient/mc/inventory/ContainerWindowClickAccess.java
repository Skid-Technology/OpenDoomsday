package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ContainerWindowClickAccess extends VersionedAccessor {
  public static ContainerWindowClickAccess getContainerWindowCli(
      MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (ContainerWindowClickAccess)
            Reflector.getObject(ContainerWindowClickAccess1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (ContainerWindowClickAccess)
            Reflector.getObject(ContainerWindowClickAccess1_9.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ContainerWindowClickAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, Object value);
}
