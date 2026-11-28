package com.doomsdayclient.mc.registry;

import com.doomsdayclient.gui.render.UiItemRenderer1_21_6;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess26_3;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.render.texture.TextureAllocator26_3;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAI;
import net.minecraft.obf.MC_CLASSBJ;
import net.minecraft.obf.MC_CLASSCJ;
import net.minecraft.obf.MC_CLASSFI;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSlB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class Registry26_3 extends UiItemRenderer1_21_6 {
  private static final int SIZE = 4210752;
  private MC_CLASSBJ mcBJ;
  private int width;
  private MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODuA();
  private static final MC_CLASSNC MC_NC = new MC_CLASSNC();
  private Registry1_21_6 registry1_21_6;
  private static final boolean ENABLED = false;
  private static final boolean ACTIVE = false;
  private ByteBuffer byteBuffer2;

  public Registry26_3(Object value) {
    super(value);
  }

  @Override
  public void applyObject(Object itemStack2, Integer intValue, float floatValue) {
    int count2;
    if ((count2 =
            (int)
                MathHelper.getDouble4(
                    ((itemStack2 == null && intValue != null ? 1 : 0) != 0 ? 18 : 16) * floatValue))
        > 0) {
      if (super.byteBuffer == null || super.byteBuffer.capacity() != count2 * count2 << 2) {
        super.byteBuffer = NativeByteBufferHelper.getByteBuffer(count2 * count2 << 2);
        super.count = count2;
        super.size = count2;
        super.intBuffer = super.byteBuffer.asIntBuffer();
      }

      this.onInt(count2);
      MC_CLASSLF commandEncoder;
      (commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI())
          .MC_METHODwI(
                  UnsafeMemory.directBufferUtil,
                  this.mcBJ.MC_METHODtS(),
                  GlFramebufferPool26_1.getOptional(4210752),
                  this.mcBJ.MC_METHODuS(),
                  OptionalDouble.of(0.0))
              .MC_METHOD7I();
      Vec3dAccess26_3.mcaC = this.mcBJ.MC_METHODtS();
      Vec3dAccess26_3.mcaC2 = this.mcBJ.MC_METHODuS();

      try {
        if (itemStack2 != null) {
          float width2 = this.mcAA2.MC_METHODhB().MC_METHODqG();
          float height = this.mcAA2.MC_METHODhB().MC_METHODrG();
          float floatValue2 = 11000.0F;
          float floatValue3 = 1000.0F;
          float floatValue4 = 0.0F;
          float floatValue5 = height;
          float floatValue6 = width2;
          float floatValue7 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue7, floatValue6, floatValue5, floatValue4, floatValue3, floatValue2);
          MC_CLASS_A itemStack = (MC_CLASS_A) itemStack2;
          this.mcAA2
              .MC_METHODMQ()
              .MC_METHODNQ(
                  MC_NC,
                  itemStack,
                  MC_CLASSFI.MC_FIELDwH,
                  this.mcAA2.MC_FIELDiB,
                  this.mcAA2.MC_FIELDWA,
                  0);
          MC_CLASSGA poseStack;
          (poseStack = new MC_CLASSGA())
              .MC_METHODvS(
                  this.mcAA2.MC_METHODhB().MC_METHODqG() / 2.0F,
                  this.mcAA2.MC_METHODhB().MC_METHODrG() / 2.0F,
                  0.0F);
          float width3 = this.mcAA2.MC_METHODhB().MC_METHODqG();
          float height2 = this.mcAA2.MC_METHODhB().MC_METHODrG();
          MathHelper.createFloat(MathHelper.computeFloat(width3, height2) - 1.0F, 6.0F);
          poseStack.MC_METHODwS(width3, -height2, width3 / 2.0F);
          if (BlockPosAccess.supportsClientSessionState(null, null, itemStack2)) {
            this.mcAA2.MC_FIELDmH.MC_METHODAQ().MC_METHODBQ(MC_CLASSAI.MC_FIELDGK);
          } else {
            this.mcAA2.MC_FIELDmH.MC_METHODAQ().MC_METHODBQ(MC_CLASSAI.MC_FIELDpH);
          }

          MC_NC.MC_METHODxS(
              poseStack,
              (MC_CLASSfC) Vec3dAccess.getObject19(),
              15728880,
              MC_CLASSCJ.MC_FIELDHK,
              0);
          Vec3dAccess.initialize7();
          Vec3dAccess.initialize();
          width2 = this.mcAA2.MC_METHODhB().MC_METHODqG();
          height = this.mcAA2.MC_METHODhB().MC_METHODrG();
          float floatValue8 = 11000.0F;
          float floatValue9 = 1000.0F;
          float floatValue10 = 0.0F;
          float floatValue11 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue11, width2, height, floatValue10, floatValue9, floatValue8);
        } else if (intValue != null) {
          this.applyMcLF(commandEncoder, count2, intValue);
          float width4 = this.mcAA2.MC_METHODhB().MC_METHODqG();
          float height3 = this.mcAA2.MC_METHODhB().MC_METHODrG();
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
        Vec3dAccess26_3.mcaC = null;
        Vec3dAccess26_3.mcaC2 = null;
      }

      if (this.registry1_21_6 != null) {
        this.applyInt(count2, this.registry1_21_6);
      } else {
        this.applyMcLF(commandEncoder, count2);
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
            (dynamicTexture = DynamicTexture.getDynamicTexture()).getInt(this.mcBJ.MC_METHODyS()))
        > 0) {
      RegistryAdapter26_3 registryAdapter26_3;
      (registryAdapter26_3 = new RegistryAdapter26_3(null)).registry1_21_6 = registry1_21_62;
      dynamicTexture.matchesInt(intValue2, new TextureAllocator26_3(registryAdapter26_3));
    }
  }

  private void applyMcLF(MC_CLASSLF commandEncoder, int intValue, int intValue2) {
    MC_CLASSlB textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASSlB) RegistryAccessor.parseObject(intValue2)) != null) {
      MC_CLASSaC textureView =
          this.mcAA2.MC_METHOD7O().MC_METHOD8Q(textureAtlasSprite.MC_METHODaO()).MC_METHODzS();
      float width2 = this.mcAA2.MC_METHODhB().MC_METHODqG();
      float height = this.mcAA2.MC_METHODhB().MC_METHODrG();
      float floatValue = 11000.0F;
      float floatValue2 = 1000.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      DrawContextHelper.writeFloat(
          floatValue4, width2, height, floatValue3, floatValue2, floatValue);
      float height2 = this.mcAA2.MC_METHODhB().MC_METHODrG();
      float width3 = this.mcAA2.MC_METHODhB().MC_METHODqG();
      float v0 = textureAtlasSprite.MC_METHODiK();
      float v1 = textureAtlasSprite.MC_METHODjK();
      ByteBuffer buffer;
      ByteBuffer buffer2 = buffer = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
      float u0 = textureAtlasSprite.MC_METHODgK();
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      applyByteBuffer(buffer2, floatValue6, floatValue5, u0, v0);
      float u02 = textureAtlasSprite.MC_METHODgK();
      float floatValue7 = 0.0F;
      applyByteBuffer(buffer, floatValue7, height2, u02, v1);
      float u1 = textureAtlasSprite.MC_METHODhK();
      applyByteBuffer(buffer, width3, height2, u1, v1);
      float u12 = textureAtlasSprite.MC_METHODhK();
      float floatValue8 = 0.0F;
      applyByteBuffer(buffer, width3, floatValue8, u12, v0);
      ((Buffer) buffer).flip();
      MC_CLASSMF buffer3 =
          MC_CLASSKF.MC_METHODkI().MC_METHOD1S(UnsafeMemory.directBufferUtil, 32, buffer);
      MC_CLASSTF gpuBufferSlice =
          MC_CLASSKF.MC_METHODfJ()
              .MC_METHODgJ(
                  new Matrix4f((Matrix4fc) Vec3dAccess.getObject18()),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  new Vector3f(),
                  new Matrix4f());

      try {
        {
          MC_CLASSRF renderPass =
              commandEncoder.MC_METHODwI(
                  UnsafeMemory.directBufferUtil,
                  this.mcBJ.MC_METHODtS(),
                  Optional.empty(),
                  this.mcBJ.MC_METHODuS(),
                  OptionalDouble.empty());

          try {
            renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(MC_CLASSfF.MC_FIELDQE));
            MC_CLASSKF.MC_METHODzI(renderPass);
            renderPass.MC_METHODiJ("DynamicTransforms", gpuBufferSlice);
            renderPass.MC_METHOD3I(0, buffer3.MC_METHOD2I());
            renderPass.MC_METHODVJ(
                "Sampler0",
                textureView,
                MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDOE));
            MC_CLASSQF sequentialBuffer = MC_CLASSKF.MC_METHODrI(MC_CLASSPF.MC_FIELD_D);
            renderPass.MC_METHOD5I(sequentialBuffer.MC_METHODsI(6), sequentialBuffer.MC_METHOD4I());
            renderPass.MC_METHOD6I(6, 1, 0, 0, 0);
          } finally {
            if (renderPass != null) {
              renderPass.MC_METHOD7I();
            }
          }
        }
      } finally {
        buffer3.MC_METHOD2S();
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

  private void applyMcLF(MC_CLASSLF commandEncoder, int count2) {
    int product = count2 * count2;
    if (this.byteBuffer2 == null || this.byteBuffer2.capacity() < product << 2) {
      this.byteBuffer2 = NativeByteBufferHelper.getByteBuffer(product << 2);
    }

    ((Buffer) this.byteBuffer2).clear();
    DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();
    MC_CLASSWC colorTexture = this.mcBJ.MC_METHODyS();
    ByteBuffer byteBuffer22 = this.byteBuffer2;
    if (dynamicTexture.matchesObject(colorTexture, count2, count2, byteBuffer22)) {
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
    if (this.mcBJ == null || this.width != width2) {
      if (this.mcBJ == null) {
        this.mcBJ =
            new MC_CLASSBJ("", width2, width2, MC_CLASSjF.MC_FIELDyF, MC_CLASSjF.MC_FIELDSE);
      } else {
        this.mcBJ.MC_METHOD3S(width2, width2);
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
    if (this.mcBJ != null) {
      this.mcBJ.MC_METHOD4S();
      this.mcBJ = null;
    }

    this.width = 0;
  }
}
