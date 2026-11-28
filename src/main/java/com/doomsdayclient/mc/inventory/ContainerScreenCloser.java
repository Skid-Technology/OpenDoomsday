package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ContainerScreenCloser extends VersionedAccessor {
  public static ContainerScreenCloser getContainerScreenClo(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (ContainerScreenCloser) Reflector.getObject(ContainerScreenCloser1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (ContainerScreenCloser) Reflector.getObject(ContainerScreenCloser1_11.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ContainerScreenCloser.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void execute();
}
