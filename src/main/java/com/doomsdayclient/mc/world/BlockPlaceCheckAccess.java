package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.module.player.Scaffold;
import com.doomsdayclient.reflect.Reflector;

public abstract class BlockPlaceCheckAccess extends VersionedAccessor {
  public static BlockPlaceCheckAccess getBlockPlaceCheckAcc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_18.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_19.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V26_3)) {
        return (BlockPlaceCheckAccess) Reflector.getObject(BlockPlaceCheckAccess1_21_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockPlaceCheckAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract boolean matchesScaffold(Scaffold scaffold, Object value);
}
