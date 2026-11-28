package com.doomsdayclient.util.collections;

import com.doomsdayclient.MinecraftVersion;

public class CollectionAlgorithms {
  public static CollectionAlgorithms getCollectionAlgorith() {
    return (CollectionAlgorithms)
        (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_0)
            ? new SynchronizedList()
            : new CollectionAlgorithms());
  }

  public void applyObjectArray(Object[] arguments, Object value) {}

  public void applyObjectArray(Object[] arguments, int intValue, int intValue2, Object value) {}
}
