package com.doomsdayclient.render;

import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.VarIntCodec;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaA;
import org.lwjgl.system.MemoryUtil;

public class ImmediateDrawer1_15 extends ImmediateDrawer {
  @Override
  public void render(int intValue, int intValue2) {
    MC_CLASSaA.MC_METHOD7O(intValue, intValue2);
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
    FAST_HASH_MAP.createObject(new VarIntCodec(super.index), new int[] {intValue4, intValue5});
    if (buffer == null) {
      MC_CLASSZC.MC_METHODPG(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          null);
    } else {
      MC_CLASSZC.MC_METHODPG(
          intValue,
          intValue2,
          intValue3,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          buffer.asIntBuffer());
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
    if (buffer == null) {
      MC_CLASSZC.MC_METHODES(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          0L);
    } else {
      MC_CLASSZC.MC_METHODES(
          intValue,
          intValue2,
          intValue3,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          MemoryUtil.memAddress0(buffer));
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
    if (buffer == null) {
      MC_CLASSZC.MC_METHODES(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          0L);
    } else {
      MC_CLASSZC.MC_METHODES(
          intValue,
          intValue2,
          intValue3,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          MemoryUtil.memAddress0(buffer));
    }
  }

  @Override
  public int createInt() {
    int index2 = MC_CLASSZC.MC_METHOD8O();
    super.index = index2;
    return index2;
  }

  @Override
  public void draw(int index2) {
    FastHashMap fastHashMap = FAST_HASH_MAP;
    VarIntCodec varIntCodec = VAR_INT_CODEC;
    VAR_INT_CODEC.index = index2;
    fastHashMap.findObject(varIntCodec);
    if (!TesselatorHelper.enabled && MC_CLASSaA.MC_METHOD9N()) {
      MC_CLASSaA.MC_METHOD9O(index2);
    } else {
      super.draw(index2);
    }
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3) {
    if (!TesselatorHelper.enabled && MC_CLASSaA.MC_METHOD9N()) {
      MC_CLASSaA.MC_METHOD0O(intValue, intValue2, intValue3);
    } else {
      super.render(intValue, intValue2, intValue3);
    }
  }

  @Override
  public void render(int index2) {
    super.index = index2;
    if (!TesselatorHelper.enabled && MC_CLASSaA.MC_METHOD9N()) {
      MC_CLASSZC.MC_METHOD0D(index2);
    } else {
      super.render(index2);
    }
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3, int intValue4, ByteBuffer buffer) {
    MC_CLASSZC.MC_METHODFS(
        intValue, intValue2, intValue3, intValue4, MemoryUtil.memAddress0(buffer));
  }
}
