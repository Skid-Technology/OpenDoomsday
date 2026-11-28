package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public class PositionColorQuadFormat {
  private static final PositionColorQuadFormat POSITION_COLOR_QUAD_FORMAT = getPositionColorQuadF();

  private static final PositionColorQuadFormat getPositionColorQuadF() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (PositionColorQuadFormat)
          Reflector.getObject(PositionColorQuadFormatSupplier1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PositionColorQuadFormat) Reflector.getObject(PositionColorQuadFormat1_21_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          ? (PositionColorQuadFormat) Reflector.getObject(PositionColorQuadFormat1_21_4.class)
          : new PositionColorQuadFormat();
    }
  }

  public static Object buildObject() {
    return POSITION_COLOR_QUAD_FORMAT.getObject();
  }

  public static Object createObject() {
    return POSITION_COLOR_QUAD_FORMAT.readObject();
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }
}
