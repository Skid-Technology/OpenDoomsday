package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class BlockStateLookup extends VersionedAccessor {
  public static BlockStateLookup getBlockStateLookup(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (BlockStateLookup) Reflector.getObject(BlockStateLookup1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (BlockStateLookup) Reflector.getObject(BlockStateLookup1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        return (BlockStateLookup) Reflector.getObject(BlockStateLookup1_19_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (BlockStateLookup) Reflector.getObject(BlockStateLookup1_20.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V26_3)) {
        return (BlockStateLookup) Reflector.getObject(BlockStateLookup1_21_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockStateLookup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject(Object value);
}
