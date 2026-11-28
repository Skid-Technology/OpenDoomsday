package com.doomsdayclient.mc.target;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public abstract class AbstractEntityTargetFilter {
  public static final EntityTargetMatcher getEntityTargetMatche() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
      return (EntityTargetMatcher) Reflector.getObject(MobEntityFilter.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
          ? (EntityTargetMatcher) Reflector.getObject(PlayerEntityFilter.class)
          : null;
    }
  }
}
