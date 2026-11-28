package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.render.UiItemRenderer1_21_6;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.registry.Registry1_21_6;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.render.texture.TextureAllocator26_2;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGE;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSJD;
import net.minecraft.obf.MC_CLASSKE;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSkB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class BlockPosAccessAdapter26_2 extends UiItemRenderer1_21_6 {
  private static final int SIZE = 4210752;
  private MC_CLASSGE mcGE;
  private int width;
  private MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODuA();
  private static final MC_CLASSMC MC_MC = new MC_CLASSMC();
  private Registry1_21_6 registry1_21_6;
  private static final boolean ENABLED = false;
  private static final boolean ACTIVE = false;
  private ByteBuffer byteBuffer2;

  public BlockPosAccessAdapter26_2(Object value) {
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
      MC_CLASS3C commandEncoder;
      (commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB())
          .MC_METHODuB(
                  UnsafeMemory.directBufferUtil,
                  this.mcGE.MC_METHODrE(),
                  GlFramebufferPool1_21_5.getOptional(4210752),
                  this.mcGE.MC_METHODsE(),
                  OptionalDouble.of(0.0))
              .MC_METHOD4B();
      MC_CLASS2C.MC_FIELDqB = this.mcGE.MC_METHODrE();
      MC_CLASS2C.MC_FIELDrB = this.mcGE.MC_METHODsE();

      try {
        if (itemStack != null) {
          DrawContextHelper.writeFloat(
              0.0F,
              this.mcAA2.MC_METHODgB().MC_METHODhB(),
              this.mcAA2.MC_METHODgB().MC_METHODiB(),
              0.0F,
              1000.0F,
              11000.0F);
          this.mcAA2
              .MC_METHODtE()
              .MC_METHODuE(
                  MC_MC,
                  (MC_CLASS_A) itemStack,
                  MC_CLASSIE.MC_FIELDgC,
                  this.mcAA2.MC_FIELDpB,
                  this.mcAA2.MC_FIELDWA,
                  0);
          MC_CLASSGA poseStack;
          (poseStack = new MC_CLASSGA())
              .MC_METHODvE(
                  this.mcAA2.MC_METHODgB().MC_METHODhB() / 2.0F,
                  this.mcAA2.MC_METHODgB().MC_METHODiB() / 2.0F,
                  0.0F);
          float width2 = this.mcAA2.MC_METHODgB().MC_METHODhB();
          float height = this.mcAA2.MC_METHODgB().MC_METHODiB();
          MathHelper.createFloat(MathHelper.computeFloat(width2, height) - 1.0F, 6.0F);
          poseStack.MC_METHODwE(width2, -height, width2 / 2.0F);
          if (BlockPosAccess.supportsClientSessionState(null, null, itemStack)) {
            this.mcAA2.MC_FIELDZC.MC_METHODiE().MC_METHODjE(MC_CLASSEE.MC_FIELDhC);
          } else {
            this.mcAA2.MC_FIELDZC.MC_METHODiE().MC_METHODjE(MC_CLASSEE.MC_FIELDeC);
          }

          MC_MC.MC_METHODxE(
              poseStack,
              (MC_CLASSeC) Vec3dAccess.getObject19(),
              15728880,
              MC_CLASSKE.MC_FIELDiC,
              0);
          Vec3dAccess.initialize7();
          Vec3dAccess.initialize();
          DrawContextHelper.writeFloat(
              0.0F,
              this.mcAA2.MC_METHODgB().MC_METHODhB(),
              this.mcAA2.MC_METHODgB().MC_METHODiB(),
              0.0F,
              1000.0F,
              11000.0F);
        } else if (intValue != null) {
          this.applyMc3C(commandEncoder, count2, intValue);
          float width3 = this.mcAA2.MC_METHODgB().MC_METHODhB();
          float height2 = this.mcAA2.MC_METHODgB().MC_METHODiB();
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
        MC_CLASS2C.MC_FIELDqB = null;
        MC_CLASS2C.MC_FIELDrB = null;
      }

      if (this.registry1_21_6 != null) {
        this.applyInt(count2, this.registry1_21_6);
      } else {
        this.applyMc3C(commandEncoder, count2);
      }
    }
  }

  @Override
  public boolean matchesObject(Object value, Integer intValue, Registry1_21_6 registry1_21_62) {
    if (!RenderBackend.isActive()) {
      return false;
    } else {
      int intValue2 = (int) MathHelper.getDouble5(this.getX());
      this.registry1_21_6 = registry1_21_62;

      try {
        float floatValue = intValue2;
        this.applyObject(value, intValue, floatValue);
      } finally {
        this.registry1_21_6 = null;
      }

      return true;
    }
  }

  private void applyInt(int intValue, Registry1_21_6 registry1_21_62) {
    int intValue2;
    DynamicTexture dynamicTexture;
    if ((intValue2 =
            (dynamicTexture = DynamicTexture.getDynamicTexture()).getInt(this.mcGE.MC_METHODyE()))
        > 0) {
      BlockPosAccessHandler26_2 blockPosAccessHandler26_2;
      (blockPosAccessHandler26_2 = new BlockPosAccessHandler26_2(null)).registry1_21_6 =
          registry1_21_62;
      dynamicTexture.matchesInt(intValue2, new TextureAllocator26_2(blockPosAccessHandler26_2));
    }
  }

  private void applyMc3C(MC_CLASS3C commandEncoder, int intValue, int intValue2) {
    MC_CLASSkB textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASSkB) RegistryAccessor.parseObject(intValue2)) != null) {
      MC_CLASSZC textureView =
          this.mcAA2.MC_METHODzE().MC_METHOD2E(textureAtlasSprite.MC_METHOD1E()).MC_METHOD3E();
      DrawContextHelper.writeFloat(
          0.0F,
          this.mcAA2.MC_METHODgB().MC_METHODhB(),
          this.mcAA2.MC_METHODgB().MC_METHODiB(),
          0.0F,
          1000.0F,
          11000.0F);
      float height = this.mcAA2.MC_METHODgB().MC_METHODiB();
      float width2 = this.mcAA2.MC_METHODgB().MC_METHODhB();
      float v0 = textureAtlasSprite.MC_METHOD4E();
      float v1 = textureAtlasSprite.MC_METHOD5E();
      ByteBuffer buffer = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
      float u0 = textureAtlasSprite.MC_METHOD6E();
      float floatValue = 0.0F;
      float floatValue2 = 0.0F;
      applyByteBuffer(buffer, floatValue2, floatValue, u0, v0);
      float u02 = textureAtlasSprite.MC_METHOD6E();
      float floatValue3 = 0.0F;
      applyByteBuffer(buffer, floatValue3, height, u02, v1);
      float u1 = textureAtlasSprite.MC_METHOD7E();
      applyByteBuffer(buffer, width2, height, u1, v1);
      float u12 = textureAtlasSprite.MC_METHOD7E();
      float floatValue4 = 0.0F;
      applyByteBuffer(buffer, width2, floatValue4, u12, v0);
      ((Buffer) buffer).flip();
      MC_CLASS4C buffer2 =
          MC_CLASS2C.MC_METHODjB().MC_METHOD8E(UnsafeMemory.directBufferUtil, 32, buffer);
      MC_CLASS0C gpuBufferSlice =
          MC_CLASS2C
              .MC_METHODVC()
              .MC_METHODWC(
                  new Matrix4f((Matrix4fc) Vec3dAccess.getObject18()),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  new Vector3f(),
                  new Matrix4f());

      try {
        {
          MC_CLASS9C renderPass =
              commandEncoder.MC_METHODuB(
                  UnsafeMemory.directBufferUtil,
                  this.mcGE.MC_METHODrE(),
                  Optional.empty(),
                  this.mcGE.MC_METHODsE(),
                  OptionalDouble.empty());

          try {
            renderPass.MC_METHODvB(MC_CLASSJD.MC_FIELDvB);
            MC_CLASS2C.MC_METHODwB(renderPass);
            renderPass.MC_METHODYC("DynamicTransforms", gpuBufferSlice);
            renderPass.MC_METHODzB(0, buffer2.MC_METHODyB());
            renderPass.MC_METHODLC(
                "Sampler0",
                textureView,
                MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELDtB));
            MC_CLASS8C sequentialBuffer = MC_CLASS2C.MC_METHODqB(MC_CLASS7C.MC_FIELDZB);
            renderPass.MC_METHOD2B(sequentialBuffer.MC_METHODrB(6), sequentialBuffer.MC_METHOD1B());
            renderPass.MC_METHOD3B(6, 1, 0, 0, 0);
          } finally {
            if (renderPass != null) {
              renderPass.MC_METHOD4B();
            }
          }
        }
      } finally {
        buffer2.MC_METHOD9E();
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

  private void applyMc3C(MC_CLASS3C commandEncoder, int count2) {
    int product = count2 * count2;
    if (this.byteBuffer2 == null || this.byteBuffer2.capacity() < product << 2) {
      this.byteBuffer2 = NativeByteBufferHelper.getByteBuffer(product << 2);
    }

    ((Buffer) this.byteBuffer2).clear();
    ByteBuffer byteBuffer22 = this.byteBuffer2;
    if (DynamicTexture.getDynamicTexture()
        .matchesObject(this.mcGE.MC_METHODyE(), count2, count2, byteBuffer22)) {
      IntBuffer buffer = this.byteBuffer2.duplicate().order(ByteOrder.nativeOrder()).asIntBuffer();
      int count3 = 0;

      for (int index2 = 0; index2 < count2; index2++) {
        int intValue = index2;

        for (int index3 = 0; index3 < count2; index3++) {
          super.intBuffer.put(intValue * count2 + index3, buffer.get(count3));
          count3++;
        }
      }
    }
  }

  private void onInt(int width2) {
    if (this.mcGE == null || this.width != width2) {
      if (this.mcGE == null) {
        this.mcGE = new MC_CLASSGE("", width2, width2, true, MC_CLASSOD.MC_FIELD5B);
      } else {
        this.mcGE.MC_METHOD0E(width2, width2);
      }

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
    if (this.mcGE != null) {
      this.mcGE.MC_METHOD$E();
      this.mcGE = null;
    }

    this.width = 0;
  }
}
