package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.VarIntCodec;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSIB;
import org.lwjgl.system.MemoryUtil;

public class ImmediateDrawer1_21_2 extends ImmediateDrawer {
  @Override
  public void render(int intValue, int intValue2) {
    MC_CLASSAB.MC_METHODkE(intValue, intValue2);
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3, int intValue4, ByteBuffer buffer) {
    MC_CLASS9A.MC_METHODTF(
        intValue, intValue2, intValue3, intValue4, MemoryUtil.memAddress(buffer));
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
    try {
      if (buffer == null) {
        MC_CLASS9A.MC_METHODUF(
            intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
            0L);
      } else {
        MC_CLASS9A.MC_METHODUF(
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            intValue6,
            intValue7,
            intValue8,
            MemoryUtil.memAddress(buffer));
      }
    } catch (Exception exception) {
      if (ClientState.dirty) {
        ShaderUniformBridge.getShaderUniformBridg().applyInt(super.index, intValue5, intValue6);
        if (buffer == null) {
          MC_CLASS9A.MC_METHODUF(
              intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
              0L);
          return;
        }

        MC_CLASS9A.MC_METHODUF(
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            intValue6,
            intValue7,
            intValue8,
            MemoryUtil.memAddress(buffer));
      }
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
    try {
      if (buffer == null) {
        MC_CLASS9A.MC_METHODUF(
            intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
            0L);
      } else {
        MC_CLASS9A.MC_METHODUF(
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            intValue6,
            intValue7,
            intValue8,
            MemoryUtil.memAddress(buffer));
      }
    } catch (Exception exception) {
      if (ClientState.dirty) {
        ShaderUniformBridge.getShaderUniformBridg().applyInt(super.index, intValue5, intValue6);
        if (buffer == null) {
          MC_CLASS9A.MC_METHODUF(
              intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
              0L);
          return;
        }

        MC_CLASS9A.MC_METHODUF(
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            intValue6,
            intValue7,
            intValue8,
            MemoryUtil.memAddress(buffer));
      }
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
      ByteBuffer buffer) {
    FAST_HASH_MAP.createObject(new VarIntCodec(super.index), new int[] {intValue4, intValue5});

    try {
      if (buffer == null) {
        MC_CLASS9A.MC_METHODlE(
            intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
            null);
      } else {
        MC_CLASS9A.MC_METHODlE(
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
    } catch (Exception exception) {
      if (ClientState.dirty) {
        ShaderUniformBridge.getShaderUniformBridg().applyInt(super.index, intValue4, intValue5);
        if (buffer == null) {
          MC_CLASS9A.MC_METHODlE(
              intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
              null);
          return;
        }

        MC_CLASS9A.MC_METHODlE(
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
  }

  @Override
  public void draw(int index2) {
    FastHashMap fastHashMap = FAST_HASH_MAP;
    VarIntCodec varIntCodec = VAR_INT_CODEC;
    VAR_INT_CODEC.index = index2;
    fastHashMap.findObject(varIntCodec);
    if (!TesselatorHelper.enabled && MC_CLASSAB.MC_METHODmE()) {
      MC_CLASSAB.MC_METHODnE(index2);
    } else {
      super.draw(index2);
    }
  }

  @Override
  public void render(int intValue, int intValue2, int intValue3) {
    if (!TesselatorHelper.enabled && MC_CLASSAB.MC_METHODmE()) {
      MC_CLASSAB.MC_METHODoE(intValue, intValue2, intValue3);
    } else {
      super.render(intValue, intValue2, intValue3);
    }
  }

  @Override
  public int createInt() {
    if (!TesselatorHelper.enabled && MC_CLASSAB.MC_METHODmE()) {
      super.index = MC_CLASSIB.MC_METHODBC();
    } else {
      super.index = super.createInt();
    }

    return super.index;
  }

  @Override
  public void render(int index2) {
    super.index = index2;
    if (!TesselatorHelper.enabled && MC_CLASSAB.MC_METHODmE()) {
      MC_CLASSAB.MC_METHODWC(index2);
    } else {
      super.render(index2);
    }
  }
}
