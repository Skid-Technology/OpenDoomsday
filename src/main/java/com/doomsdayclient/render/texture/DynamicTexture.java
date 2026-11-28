package com.doomsdayclient.render.texture;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;
import java.nio.ByteBuffer;

public abstract class DynamicTexture {
  private static DynamicTexture dynamicTexture;

  public static DynamicTexture getDynamicTexture() {
    if (dynamicTexture == null) {
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        dynamicTexture = (DynamicTexture) Reflector.getObject(GlDynamicTexture1_21.class);
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3)) {
        dynamicTexture = (DynamicTexture) Reflector.getObject(GlDynamicTexture26_1.class);
      }
    }

    return dynamicTexture;
  }

  public abstract int getInt();

  public abstract void setLength(int length);

  public abstract int getLength();

  public abstract void applyInt(int intValue, int intValue2);

  public abstract void updateInt(int intValue, int intValue2);

  public abstract void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, long longValue);

  public abstract void applyInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      long longValue);

  public abstract void setInt(int intValue);

  public abstract int[] getIntArray(int intValue);

  public abstract boolean matchesInt(int intValue, int intValue2, ByteBuffer buffer);

  public abstract int getInt(Object value);

  public abstract int createInt(int intValue, Object value, Object value2);

  public abstract Object getObject(int intValue);

  public abstract Object findObject(int intValue);

  public abstract Object getObject();

  public abstract void execute();

  public abstract boolean matchesObject(
      Object value, int intValue, int intValue2, ByteBuffer buffer);

  public abstract boolean matchesInt(
      int intValue, TextureAllocatorCallback textureAllocatorCallback);

  public abstract boolean matchesInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      TextureUploadCallback textureUploadCallback);

  public abstract void applyInt(int intValue);

  public abstract int getInt(int intValue);

  public abstract void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5);

  public abstract void onInt(int intValue);

  public abstract int[] findIntArray(int intValue);

  public static void writeInt(int intValue) {
    DynamicTexture dynamicTexture2;
    if ((dynamicTexture2 = getDynamicTexture()) != null && intValue > 0) {
      dynamicTexture2.onInt(intValue);
      dynamicTexture2.applyInt(intValue);
    }
  }

  public static void updateInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
    DynamicTexture dynamicTexture2;
    if ((dynamicTexture2 = getDynamicTexture()) != null && intValue > 0) {
      dynamicTexture2.applyInt(intValue, intValue2, intValue3, intValue4, intValue5);
      dynamicTexture2.applyInt(intValue);
    }
  }

  public abstract void update();

  public static void initialize() {
    if (dynamicTexture != null) {
      dynamicTexture.update();
    }
  }
}
