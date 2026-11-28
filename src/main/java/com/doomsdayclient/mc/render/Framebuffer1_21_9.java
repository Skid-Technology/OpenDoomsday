package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer1_21_9 extends MC_CLASSgA implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASShA.MC_METHODUA(0, 255, 255, 255);

  public Framebuffer1_21_9(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag);
  }

  private MC_CLASSjA createMcjA(
      String text, MC_CLASSiA textureFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSkA.MC_METHODVA();
      int intValue3 = MC_CLASSkA.MC_METHODWA();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSkA.MC_METHODXA(intValue3);
      MC_CLASSkA.MC_METHODYA(3553, 33085, count2 - 1);
      MC_CLASSkA.MC_METHODYA(3553, 33082, 0);
      MC_CLASSkA.MC_METHODYA(3553, 33083, count2 - 1);
      if (textureFormat.MC_METHODZA()) {
        MC_CLASSkA.MC_METHODYA(3553, 34892, 0);
      }

      for (int index2 = 0; index2 < count2; index2++) {
        if (this.index == 1) {
          TesselatorHelper.applyInt(
              3553,
              0,
              32855,
              intValue >> index2,
              intValue2 >> index2,
              0,
              6408,
              5121,
              (java.nio.ByteBuffer) null);
        } else if (this.index == 2) {
          IntBuffer intBuffer;
          (intBuffer = NativeByteBufferHelper.getIntBuffer(4)).put(new int[] {1, 1, 1, 6403});
          ((Buffer) intBuffer).position(0);
          GL11C.glTexParameteriv(3553, 36422, intBuffer);
          TesselatorHelper.applyInt(
              3553,
              0,
              6403,
              intValue >> index2,
              intValue2 >> index2,
              0,
              6403,
              5121,
              (java.nio.ByteBuffer) null);
        } else {
          TesselatorHelper.applyInt(
              3553,
              0,
              32856,
              intValue >> index2,
              intValue2 >> index2,
              0,
              6408,
              5121,
              (java.nio.ByteBuffer) null);
        }
      }

      int intValue4;
      if ((intValue4 = MC_CLASSkA.MC_METHODaA()) == 1285) {
        throw new MC_CLASSlA(
            new ProtectedStringBuilder(StringTable.STR_COULD_NOT_ALLOCATE_TEXTURE_OF)
                .appendInt(intValue)
                .appendProtectedCharSeque(StringTable.STR_X2)
                .appendInt(intValue2)
                .appendProtectedCharSeque(StringTable.STR_FOR)
                .appendString(text)
                .readString());
      } else if (intValue4 != 0) {
        throw new ClientIllegalStateException(
            new ProtectedStringBuilder(StringTable.STR_OPENGL_ERROR2).appendInt(intValue4));
      } else {
        return new FramebufferAdapter1_21_9(
            text, textureFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODbA(int width, int height) {
    if (ClientState.strict) {
      super.MC_METHODbA(width, height);
      if (this.MC_FIELDIA instanceof MC_CLASSmA) {
        ((MC_CLASSmA) this.MC_FIELDIA).MC_METHODcA();
        ((MC_CLASSoA) this.MC_FIELDJA).MC_METHODdA();
      }

      this.MC_FIELDIA =
          this.createMcjA(
              StringTable.STR_EMPTY4.readString(), MC_CLASSiA.MC_FIELDKA, width, height, 1);
      this.MC_FIELDJA = MC_CLASSJA.MC_METHODeA().MC_METHODfA(this.MC_FIELDIA);
      this.MC_FIELDIA.MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
      this.MC_METHODhA(MC_CLASSrA.MC_FIELDMA, true);
    } else {
      MC_CLASSJA.MC_METHODiA();
      int maxTextureSize = MC_CLASSJA.MC_METHODeA().MC_METHODjA();
      if (width > 0 && width <= maxTextureSize && height > 0 && height <= maxTextureSize) {
        this.MC_FIELDNA = width;
        this.MC_FIELDOA = height;
        if (this.enabled) {
          this.MC_FIELDRA =
              MC_CLASSJA.MC_METHODeA()
                  .MC_METHODkA(
                      new ProtectedStringBuilder()
                          .appendString(this.MC_FIELDPA)
                          .appendProtectedCharSeque(StringTable.STR_DEPTH)
                          .readString(),
                      15,
                      MC_CLASSiA.MC_FIELDQA,
                      width,
                      height,
                      1,
                      1);
          this.MC_FIELDSA = MC_CLASSJA.MC_METHODeA().MC_METHODfA(this.MC_FIELDRA);
          this.MC_FIELDRA.MC_METHODlA(MC_CLASSrA.MC_FIELDMA, false);
          this.MC_FIELDRA.MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
        }

        this.MC_FIELDIA =
            this.createMcjA(
                StringTable.STR_EMPTY4.readString(), MC_CLASSiA.MC_FIELDKA, width, height, 1);
        this.MC_FIELDJA = MC_CLASSJA.MC_METHODeA().MC_METHODfA(this.MC_FIELDIA);
        this.MC_FIELDIA.MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
        this.MC_METHODhA(MC_CLASSrA.MC_FIELDMA, true);
      } else {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_WINDOW)
                .appendInt(width)
                .appendProtectedCharSeque(StringTable.STR_X2)
                .appendInt(height)
                .appendProtectedCharSeque(StringTable.STR_SIZE_OUT_OF_BOUNDS_MAX_SIZE)
                .appendInt(maxTextureSize)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_29));
      }
    }
  }

  private void MC_METHODhA(MC_CLASSrA filterMode, boolean flag) {
    if (this.MC_FIELDIA == null) {
      throw new ClientIllegalStateException(StringTable.STR_CAN_T_CHANGE_FILTER_MODE_COLOR_TEX);
    } else {
      if (flag || filterMode != this.MC_FIELDTA) {
        this.MC_FIELDTA = filterMode;
        this.MC_FIELDIA.MC_METHODlA(filterMode, false);
      }
    }
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    int intValue3 = flag3 ? 1 : 0;
    this.applyInt(intValue, intValue2, flag, flag2, intValue3);
  }

  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2) {
    this.applyInt(intValue, intValue2, flag, flag2, false);
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean enabled2, boolean flag, int index2) {
    this.enabled = enabled2;
    this.index = index2;
    this.floats = new float[4];
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 0.0F;
    this.MC_METHODmA(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    return ((MC_CLASSmA) this.MC_FIELDIA)
        .MC_METHODoA(((MC_CLASSsA) MC_CLASSJA.MC_METHODeA()).MC_METHODnA(), this.MC_FIELDRA);
  }

  @Override
  public void update() {
    this.MC_METHODpA();
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELDUA;
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDRA != null) {
      MC_CLASSJA.MC_METHODeA()
          .MC_METHODqA()
          .MC_METHODrA(this.MC_FIELDIA, this.size, this.MC_FIELDRA, 1.0);
    } else {
      MC_CLASSJA.MC_METHODeA().MC_METHODqA().MC_METHODsA(this.MC_FIELDIA, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASShA.MC_METHODtA(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {
    if (intValue == 9728) {
      this.MC_METHODuA(MC_CLASSrA.MC_FIELDMA);
    } else {
      this.MC_METHODuA(MC_CLASSrA.MC_FIELDVA);
    }
  }

  public void setMcnA(MC_CLASSnA mcnA) {
    if (this.getCapacity() >= 0) {
      MC_CLASSzA bufferBuilder =
          MC_CLASSvA.MC_METHODvA().MC_METHODwA(MC_CLASSwA.MC_FIELDWA, MC_CLASSyA.MC_FIELDXA);
      MC_CLASSkA.MC_METHODXA(this.getCapacity());
      float width = this.MC_FIELDNA;
      float height = this.MC_FIELDOA;
      bufferBuilder
          .MC_METHODxA(0.0F, height, 0.0F)
          .MC_METHODyA(0.0F, 0.0F)
          .MC_METHODzA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODxA(width, height, 0.0F)
          .MC_METHODyA(1.0F, 0.0F)
          .MC_METHODzA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODxA(width, 0.0F, 0.0F)
          .MC_METHODyA(1.0F, 1.0F)
          .MC_METHODzA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODxA(0.0F, 0.0F, 0.0F)
          .MC_METHODyA(0.0F, 1.0F)
          .MC_METHODzA(255, 255, 255, 255);
      this.applyMc2A(bufferBuilder.MC_METHOD1A(), mcnA);
    }
  }

  public void applyMcnA(
      MC_CLASSnA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSzA bufferBuilder =
          MC_CLASSvA.MC_METHODvA().MC_METHODwA(MC_CLASSwA.MC_FIELDWA, MC_CLASSyA.MC_FIELDXA);
      MC_CLASSkA.MC_METHODXA(this.getCapacity());
      float width = this.MC_FIELDNA;
      float height = this.MC_FIELDOA;
      bufferBuilder
          .MC_METHODxA(0.0F, height, 0.0F)
          .MC_METHODyA(0.0F, 0.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(width, height, 0.0F)
          .MC_METHODyA(1.0F, 0.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(width, 0.0F, 0.0F)
          .MC_METHODyA(1.0F, 1.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(0.0F, 0.0F, 0.0F)
          .MC_METHODyA(0.0F, 1.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      this.applyMc2A(bufferBuilder.MC_METHOD1A(), gpuTextureView);
    }
  }

  public void updateMcnA(
      MC_CLASSnA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSzA bufferBuilder =
          MC_CLASSvA.MC_METHODvA().MC_METHODwA(MC_CLASSwA.MC_FIELDWA, MC_CLASSyA.MC_FIELDXA);
      MC_CLASSkA.MC_METHODXA(this.getCapacity());
      float width = this.MC_FIELDNA;
      float height = this.MC_FIELDOA;
      bufferBuilder
          .MC_METHODxA(0.0F, 0.0F, 0.0F)
          .MC_METHODyA(0.0F, 0.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(0.0F, height, 0.0F)
          .MC_METHODyA(0.0F, 1.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(width, height, 0.0F)
          .MC_METHODyA(1.0F, 1.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODxA(height, 0.0F, 0.0F)
          .MC_METHODyA(1.0F, 0.0F)
          .MC_METHODzA(intValue, intValue2, intValue3, intValue4);
      this.applyMc2A(bufferBuilder.MC_METHOD1A(), gpuTextureView);
    }
  }

  public void applyMc2A(MC_CLASS2A meshData, MC_CLASSnA gpuTextureView) {
    MC_CLASS3A renderPipeline = (MC_CLASS3A) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      MC_CLASSKA gpuBufferSlice =
          MC_CLASSJA
              .MC_METHODAA()
              .MC_METHODBA(
                  MC_CLASSJA.MC_METHOD2A(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  MC_CLASSJA.MC_METHOD3A(),
                  MC_CLASSJA.MC_METHOD4A());
      MC_CLASS4A gpuBuffer = renderPipeline.MC_METHOD5A().MC_METHOD7A(meshData.MC_METHOD6A());
      MC_CLASS4A buffer;
      MC_CLASS7A indexType;
      if (meshData.MC_METHOD8A() == null) {
        MC_CLASS6A sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSJA.MC_METHOD$A(meshData.MC_METHOD9A().MC_METHOD0A()))
                .MC_METHODAB(meshData.MC_METHOD9A().MC_METHOD_A());
        indexType = sequentialBuffer.MC_METHODBB();
      } else {
        buffer = renderPipeline.MC_METHOD5A().MC_METHODCB(meshData.MC_METHOD8A());
        indexType = meshData.MC_METHOD9A().MC_METHODDB();
      }
      {
        MC_CLASS8A renderPass =
            MC_CLASSJA.MC_METHODeA()
                .MC_METHODqA()
                .MC_METHODEB(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    OptionalInt.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODFB(renderPipeline);
          MC_CLASSJA.MC_METHODGB(renderPass);
          renderPass.MC_METHODHB(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHODIB(0, gpuBuffer);
          MC_CLASS9A scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSJA.MC_METHODJB()).MC_METHODKB()) {
            renderPass.MC_METHODPB(
                scissorStateForRenderTypeDraws.MC_METHODLB(),
                scissorStateForRenderTypeDraws.MC_METHODMB(),
                scissorStateForRenderTypeDraws.MC_METHODNB(),
                scissorStateForRenderTypeDraws.MC_METHODOB());
          }

          renderPass.MC_METHODQB(buffer, indexType);
          renderPass.MC_METHODRB(0, 0, meshData.MC_METHOD9A().MC_METHOD_A(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODSB();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODTB();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODTB();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public int getCapacity() {
    return this.MC_METHODUB() == null ? -1 : ((MC_CLASSmA) this.MC_METHODUB()).MC_METHODVB();
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELDNA;
  }

  @Override
  public int getLength() {
    return this.MC_FIELDOA;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width = this.MC_FIELDNA;
      float height = this.MC_FIELDOA;
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      renderHelper.applyFloat(
          floatValue6,
          floatValue5,
          width,
          height,
          floatValue4,
          floatValue3,
          floatValue2,
          floatValue,
          -1);
    }
  }

  @Override
  public Object readObject() {
    return this.MC_METHODUB();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODWB();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODXB();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODYB();
  }

  public void setObject(Object object) {
    this.setMcnA((MC_CLASSnA) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcnA((MC_CLASSnA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcnA((MC_CLASSnA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
