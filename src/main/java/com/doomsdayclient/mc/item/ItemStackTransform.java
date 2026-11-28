package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ItemStackTransform extends VersionedAccessor {
  public static ItemStackTransform getItemStackTransform(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (ItemStackTransform) Reflector.getObject(ItemStackTransform1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V26_3)) {
        return (ItemStackTransform) Reflector.getObject(ItemStackTransform1_19_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemStackTransform.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject(Object value);
}
