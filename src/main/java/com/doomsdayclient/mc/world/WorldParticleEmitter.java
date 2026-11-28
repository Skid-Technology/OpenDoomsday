package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class WorldParticleEmitter extends VersionedAccessor {
  public static WorldParticleEmitter getWorldParticleEmitt(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (WorldParticleEmitter) Reflector.getObject(WorldParticleEmitter1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (WorldParticleEmitter) Reflector.getObject(WorldParticleEmitter1_15.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WorldParticleEmitter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void execute();

  public abstract void applyObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3);
}
