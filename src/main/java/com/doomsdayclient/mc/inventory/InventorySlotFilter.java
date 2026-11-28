package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class InventorySlotFilter extends VersionedAccessor {
  public static InventorySlotFilter getInventorySlotFilte(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (InventorySlotFilter) Reflector.getObject(InventorySlotFilter1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        return (InventorySlotFilter) Reflector.getObject(InventorySlotFilter1_18.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V26_3)) {
        return (InventorySlotFilter) Reflector.getObject(InventorySlotFilter1_19.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InventorySlotFilter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract int getInt(Object value);

  public abstract boolean matchesObject(Object value);
}
