package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;

public abstract class BlockStateAdapter {
  public static BlockStateAdapter getBlockStateAdapter() {
    BlockStateAdapter blockStateAdapter = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockState1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockState1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockState1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockProperty1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockProperty1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockProperty1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        blockStateAdapter = (BlockStateAdapter) Reflector.getObject(BlockState1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockStateAdapter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return blockStateAdapter;
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  public abstract void update();

  public abstract void setObject(Object object);

  public abstract BlockRayResult getBlockRayResult(Object value);

  public abstract FastHashMap getFastHashMap();

  public abstract FastArrayList getFastArrayList();

  public abstract FastArrayList getFastArrayList2();

  public abstract FastArrayList getFastArrayList3();
}
