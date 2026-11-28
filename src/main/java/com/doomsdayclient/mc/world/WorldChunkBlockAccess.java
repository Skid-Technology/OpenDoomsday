package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class WorldChunkBlockAccess extends VersionedAccessor {
  private static final WorldChunkBlockAccess WORLD_CHUNK_BLOCK_ACCESS =
      findWorldChunkBlockAcc(MinecraftVersion.minecraftVersion);

  public static WorldChunkBlockAccess getWorldChunkBlockAcc(MinecraftVersion minecraftVersion) {
    return WORLD_CHUNK_BLOCK_ACCESS;
  }

  private static WorldChunkBlockAccess findWorldChunkBlockAcc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_19_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_20.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_20_2)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_20_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, minecraftVersion, MinecraftVersion.V1_20_4)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_20_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, minecraftVersion, MinecraftVersion.V1_20_6)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_20_5.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_21.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V26_3)) {
        return (WorldChunkBlockAccess) Reflector.getObject(WorldChunkBlockAccess1_21_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WorldChunkBlockAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract Object getObject(Object value);

  public abstract Object findObject(Object value);

  public abstract String getString(Object value);

  public abstract String findString(Object value);

  public abstract Object fromObject(Object value);

  public abstract Object parseObject(Object value);

  public abstract String parseString(Object value);

  public abstract String createString(Object value);

  public abstract Object getObject(int intValue);

  public abstract Object createObject(Object value);

  public abstract Object lookupObject(Object value);

  public abstract Object getObject(String text);

  public abstract Object createObject(String text, String text2);

  public static Object buildObject() {
    return WORLD_CHUNK_BLOCK_ACCESS.getObject();
  }

  public static Object createObject() {
    return WORLD_CHUNK_BLOCK_ACCESS.readObject();
  }

  public static Object getObject2(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.fromObject(value);
  }

  public static Object getObject3(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.parseObject(value);
  }

  public static String lookupString(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.parseString(value);
  }

  public static String getString2(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.createString(value);
  }

  public static Object findObject(int intValue) {
    return WORLD_CHUNK_BLOCK_ACCESS.getObject(intValue);
  }

  public static Object getObject4(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.getObject(value);
  }

  public static Object getObject5(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.findObject(value);
  }

  public static String getString3(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.getString(value);
  }

  public static String getString4(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.findString(value);
  }

  public static Object getObject6(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.createObject(value);
  }

  public static Object getObject7(Object value) {
    return WORLD_CHUNK_BLOCK_ACCESS.lookupObject(value);
  }

  public static Object findObject(String text) {
    return WORLD_CHUNK_BLOCK_ACCESS.getObject(text);
  }

  public static Object computeObject(String text, String text2) {
    return WORLD_CHUNK_BLOCK_ACCESS.createObject(text, text2);
  }
}
