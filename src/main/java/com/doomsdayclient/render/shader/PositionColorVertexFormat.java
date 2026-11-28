package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public class PositionColorVertexFormat {
  private static final PositionColorVertexFormat POSITION_COLOR_VERTEX_FORMAT =
      getPositionColorVerte();

  private static final PositionColorVertexFormat getPositionColorVerte() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (PositionColorVertexFormat)
          Reflector.getObject(PositionColorVertexFormatSupplier1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PositionColorVertexFormat) Reflector.getObject(PositionColorVertexFormat1_21_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          ? (PositionColorVertexFormat) Reflector.getObject(PositionColorVertexFormat1_21_4.class)
          : new PositionColorVertexFormat();
    }
  }

  public static Object buildObject() {
    return POSITION_COLOR_VERTEX_FORMAT.getObject();
  }

  public static Object createObject() {
    return POSITION_COLOR_VERTEX_FORMAT.readObject();
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }
}
