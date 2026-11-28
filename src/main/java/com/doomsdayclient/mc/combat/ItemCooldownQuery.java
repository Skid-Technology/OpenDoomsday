package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ItemCooldownQuery extends VersionedAccessor {
  public static ItemCooldownQuery getItemCooldownQuery(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (ItemCooldownQuery) Reflector.getObject(ItemCooldownQuery1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (ItemCooldownQuery) Reflector.getObject(ItemCooldownQuery1_9.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemCooldownQuery.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract int createInt(int intValue, Object value);

  public abstract int getInt(Object value);

  public abstract Object getObject(int intValue);

  public abstract int createInt(Object value, Object value2);
}
