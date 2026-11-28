package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public class PositionTexColorVertexFormat {
  private static final PositionTexColorVertexFormat POSITION_TEX_COLOR_VERTEX_FORM =
      getPositionTexColorVe();

  private static final PositionTexColorVertexFormat getPositionTexColorVe() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (PositionTexColorVertexFormat)
          Reflector.getObject(PositionTexColorVertexFormatSupplier1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PositionTexColorVertexFormat)
          Reflector.getObject(PositionTexColorVertexFormat1_21_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          ? (PositionTexColorVertexFormat)
              Reflector.getObject(PositionTexColorVertexFormat1_21_4.class)
          : new PositionTexColorVertexFormat();
    }
  }

  public static Object buildObject() {
    return POSITION_TEX_COLOR_VERTEX_FORM.getObject();
  }

  public static Object createObject() {
    return POSITION_TEX_COLOR_VERTEX_FORM.readObject();
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }
}
