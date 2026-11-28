package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.render.UiItemRenderer1_21_6;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class BlockPosAccessAdapter26_1 extends UiItemRenderer1_21_6 {
  private static final int SIZE = 4210752;
  private MC_CLASSxB mcxB;
  private MC_CLASSqA mcqA;
  private int width;
  private MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  private static final MC_CLASSyB MCY_B = new MC_CLASSyB();
  private static final boolean ENABLED = false;

  public BlockPosAccessAdapter26_1(Object value) {
    super(value);
  }

  @Override
  public void applyObject(Object itemStack, Integer intValue, float floatValue) {
    int count2;
    if ((count2 =
            (int)
                MathHelper.getDouble4(
                    ((itemStack == null && intValue != null) ? 18 : 16) * floatValue))
        > 0) {
      if (super.byteBuffer == null || super.byteBuffer.capacity() != count2 * count2 << 2) {
        super.byteBuffer = NativeByteBufferHelper.getByteBuffer(count2 * count2 << 2);
        super.count = count2;
        super.size = count2;
        super.intBuffer = super.byteBuffer.asIntBuffer();
      }

      this.onInt(count2);
      MC_CLASSpA commandEncoder;
      (commandEncoder = MC_CLASSoA.MC_METHODWA().MC_METHODXA())
          .MC_METHODhA(
                  UnsafeMemory.directBufferUtil,
                  this.mcxB.MC_METHODuC(),
                  OptionalInt.of(4210752),
                  this.mcxB.MC_METHODvC(),
                  OptionalDouble.of(1.0))
              .MC_METHODpA();
      MC_CLASSoA.MC_FIELDbA = this.mcxB.MC_METHODuC();
      MC_CLASSoA.MC_FIELDcA = this.mcxB.MC_METHODvC();

      try {
        if (itemStack != null) {
          DrawContextHelper.writeFloat(0.0F, count2, count2, 0.0F, 1000.0F, 11000.0F);
          this.mcMA
              .MC_METHODwC()
              .MC_METHODxC(
                  MCY_B,
                  (MC_CLASSdA) itemStack,
                  MC_CLASS1B.MC_FIELD0A,
                  this.mcMA.MC_FIELDDA,
                  this.mcMA.MC_FIELDCA,
                  0);
          MC_CLASSEA poseStack;
          (poseStack = new MC_CLASSEA())
              .MC_METHODyC(
                  this.mcMA.MC_METHODKA().MC_METHODLA() / 2.0F,
                  this.mcMA.MC_METHODKA().MC_METHODMA() / 2.0F,
                  0.0F);
          float width2 = this.mcMA.MC_METHODKA().MC_METHODLA();
          float height = this.mcMA.MC_METHODKA().MC_METHODMA();
          MathHelper.createFloat(MathHelper.computeFloat(width2, height) - 1.0F, 6.0F);
          poseStack.MC_METHODzC(width2, -height, width2 / 2.0F);
          if (BlockPosAccess.supportsClientSessionState(null, null, itemStack)) {
            this.mcMA.MC_FIELDaA.MC_METHODaC().MC_METHODbC(MC_CLASSmB.MC_FIELD$A);
          } else {
            this.mcMA.MC_FIELDaA.MC_METHODaC().MC_METHODbC(MC_CLASSmB.MC_FIELD6A);
          }

          MCY_B.MC_METHOD2C(
              poseStack, this.mcMA.MC_FIELDaA.MC_METHOD1C(), 15728880, MC_CLASS3B.MC_FIELD_A, 0);
          this.mcMA.MC_FIELDaA.MC_METHODxA().MC_METHOD1A();
          this.mcMA.MC_METHODPA().MC_METHODQA().MC_METHODUA();
          DrawContextHelper.writeFloat(
              0.0F,
              this.mcMA.MC_METHODKA().MC_METHODLA(),
              this.mcMA.MC_METHODKA().MC_METHODMA(),
              0.0F,
              1000.0F,
              11000.0F);
        } else if (intValue != null) {
          this.applyMcpA(commandEncoder, count2, intValue);
          float width3 = this.mcMA.MC_METHODKA().MC_METHODLA();
          float height2 = this.mcMA.MC_METHODKA().MC_METHODMA();
          float floatValue2 = 11000.0F;
          float floatValue3 = 1000.0F;
          float floatValue4 = 0.0F;
          float floatValue5 = height2;
          float floatValue6 = width3;
          float floatValue7 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue7, floatValue6, floatValue5, floatValue4, floatValue3, floatValue2);
        }
      } catch (Throwable exception) {
        super.delay++;
        if (super.delay < 16) {
          ClientLog.applyThrowable(exception);
        }
      } finally {
        MC_CLASSoA.MC_FIELDbA = null;
        MC_CLASSoA.MC_FIELDcA = null;
      }

      this.applyMcpA(commandEncoder, count2);
    }
  }

  private void applyMcpA(MC_CLASSpA commandEncoder, int intValue, int intValue2) {
    MC_CLASSXA textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASSXA) RegistryAccessor.parseObject(intValue2)) != null) {
      MC_CLASSbA textureView =
          this.mcMA.MC_METHOD3C().MC_METHOD5C(textureAtlasSprite.MC_METHOD4C()).MC_METHOD6C();
      DrawContextHelper.writeFloat(0.0F, intValue, intValue, 0.0F, 1000.0F, 11000.0F);
      float height = this.mcMA.MC_METHODKA().MC_METHODMA();
      float width2 = this.mcMA.MC_METHODKA().MC_METHODLA();
      float v0 = textureAtlasSprite.MC_METHOD7C();
      float v1 = textureAtlasSprite.MC_METHOD8C();
      ByteBuffer buffer = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
      float u0 = textureAtlasSprite.MC_METHOD9C();
      float floatValue = 0.0F;
      float floatValue2 = 0.0F;
      applyByteBuffer(buffer, floatValue2, floatValue, u0, v0);
      float u02 = textureAtlasSprite.MC_METHOD9C();
      float floatValue3 = 0.0F;
      applyByteBuffer(buffer, floatValue3, height, u02, v1);
      float u1 = textureAtlasSprite.MC_METHOD0C();
      applyByteBuffer(buffer, width2, height, u1, v1);
      float u12 = textureAtlasSprite.MC_METHOD0C();
      float floatValue4 = 0.0F;
      applyByteBuffer(buffer, width2, floatValue4, u12, v0);
      ((Buffer) buffer).flip();
      MC_CLASSqA buffer2 =
          MC_CLASSoA.MC_METHODWA().MC_METHOD$C(UnsafeMemory.directBufferUtil, 32, buffer);
      MC_CLASSJB gpuBufferSlice =
          MC_CLASSoA.MC_METHODLB()
              .MC_METHODMB(
                  MC_CLASSoA.MC_METHODdA(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  new Vector3f(),
                  new Matrix4f());

      try {
        {
          MC_CLASSvA renderPass =
              commandEncoder.MC_METHODhA(
                  UnsafeMemory.directBufferUtil,
                  this.mcxB.MC_METHODuC(),
                  OptionalInt.empty(),
                  this.mcxB.MC_METHODvC(),
                  OptionalDouble.empty());

          try {
            renderPass.MC_METHODiA(MC_CLASSAB.MC_FIELDfA);
            MC_CLASSoA.MC_METHODjA(renderPass);
            renderPass.MC_METHODOB("DynamicTransforms", gpuBufferSlice);
            renderPass.MC_METHODlA(0, buffer2);
            renderPass.MC_METHOD$A(
                "Sampler0", textureView, MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDdA));
            renderPass.MC_METHOD_A(0, 4);
          } finally {
            if (renderPass != null) {
              renderPass.MC_METHODpA();
            }
          }
        }
      } finally {
        buffer2.MC_METHOD_C();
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

  private void applyMcpA(MC_CLASSpA commandEncoder, int count2) {
    if (VulkanShaderPipeline.getShaderUniformBridg()
        .matchesObject(this.mcxB.MC_METHODAD(), this.mcqA, count2, count2)) {
      Throwable exception = null;

      {
        MC_CLASSrA mappedView = commandEncoder.MC_METHODYA(this.mcqA, true, false);

        try {
          IntBuffer buffer =
              mappedView.MC_METHODZA().duplicate().order(ByteOrder.nativeOrder()).asIntBuffer();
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
            mappedView.MC_METHODcA();
          }
        }
      }
    }
  }

  private void onInt(int width2) {
    if (this.mcxB == null || this.width != width2) {
      if (this.mcxB == null) {
        this.mcxB = new MC_CLASSxB("", width2, width2, true);
      } else {
        this.mcxB.MC_METHODBD(width2, width2);
      }

      if (this.mcqA != null) {
        this.mcqA.MC_METHOD_C();
      }

      this.mcqA =
          MC_CLASSoA.MC_METHODWA()
              .MC_METHODCD(UnsafeMemory.directBufferUtil, 9, (long) width2 * width2 << 2);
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
    if (this.mcqA != null) {
      this.mcqA.MC_METHOD_C();
      this.mcqA = null;
    }

    if (this.mcxB != null) {
      this.mcxB.MC_METHODDD();
      this.mcxB = null;
    }

    this.width = 0;
  }
}
