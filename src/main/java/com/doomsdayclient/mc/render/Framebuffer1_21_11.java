package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSvA;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer1_21_11 extends MC_CLASSTA implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSmB.MC_METHODHC(0, 255, 255, 255);
  public MethodInvoker methodInvoker;

  public Framebuffer1_21_11(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag);
  }

  private MC_CLASSkB createMckB(
      String text, MC_CLASSlB textureFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSjB.MC_METHODIC();
      int intValue3 = MC_CLASSjB.MC_METHODJC();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSjB.MC_METHODKC(intValue3);
      MC_CLASSjB.MC_METHODLC(3553, 33085, count2 - 1);
      MC_CLASSjB.MC_METHODLC(3553, 33082, 0);
      MC_CLASSjB.MC_METHODLC(3553, 33083, count2 - 1);
      if (textureFormat.MC_METHODMC()) {
        MC_CLASSjB.MC_METHODLC(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSjB.MC_METHODNC()) == 1285) {
        throw new MC_CLASSnB(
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
        return new FramebufferAdapter1_21_11(
            text, textureFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODOC(int width, int height) {
    if (ClientState.dirty) {
      super.MC_METHODOC(width, height);
    } else if (ClientState.strict) {
      super.MC_METHODOC(width, height);
      if (this.MC_FIELD5A instanceof MC_CLASSoB) {
        ((MC_CLASSoB) this.MC_FIELD5A).MC_METHODPC();
        ((MC_CLASSpB) this.MC_FIELD6A).MC_METHODQC();
      }

      this.MC_FIELD5A =
          this.createMckB(
              StringTable.STR_EMPTY4.readString(), MC_CLASSlB.MC_FIELD7A, width, height, 1);
      this.MC_FIELD6A = (MC_CLASSkA) DrawContextHelper.findObject(this.MC_FIELD5A);
      this.applyMcWB(MC_CLASSWB.MC_FIELDoA, true);
    } else {
      MC_CLASScA.MC_METHODRC();
      int intValue = DrawContextHelper.getInt8();
      if (width > 0 && width <= intValue && height > 0 && height <= intValue) {
        this.MC_FIELD8A = width;
        this.MC_FIELD9A = height;
        if (this.enabled) {
          String text = StringTable.STR_DEPTH2.readString();
          MC_CLASSlB depth32 = MC_CLASSlB.MC_FIELD0A;
          this.MC_FIELD$A =
              (MC_CLASSkB) DrawContextHelper.computeObject(text, 15, depth32, width, height, 1, 1);
          this.MC_FIELD_A = (MC_CLASSkA) DrawContextHelper.findObject(this.MC_FIELD$A);
        }

        this.MC_FIELD5A =
            this.createMckB(
                StringTable.STR_EMPTY4.readString(), MC_CLASSlB.MC_FIELD7A, width, height, 1);
        this.MC_FIELD6A = (MC_CLASSkA) DrawContextHelper.findObject(this.MC_FIELD5A);
        this.applyMcWB(MC_CLASSWB.MC_FIELDoA, true);
      } else {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_WINDOW)
                .appendInt(width)
                .appendProtectedCharSeque(StringTable.STR_X2)
                .appendInt(height)
                .appendProtectedCharSeque(StringTable.STR_SIZE_OUT_OF_BOUNDS_MAX_SIZE)
                .appendInt(intValue)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_29));
      }
    }
  }

  private void applyMcWB(MC_CLASSWB filterMode, boolean flag) {
    if (this.MC_FIELD5A == null) {
      throw new ClientIllegalStateException(StringTable.STR_CAN_T_CHANGE_FILTER_MODE_COLOR_TEX);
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
    this.MC_METHODSC(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    if (this.MC_FIELD5A == null) {
      return -1;
    } else if (!(this.MC_FIELD5A instanceof MC_CLASSoB)) {
      return -1;
    } else {
      MC_CLASSoB colorTexture = (MC_CLASSoB) this.MC_FIELD5A;
      MC_CLASSvA directStateAccess = (MC_CLASSvA) BlockPosAccess.getObject6();
      return colorTexture.MC_METHODTC(directStateAccess, this.MC_FIELD$A);
    }
  }

  @Override
  public void update() {
    this.MC_METHODUC();
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELDOA;
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELD$A != null) {
      double doubleValue = 1.0;
      MC_CLASSkB depthTexture = this.MC_FIELD$A;
      int size2 = this.size;
      MC_CLASSkB colorTexture = this.MC_FIELD5A;
      DrawContextHelper.updateObject(colorTexture, size2, depthTexture, doubleValue);
    } else {
      DrawContextHelper.updateObject(this.MC_FIELD5A, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSmB.MC_METHODVC(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {}

  public void setMckA(MC_CLASSkA mckA) {
    if (this.getCapacity() >= 0) {
      MC_CLASSQA bufferBuilder =
          MC_CLASSPA.MC_METHODSA().MC_METHODTA(MC_CLASSZA.MC_FIELDGA, MC_CLASSYA.MC_FIELDFA);
      MC_CLASSjB.MC_METHODKC(this.getCapacity());
      float width = this.MC_FIELD8A;
      float height = this.MC_FIELD9A;
      bufferBuilder
          .MC_METHODWC(0.0F, height, 0.0F)
          .MC_METHODXC(0.0F, 0.0F)
          .MC_METHODYC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODWC(width, height, 0.0F)
          .MC_METHODXC(1.0F, 0.0F)
          .MC_METHODYC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODWC(width, 0.0F, 0.0F)
          .MC_METHODXC(1.0F, 1.0F)
          .MC_METHODYC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODWC(0.0F, 0.0F, 0.0F)
          .MC_METHODXC(0.0F, 1.0F)
          .MC_METHODYC(255, 255, 255, 255);
      this.applyMcbA(bufferBuilder.MC_METHODUA(), mckA);
    }
  }

  public void applyMckA(
      MC_CLASSkA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSQA bufferBuilder =
          MC_CLASSPA.MC_METHODSA().MC_METHODTA(MC_CLASSZA.MC_FIELDGA, MC_CLASSYA.MC_FIELDFA);
      MC_CLASSjB.MC_METHODKC(this.getCapacity());
      float width = this.MC_FIELD8A;
      float height = this.MC_FIELD9A;
      bufferBuilder
          .MC_METHODWC(0.0F, height, 0.0F)
          .MC_METHODXC(0.0F, 0.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(width, height, 0.0F)
          .MC_METHODXC(1.0F, 0.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(width, 0.0F, 0.0F)
          .MC_METHODXC(1.0F, 1.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(0.0F, 0.0F, 0.0F)
          .MC_METHODXC(0.0F, 1.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      this.applyMcbA(bufferBuilder.MC_METHODUA(), gpuTextureView);
    }
  }

  public void updateMckA(
      MC_CLASSkA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSQA bufferBuilder =
          MC_CLASSPA.MC_METHODSA().MC_METHODTA(MC_CLASSZA.MC_FIELDGA, MC_CLASSYA.MC_FIELDFA);
      MC_CLASSjB.MC_METHODKC(this.getCapacity());
      float width = this.MC_FIELD8A;
      float height = this.MC_FIELD9A;
      bufferBuilder
          .MC_METHODWC(0.0F, 0.0F, 0.0F)
          .MC_METHODXC(0.0F, 0.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(0.0F, height, 0.0F)
          .MC_METHODXC(0.0F, 1.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(width, height, 0.0F)
          .MC_METHODXC(1.0F, 1.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODWC(height, 0.0F, 0.0F)
          .MC_METHODXC(1.0F, 0.0F)
          .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
      this.applyMcbA(bufferBuilder.MC_METHODUA(), gpuTextureView);
    }
  }

  public void applyMcbA(MC_CLASSbA meshData, MC_CLASSkA gpuTextureView) {
    MC_CLASSSA renderPipeline = (MC_CLASSSA) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSdA gpuBufferSlice =
          (MC_CLASSdA)
              DrawContextHelper.computeObject(
                  MC_CLASScA.MC_METHODVA(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSeA gpuBuffer = renderPipeline.MC_METHODWA().MC_METHODYA(meshData.MC_METHODXA());
      MC_CLASSeA buffer;
      MC_CLASShA indexType;
      if (meshData.MC_METHODZA() == null) {
        MC_CLASSgA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASScA.MC_METHODcA(meshData.MC_METHODaA().MC_METHODbA()))
                .MC_METHODeA(meshData.MC_METHODaA().MC_METHODdA());
        indexType = sequentialBuffer.MC_METHODfA();
      } else {
        buffer = renderPipeline.MC_METHODWA().MC_METHODgA(meshData.MC_METHODZA());
        indexType = meshData.MC_METHODaA().MC_METHODhA();
      }
      {
        MC_CLASSlA renderPass =
            MC_CLASScA.MC_METHODiA()
                .MC_METHODjA()
                .MC_METHODmA(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    OptionalInt.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODnA(renderPipeline);
          MC_CLASScA.MC_METHODvA(renderPass);
          renderPass.MC_METHODwA(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHODxA(0, gpuBuffer);
          MC_CLASSmA scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASScA.MC_METHODoA()).MC_METHODpA()) {
            renderPass.MC_METHODuA(
                scissorStateForRenderTypeDraws.MC_METHODqA(),
                scissorStateForRenderTypeDraws.MC_METHODrA(),
                scissorStateForRenderTypeDraws.MC_METHODsA(),
                scissorStateForRenderTypeDraws.MC_METHODtA());
          }

          renderPass.MC_METHODyA(buffer, indexType);
          renderPass.MC_METHODzA(0, 0, meshData.MC_METHODaA().MC_METHODdA(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD1A();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHOD2A();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHOD2A();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public int getCapacity() {
    MC_CLASSkB colorTexture;
    if ((colorTexture = this.MC_METHODZC()) == null) {
      return -1;
    } else if (colorTexture instanceof MC_CLASSoB) {
      return ((MC_CLASSoB) colorTexture).MC_METHODaC();
    } else {
      return colorTexture.MC_METHODSD() ? -1 : 1;
    }
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELD8A;
  }

  @Override
  public int getLength() {
    return this.MC_FIELD9A;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width = this.MC_FIELD8A;
      float height = this.MC_FIELD9A;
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
    return this.MC_METHODZC();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODbC();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODkA();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODlA();
  }

  public void setObject(Object object) {
    this.setMckA((MC_CLASSkA) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMckA((MC_CLASSkA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMckA((MC_CLASSkA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
