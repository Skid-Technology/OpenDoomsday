package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.gui.render.UiItemRenderer1_21_6;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class VulkanShaderPipeline1_21_11 extends UiItemRenderer1_21_6 {
  private static final int SIZE = 4210752;
  private MC_CLASSyB mcyB;
  private MC_CLASSeA mceA;
  private int width;
  private MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  private static final MC_CLASSwB MCW_B = new MC_CLASSwB();
  private static final boolean ENABLED = false;

  public VulkanShaderPipeline1_21_11(Object value) {
    super(value);
  }

  @Override
  public void applyObject(Object itemStack2, Integer intValue, float floatValue) {
    net.minecraft.obf.MC_CLASSCB itemStack = (net.minecraft.obf.MC_CLASSCB) itemStack2;
    int count2;
    if ((count2 =
            (int)
                MathHelper.getDouble4(
                    ((itemStack == null && intValue != null ? 1 : 0) != 0 ? 18 : 16) * floatValue))
        > 0) {
      if (super.byteBuffer == null || super.byteBuffer.capacity() != count2 * count2 << 2) {
        super.byteBuffer = NativeByteBufferHelper.getByteBuffer(count2 * count2 << 2);
        super.count = count2;
        super.size = count2;
        super.intBuffer = super.byteBuffer.asIntBuffer();
      }

      this.onInt(count2);
      MC_CLASSjA commandEncoder;
      (commandEncoder = MC_CLASScA.MC_METHODiA().MC_METHODjA())
          .MC_METHODmA(
                  UnsafeMemory.directBufferUtil,
                  this.mcyB.MC_METHODBD(),
                  OptionalInt.of(4210752),
                  this.mcyB.MC_METHODCD(),
                  OptionalDouble.of(1.0))
              .MC_METHOD1A();
      MC_CLASScA.MC_FIELDNB = this.mcyB.MC_METHODBD();
      MC_CLASScA.MC_FIELDOB = this.mcyB.MC_METHODCD();

      try {
        if (itemStack != null) {
          float width2 = count2;
          float height = count2;
          float floatValue2 = 11000.0F;
          float floatValue3 = 1000.0F;
          float floatValue4 = 0.0F;
          float floatValue5 = height;
          float floatValue6 = width2;
          float floatValue7 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue7, floatValue6, floatValue5, floatValue4, floatValue3, floatValue2);
          this.mcNA
              .MC_METHOD3C()
              .MC_METHOD4C(
                  MCW_B,
                  itemStack,
                  MC_CLASS1B.MC_FIELDMB,
                  this.mcNA.MC_FIELDPA,
                  this.mcNA.MC_FIELDSA,
                  0);
          MC_CLASSEA poseStack;
          (poseStack = new MC_CLASSEA())
              .MC_METHODzB(
                  this.mcNA.MC_METHODiC().MC_METHODjC() / 2.0F,
                  this.mcNA.MC_METHODiC().MC_METHODkC() / 2.0F,
                  0.0F);
          float width3 = this.mcNA.MC_METHODiC().MC_METHODjC();
          float height2 = this.mcNA.MC_METHODiC().MC_METHODkC();
          MathHelper.createFloat(MathHelper.computeFloat(width3, height2) - 1.0F, 6.0F);
          poseStack.MC_METHOD8C(width3, -height2, width3 / 2.0F);
          if (BlockPosAccess.supportsClientSessionState(null, null, itemStack)) {
            this.mcNA.MC_FIELDRA.MC_METHODGD().MC_METHODHD(MC_CLASS9B.MC_FIELDRB);
          } else {
            this.mcNA.MC_FIELDRA.MC_METHODGD().MC_METHODHD(MC_CLASS9B.MC_FIELDSB);
          }

          MCW_B.MC_METHOD0C(
              poseStack, this.mcNA.MC_FIELDRA.MC_METHOD9C(), 15728880, MC_CLASS3B.MC_FIELDPB, 0);
          this.mcNA.MC_FIELDRA.MC_METHODLB().MC_METHODOB();
          this.mcNA.MC_METHODPB().MC_METHODQB().MC_METHODRB();
          width2 = this.mcNA.MC_METHODiC().MC_METHODjC();
          height = this.mcNA.MC_METHODiC().MC_METHODkC();
          float floatValue8 = 11000.0F;
          float floatValue9 = 1000.0F;
          float floatValue10 = 0.0F;
          float floatValue11 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue11, width2, height, floatValue10, floatValue9, floatValue8);
        } else if (intValue != null) {
          this.applyMcjA(commandEncoder, count2, intValue);
          float width4 = this.mcNA.MC_METHODiC().MC_METHODjC();
          float height3 = this.mcNA.MC_METHODiC().MC_METHODkC();
          float floatValue12 = 11000.0F;
          float floatValue13 = 1000.0F;
          float floatValue14 = 0.0F;
          float floatValue15 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue15, width4, height3, floatValue14, floatValue13, floatValue12);
        }
      } catch (Throwable exception) {
        super.delay++;
        if (super.delay < 16) {
          ClientLog.applyThrowable(exception);
        }
      } finally {
        MC_CLASScA.MC_FIELDNB = null;
        MC_CLASScA.MC_FIELDOB = null;
      }

      this.applyMcjA(commandEncoder, count2);
    }
  }

  private void applyMcjA(MC_CLASSjA commandEncoder, int intValue, int intValue2) {
    MC_CLASS0B textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASS0B) RegistryAccessor.parseObject(intValue2)) != null) {
      MC_CLASSkA textureView =
          this.mcNA.MC_METHODID().MC_METHODKD(textureAtlasSprite.MC_METHODJD()).MC_METHODLD();
      float floatValue = intValue;
      float floatValue2 = intValue;
      float floatValue3 = 11000.0F;
      float floatValue4 = 1000.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      DrawContextHelper.writeFloat(
          floatValue6, floatValue, floatValue2, floatValue5, floatValue4, floatValue3);
      float height = this.mcNA.MC_METHODiC().MC_METHODkC();
      float width2 = this.mcNA.MC_METHODiC().MC_METHODjC();
      float v0 = textureAtlasSprite.MC_METHODMD();
      float v1 = textureAtlasSprite.MC_METHODND();
      ByteBuffer buffer;
      ByteBuffer buffer2 = buffer = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
      float u0 = textureAtlasSprite.MC_METHODOD();
      float floatValue7 = 0.0F;
      float floatValue8 = 0.0F;
      applyByteBuffer(buffer2, floatValue8, floatValue7, u0, v0);
      float u02 = textureAtlasSprite.MC_METHODOD();
      float floatValue9 = 0.0F;
      applyByteBuffer(buffer, floatValue9, height, u02, v1);
      float u1 = textureAtlasSprite.MC_METHODPD();
      applyByteBuffer(buffer, width2, height, u1, v1);
      float u12 = textureAtlasSprite.MC_METHODPD();
      float floatValue10 = 0.0F;
      applyByteBuffer(buffer, width2, floatValue10, u12, v0);
      ((Buffer) buffer).flip();
      MC_CLASSeA buffer3 =
          MC_CLASScA.MC_METHODiA().MC_METHODQD(UnsafeMemory.directBufferUtil, 32, buffer);
      MC_CLASSdA gpuBufferSlice =
          MC_CLASScA.MC_METHODdB()
              .MC_METHODeB(
                  MC_CLASScA.MC_METHODVA(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  new Vector3f(),
                  new Matrix4f());

      try {
        {
          MC_CLASSlA renderPass =
              commandEncoder.MC_METHODmA(
                  UnsafeMemory.directBufferUtil,
                  this.mcyB.MC_METHODBD(),
                  OptionalInt.empty(),
                  this.mcyB.MC_METHODCD(),
                  OptionalDouble.empty());

          try {
            renderPass.MC_METHODnA(MC_CLASS5B.MC_FIELDTB);
            MC_CLASScA.MC_METHODvA(renderPass);
            renderPass.MC_METHODwA("DynamicTransforms", gpuBufferSlice);
            renderPass.MC_METHODxA(0, buffer3);
            renderPass.MC_METHODhB(
                "Sampler0",
                textureView,
                MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA));
            renderPass.MC_METHODRD(0, 4);
          } finally {
            if (renderPass != null) {
              renderPass.MC_METHOD1A();
            }
          }
        }
      } finally {
        buffer3.MC_METHODcC();
      }
    }
  }

  private static void applyByteBuffer(
      ByteBuffer buffer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    buffer
        .putFloat(floatValue)
        .putFloat(floatValue2)
        .putFloat(0.0F)
        .putFloat(floatValue3)
        .putFloat(floatValue4)
        .putInt(-1);
  }

  private void applyMcjA(MC_CLASSjA commandEncoder, int count2) {
    ShaderUniformBridge shaderUniformBridg = VulkanShaderPipeline.getShaderUniformBridg();
    MC_CLASSkB colorTexture = this.mcyB.MC_METHODFD();
    MC_CLASSeA mceA2 = this.mceA;
    if (shaderUniformBridg.matchesObject(colorTexture, mceA2, count2, count2)) {
      Throwable exception = null;

      {
        MC_CLASStB mappedView = commandEncoder.MC_METHODlC(this.mceA, true, false);

        try {
          IntBuffer buffer =
              mappedView.MC_METHODmC().duplicate().order(ByteOrder.nativeOrder()).asIntBuffer();
          int count3 = 0;

          for (int index2 = count2 - 1; index2 >= 0; index2 += -1) {
            for (int index3 = 0; index3 < count2; index3++) {
              int sum = index2 * count2 + index3;
              super.intBuffer.put(sum, buffer.get(count3));
              count3++;
            }
          }
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODpC();
          }
        }
      }
    }
  }

  private void onInt(int width2) {
    if (this.mcyB == null || this.width != width2) {
      if (this.mcyB == null) {
        this.mcyB = new MC_CLASSyB("", width2, width2, true);
      } else {
        this.mcyB.MC_METHODDD(width2, width2);
      }

      if (this.mceA != null) {
        this.mceA.MC_METHODcC();
      }

      this.mceA =
          MC_CLASScA.MC_METHODiA()
              .MC_METHOD5A(UnsafeMemory.directBufferUtil, 9, (long) width2 * width2 << 2);
      this.width = width2;
    }
  }

  @Override
  public void execute() {
    this.reset4();
    super.execute();
  }

  @Override
  public void dispatch() {
    this.reset4();
  }

  private void reset4() {
    if (this.mceA != null) {
      this.mceA.MC_METHODcC();
      this.mceA = null;
    }

    if (this.mcyB != null) {
      this.mcyB.MC_METHODED();
      this.mcyB = null;
    }

    this.width = 0;
  }
}
