package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class BlockEntityLookup extends VersionedAccessor {
  public static BlockEntityLookup getBlockEntityLookup(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (BlockEntityLookup) Reflector.getObject(BlockEntityLookup1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (BlockEntityLookup) Reflector.getObject(BlockEntityLookup1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (BlockEntityLookup) Reflector.getObject(BlockEntityLookup1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        return (BlockEntityLookup) Reflector.getObject(BlockEntityLookup1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockEntityLookup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object createObject(Object value, Object value2);
}
