package com.doomsdayclient.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.VarIntCodec;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;

public class ImmediateDrawer {
  public int index;
  public static final VarIntCodec VAR_INT_CODEC = new VarIntCodec();
  public static final FastHashMap FAST_HASH_MAP = new FastHashMap();

  public static ImmediateDrawer getImmediateDrawer() {
    MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_15.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_17.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_21_2.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_21_4.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_21_5.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_21_6.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V26_2, MinecraftVersion.V26_2)
        && RenderBackend.isActive()) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer26_2.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V26_3, MinecraftVersion.V26_3)
        && RenderBackend.isActive()) {
      return (ImmediateDrawer) Reflector.getObject(ImmediateDrawer26_3.class);
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_9, MinecraftVersion.V26_3)
          ? (ImmediateDrawer) Reflector.getObject(ImmediateDrawer1_21_9.class)
          : new ImmediateDrawer();
    }
  }

  public void render(int intValue, int intValue2) {
    GL11.glPixelStorei(intValue, intValue2);
  }

  public void render(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      ByteBuffer buffer) {
    FAST_HASH_MAP.createObject(new VarIntCodec(this.index), new int[] {intValue4, intValue5});
    GL11.glTexImage2D(
        intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
        buffer);
  }

  public void draw(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      ByteBuffer buffer) {
    GL11.glTexSubImage2D(
        intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
        buffer);
  }

  public void render(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      IntBuffer buffer) {
    GL11.glTexSubImage2D(
        intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
        buffer);
  }

  public int createInt() {
    int index2 = GL11.glGenTextures();
    this.index = index2;
    return index2;
  }

  public void render(int index2) {
    this.index = index2;
    GL11.glBindTexture(3553, index2);
  }

  public void render(int intValue, int intValue2, int intValue3) {
    GL11.glTexParameteri(intValue, intValue2, intValue3);
  }

  public void draw(int intValue) {
    GL11.glDeleteTextures(intValue);
  }

  public void render(int intValue, int intValue2, int intValue3, int intValue4, ByteBuffer buffer) {
    GL11.glGetTexImage(intValue, intValue2, intValue3, intValue4, buffer);
  }

  public int[] getIntArray(int index2) {
    FastHashMap fastHashMap = FAST_HASH_MAP;
    VarIntCodec varIntCodec = VAR_INT_CODEC;
    VAR_INT_CODEC.index = index2;
    return (int[]) fastHashMap.getObject(varIntCodec);
  }
}
