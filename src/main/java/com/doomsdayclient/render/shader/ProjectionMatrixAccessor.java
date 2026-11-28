package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public abstract class ProjectionMatrixAccessor {
  private static final ProjectionMatrixAccessor PROJECTION_MATRIX_ACCESSOR =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
          ? (ProjectionMatrixAccessor) Reflector.getObject(ProjectionMatrixSupplier1_17.class)
          : (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_21_2, MinecraftVersion.V26_3)
              ? (ProjectionMatrixAccessor) Reflector.getObject(ProjectionMatrix1_21_2.class)
              : null);

  public static final Object findObject(Object value) {
    return PROJECTION_MATRIX_ACCESSOR.getObject(value);
  }

  public abstract Object getObject(Object value);
}
