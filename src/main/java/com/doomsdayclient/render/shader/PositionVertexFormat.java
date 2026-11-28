package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public class PositionVertexFormat {
  private static final PositionVertexFormat POSITION_VERTEX_FORMAT = getPositionVertexForm();

  private static final PositionVertexFormat getPositionVertexForm() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (PositionVertexFormat) Reflector.getObject(PositionVertexFormatSupplier1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PositionVertexFormat) Reflector.getObject(PositionVertexFormat1_21_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          ? (PositionVertexFormat) Reflector.getObject(PositionVertexFormat1_21_4.class)
          : new PositionVertexFormat();
    }
  }

  public static Object buildObject() {
    return POSITION_VERTEX_FORMAT.getObject();
  }

  public static Object createObject() {
    return POSITION_VERTEX_FORMAT.readObject();
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }
}
