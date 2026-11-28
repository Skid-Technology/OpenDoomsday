package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class IndexedItemLookup extends VersionedAccessor {
  public static IndexedItemLookup getIndexedItemLookup(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (IndexedItemLookup) Reflector.getObject(IndexedItemLookup1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_4)) {
        return (IndexedItemLookup) Reflector.getObject(IndexedItemLookup1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_10, minecraftVersion, MinecraftVersion.V1_10_2)) {
        return (IndexedItemLookup) Reflector.getObject(IndexedItemLookup1_10.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (IndexedItemLookup) Reflector.getObject(IndexedItemLookup1_11.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(IndexedItemLookup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object createObject(Object value, int intValue);
}
