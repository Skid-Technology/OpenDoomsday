package com.doomsdayclient.render;

import com.doomsdayclient.render.texture.DynamicTexture;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.system.MemoryUtil;

public class ImmediateDrawer26_3 extends ImmediateDrawer {
  private final DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();

  @Override
  public void render(int intValue, int intValue2) {
    this.dynamicTexture.applyInt(intValue, intValue2);
  }

  @Override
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
    if (intValue2 == 0) {
      this.dynamicTexture.applyInt(
          intValue4,
          intValue5,
          intValue7,
          intValue8,
          buffer == null ? 0L : MemoryUtil.memAddress(buffer));
    }
  }

  @Override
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
    if (intValue2 == 0) {
      this.dynamicTexture.applyInt(
          intValue3,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          buffer == null ? 0L : MemoryUtil.memAddress(buffer));
    }
  }

  @Override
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
    if (intValue2 == 0) {
      this.dynamicTexture.applyInt(
          intValue3,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          buffer == null ? 0L : MemoryUtil.memAddress(buffer));
    }
  }

  @Override
  public int createInt() {
    super.index = this.dynamicTexture.getInt();
    return super.index;
  }

  @Override
  public void render(int index2) {
    super.index = index2;
    this.dynamicTexture.setLength(index2);
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3) {
    this.dynamicTexture.updateInt(intValue2, intValue3);
  }

  @Override
  public void draw(int intValue) {
    this.dynamicTexture.setInt(intValue);
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3, int intValue4, ByteBuffer buffer) {
    this.dynamicTexture.matchesInt(intValue3, intValue4, buffer);
  }

  @Override
  public int[] getIntArray(int intValue) {
    return this.dynamicTexture.getIntArray(intValue);
  }
}
