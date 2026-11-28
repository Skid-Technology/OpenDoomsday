package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.reflect.Reflector;

public abstract class ScreenSlotIndexAccess extends VersionedAccessor {
  public WorldStateAdapter worldStateAdapter;

  public static ScreenSlotIndexAccess getScreenSlotIndexAcc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (ScreenSlotIndexAccess) Reflector.getObject(ScreenSlotIndexAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (ScreenSlotIndexAccess) Reflector.getObject(ScreenSlotIndexAccess1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_1)) {
        return (ScreenSlotIndexAccess) Reflector.getObject(ScreenSlotIndexAccess1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (ScreenSlotIndexAccess) Reflector.getObject(ScreenSlotIndexAccess1_16_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ScreenSlotIndexAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public void setWorldStateAdapter(WorldStateAdapter worldStateAdapter2) {
    this.worldStateAdapter = worldStateAdapter2;
  }

  public abstract int getInt(Object value);

  public void applyObject(Object value, int intValue, int intValue2, float floatValue) {}

  public void setObject(Object object) {}
}
