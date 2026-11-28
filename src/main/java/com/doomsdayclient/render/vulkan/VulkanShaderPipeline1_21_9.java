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
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class VulkanShaderPipeline1_21_9 extends UiItemRenderer1_21_6 {
  private static final int SIZE = 4210752;
  private MC_CLASSsB mcsB;
  private MC_CLASS4A mc4A;
  private int width;
  private MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  private static final MC_CLASStB MCT_B = new MC_CLASStB();
  private static final boolean ENABLED = false;

  public VulkanShaderPipeline1_21_9(Object value) {
    super(value);
  }

  @Override
  public void applyObject(Object itemStack2, Integer intValue, float floatValue) {
    net.minecraft.obf.MC_CLASSUA itemStack = (net.minecraft.obf.MC_CLASSUA) itemStack2;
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
      MC_CLASSuA commandEncoder;
      (commandEncoder = MC_CLASSJA.MC_METHODeA().MC_METHODqA())
          .MC_METHODEB(
              UnsafeMemory.directBufferUtil,
              this.mcsB.MC_METHODCD(),
              OptionalInt.of(4210752),
              this.mcsB.MC_METHODDD(),
              OptionalDouble.of(1.0))
          .MC_METHODSB();
      MC_CLASSJA.MC_FIELDKB = this.mcsB.MC_METHODCD();
      MC_CLASSJA.MC_FIELDLB = this.mcsB.MC_METHODDD();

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
          this.mcMA
              .MC_METHODED()
              .MC_METHODFD(
                  MCT_B,
                  itemStack,
                  MC_CLASSvB.MC_FIELDMB,
                  this.mcMA.MC_FIELDAA,
                  this.mcMA.MC_FIELDoA,
                  0);
          MC_CLASSEA poseStack;
          (poseStack = new MC_CLASSEA())
              .MC_METHODbC(
                  this.mcMA.MC_METHODRA().MC_METHODcC() / 2.0F,
                  this.mcMA.MC_METHODRA().MC_METHODdC() / 2.0F,
                  0.0F);
          float width3 = this.mcMA.MC_METHODRA().MC_METHODcC();
          float height2 = this.mcMA.MC_METHODRA().MC_METHODdC();
          MathHelper.createFloat(MathHelper.computeFloat(width3, height2) - 1.0F, 6.0F);
          poseStack.MC_METHODGD(width3, -height2, width3 / 2.0F);
          if (BlockPosAccess.supportsClientSessionState(null, null, itemStack)) {
            this.mcMA.MC_FIELDDA.MC_METHODHD().MC_METHODID(MC_CLASSyB.MC_FIELDNB);
          } else {
            this.mcMA.MC_FIELDDA.MC_METHODHD().MC_METHODID(MC_CLASSyB.MC_FIELDOB);
          }

          MCT_B.MC_METHODKD(
              poseStack, this.mcMA.MC_FIELDDA.MC_METHODJD(), 15728880, MC_CLASSzB.MC_FIELDPB, 0);
          this.mcMA.MC_FIELDDA.MC_METHODAC().MC_METHODDC();
          this.mcMA.MC_METHODEC().MC_METHODFC().MC_METHODGC();
          width2 = this.mcMA.MC_METHODRA().MC_METHODcC();
          height = this.mcMA.MC_METHODRA().MC_METHODdC();
          float floatValue8 = 11000.0F;
          float floatValue9 = 1000.0F;
          float floatValue10 = 0.0F;
          float floatValue11 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue11, width2, height, floatValue10, floatValue9, floatValue8);
        } else if (intValue != null) {
          this.applyMcuA(commandEncoder, count2, intValue);
          float width4 = this.mcMA.MC_METHODRA().MC_METHODcC();
          float height3 = this.mcMA.MC_METHODRA().MC_METHODdC();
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
        MC_CLASSJA.MC_FIELDKB = null;
        MC_CLASSJA.MC_FIELDLB = null;
      }

      this.applyMcuA(commandEncoder, count2);
    }
  }

  private void applyMcuA(MC_CLASSuA commandEncoder, int intValue, int intValue2) {
    MC_CLASS1B textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASS1B) RegistryAccessor.parseObject(intValue2)) != null) {
      MC_CLASSnA textureView =
          this.mcMA.MC_METHODLD().MC_METHODND(textureAtlasSprite.MC_METHODMD()).MC_METHODOD();
      float floatValue = intValue;
      float floatValue2 = intValue;
      float floatValue3 = 11000.0F;
      float floatValue4 = 1000.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      DrawContextHelper.writeFloat(
          floatValue6, floatValue, floatValue2, floatValue5, floatValue4, floatValue3);
      float height = this.mcMA.MC_METHODRA().MC_METHODdC();
      float width2 = this.mcMA.MC_METHODRA().MC_METHODcC();
      float v0 = textureAtlasSprite.MC_METHODPD();
      float v1 = textureAtlasSprite.MC_METHODQD();
      ByteBuffer buffer;
      ByteBuffer buffer2 = buffer = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
      float u0 = textureAtlasSprite.MC_METHODRD();
      float floatValue7 = 0.0F;
      float floatValue8 = 0.0F;
      applyByteBuffer(buffer2, floatValue8, floatValue7, u0, v0);
      float u02 = textureAtlasSprite.MC_METHODRD();
      float floatValue9 = 0.0F;
      applyByteBuffer(buffer, floatValue9, height, u02, v1);
      float u1 = textureAtlasSprite.MC_METHODSD();
      applyByteBuffer(buffer, width2, height, u1, v1);
      float u12 = textureAtlasSprite.MC_METHODSD();
      float floatValue10 = 0.0F;
      applyByteBuffer(buffer, width2, floatValue10, u12, v0);
      ((Buffer) buffer).flip();
      MC_CLASS4A buffer3 =
          MC_CLASSJA.MC_METHODeA().MC_METHODTD(UnsafeMemory.directBufferUtil, 32, buffer);
      MC_CLASSKA gpuBufferSlice =
          MC_CLASSJA
              .MC_METHODAA()
              .MC_METHODBA(
                  MC_CLASSJA.MC_METHOD2A(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  new Vector3f(),
                  new Matrix4f(),
                  1.0F);

      try {
        {
          MC_CLASS8A renderPass =
              commandEncoder.MC_METHODEB(
                  UnsafeMemory.directBufferUtil,
                  this.mcsB.MC_METHODCD(),
                  OptionalInt.empty(),
                  this.mcsB.MC_METHODDD(),
                  OptionalDouble.empty());

          try {
            renderPass.MC_METHODFB(MC_CLASS3B.MC_FIELDQB);
            MC_CLASSJA.MC_METHODGB(renderPass);
            renderPass.MC_METHODHB("DynamicTransforms", gpuBufferSlice);
            renderPass.MC_METHODIB(0, buffer3);
            renderPass.MC_METHODhB("Sampler0", textureView);
            renderPass.MC_METHODUD(0, 4);
          } finally {
            if (renderPass != null) {
              renderPass.MC_METHODSB();
            }
          }
        }
      } finally {
        buffer3.MC_METHODsC();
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

  private void applyMcuA(MC_CLASSuA commandEncoder, int count2) {
    ShaderUniformBridge shaderUniformBridg = VulkanShaderPipeline.getShaderUniformBridg();
    MC_CLASSjA colorTexture = this.mcsB.MC_METHODVD();
    MC_CLASS4A mc4A2 = this.mc4A;
    if (shaderUniformBridg.matchesObject(colorTexture, mc4A2, count2, count2)) {
      Throwable exception = null;

      {
        MC_CLASSpB mappedView = commandEncoder.MC_METHODzC(this.mc4A, true, false);

        try {
          IntBuffer buffer =
              mappedView.MC_METHOD1C().duplicate().order(ByteOrder.nativeOrder()).asIntBuffer();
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
            mappedView.MC_METHOD4C();
          }
        }
      }
    }
  }

  private void onInt(int width2) {
    if (this.mcsB == null || this.width != width2) {
      if (this.mcsB == null) {
        this.mcsB = new MC_CLASSsB("", width2, width2, true);
      } else {
        this.mcsB.MC_METHODWD(width2, width2);
      }

      if (this.mc4A != null) {
        this.mc4A.MC_METHODsC();
      }

      this.mc4A =
          MC_CLASSJA.MC_METHODeA()
              .MC_METHOD1B(UnsafeMemory.directBufferUtil, 9, width2 * width2 << 2);
      this.width = width2;
    }
  }

  @Override
  public void execute() {
    this.reset4();
    super.execute();
  }

  private void reset4() {
    if (this.mc4A != null) {
      this.mc4A.MC_METHODsC();
      this.mc4A = null;
    }

    if (this.mcsB != null) {
      this.mcsB.MC_METHODXD();
      this.mcsB = null;
    }

    this.width = 0;
  }
}
