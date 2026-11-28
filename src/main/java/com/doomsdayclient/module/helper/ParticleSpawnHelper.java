package com.doomsdayclient.module.helper;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public abstract class ParticleSpawnHelper {
  public static final ParticleSpawnHelper PARTICLE_SPAWN_HELPER = getParticleSpawnHelpe();
  public float x;
  public float y;
  public float z;
  public float width;
  public float height;
  public float yaw;
  public float pitch;
  public float scale;

  private static ParticleSpawnHelper getParticleSpawnHelpe() {
    MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return (ParticleSpawnHelper) Reflector.getObject(ParticleSpawn1_8.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return (ParticleSpawnHelper) Reflector.getObject(ParticleSpawn1_13.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return (ParticleSpawnHelper) Reflector.getObject(ParticleSpawn1_16.class);
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? (ParticleSpawnHelper) Reflector.getObject(ParticleSpawn1_20.class)
          : null;
    }
  }

  public abstract void update();

  public abstract float getFloat();

  public abstract float readFloat();

  public abstract void setFloat(float floatValue);

  public abstract void applyFloat(float floatValue);

  public void setHeight(float height2) {
    this.height = height2;
  }

  public void setYaw(float yaw2) {
    this.yaw = yaw2;
  }
}
