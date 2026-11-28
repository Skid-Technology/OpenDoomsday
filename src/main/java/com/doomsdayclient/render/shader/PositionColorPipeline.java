package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public class PositionColorPipeline {
  private static final PositionColorPipeline POSITION_COLOR_PIPELINE = getPositionColorPipel();

  private static final PositionColorPipeline getPositionColorPipel() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (PositionColorPipeline)
          Reflector.getObject(PositionColorPipelineFormatSupplier1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PositionColorPipeline) Reflector.getObject(PositionColorPipelineFormat1_21_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          ? (PositionColorPipeline) Reflector.getObject(PositionColorPipelineFormat1_21_4.class)
          : new PositionColorPipeline();
    }
  }

  public static Object buildObject() {
    return POSITION_COLOR_PIPELINE.getObject();
  }

  public static Object createObject() {
    return POSITION_COLOR_PIPELINE.readObject();
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }
}
