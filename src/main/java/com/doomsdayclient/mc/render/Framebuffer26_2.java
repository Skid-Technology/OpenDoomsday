package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSXD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSZD;
import net.minecraft.obf.MC_CLASSaD;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer26_2 extends MC_CLASSIB implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSVD.MC_METHODmC(0, 255, 255, 255);
  private final boolean active = RenderBackend.isActive();
  private int length;

  public Framebuffer26_2(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag, MC_CLASSOD.MC_FIELD5B);
  }

  private MC_CLASSVC createMcVC(
      String text, MC_CLASSOD gpuFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSWD.MC_METHODnC();
      int intValue3 = MC_CLASSWD.MC_METHODoC();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSWD.MC_METHODpC(intValue3);
      MC_CLASSWD.MC_METHODqC(3553, 33085, count2 - 1);
      MC_CLASSWD.MC_METHODqC(3553, 33082, 0);
      MC_CLASSWD.MC_METHODqC(3553, 33083, count2 - 1);
      if (gpuFormat.MC_METHODrC()) {
        MC_CLASSWD.MC_METHODqC(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSWD.MC_METHODsC()) == 1285) {
        throw new MC_CLASSXD(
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
        return new FramebufferAdapter26_2(text, gpuFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODtC(int width2, int height2) {
    if (ClientState.dirty || this.active) {
      super.MC_METHODtC(width2, height2);
      if (this.active) {
        DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();
        MC_CLASSZC colorTextureView2 = this.MC_FIELDDB;
        MC_CLASSVC colorTexture2 = this.MC_FIELD_A;
        int length2 = this.length;
        this.length = dynamicTexture.createInt(length2, colorTexture2, colorTextureView2);
      }
    } else if (ClientState.strict) {
      super.MC_METHODtC(width2, height2);
      if (this.MC_FIELD_A instanceof MC_CLASSYD) {
        ((MC_CLASSYD) this.MC_FIELD_A).MC_METHODuC();
        ((MC_CLASSZD) this.MC_FIELDDB).MC_METHODvC();
      }

      this.MC_FIELD_A =
          this.createMcVC(
              StringTable.STR_EMPTY4.readString(), MC_CLASSOD.MC_FIELD5B, width2, height2, 1);
      this.MC_FIELDDB = (MC_CLASSZC) DrawContextHelper.findObject(this.MC_FIELD_A);
      this.applyMcHD(MC_CLASSHD.MC_FIELDtB, true);
    } else {
      MC_CLASS2C.MC_METHODwC();
      int intValue = DrawContextHelper.getInt8();
      if (width2 > 0 && width2 <= intValue && height2 > 0 && height2 <= intValue) {
        this.MC_FIELDXB = width2;
        this.MC_FIELDYB = height2;
        if (this.enabled) {
          String text = StringTable.STR_DEPTH2.readString();
          MC_CLASSOD d32_FLOAT = MC_CLASSOD.MC_FIELDxB;
          this.MC_FIELDAB =
              (MC_CLASSVC)
                  DrawContextHelper.computeObject(text, 15, d32_FLOAT, width2, height2, 1, 1);
          this.MC_FIELDEB = (MC_CLASSZC) DrawContextHelper.findObject(this.MC_FIELDAB);
        }

        this.MC_FIELD_A =
            this.createMcVC(
                StringTable.STR_EMPTY4.readString(), MC_CLASSOD.MC_FIELD5B, width2, height2, 1);
        this.MC_FIELDDB = (MC_CLASSZC) DrawContextHelper.findObject(this.MC_FIELD_A);
        this.applyMcHD(MC_CLASSHD.MC_FIELDtB, true);
      } else {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_WINDOW)
                .appendInt(width2)
                .appendProtectedCharSeque(StringTable.STR_X2)
                .appendInt(height2)
                .appendProtectedCharSeque(StringTable.STR_SIZE_OUT_OF_BOUNDS_MAX_SIZE)
                .appendInt(intValue)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_29));
      }
    }
  }

  private void applyMcHD(MC_CLASSHD filterMode, boolean flag) {
    if (this.MC_FIELD_A == null) {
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
    this.MC_METHODxC(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    if (this.MC_FIELD_A == null) {
      return -1;
    } else if (!(this.MC_FIELD_A instanceof MC_CLASSYD)) {
      return -1;
    } else {
      MC_CLASSYD colorTexture2 = (MC_CLASSYD) this.MC_FIELD_A;
      return GlFramebufferPool1_21_5.createInt(
          BlockPosAccess.getObject6(), colorTexture2, this.MC_FIELDAB);
    }
  }

  @Override
  public void update() {
    this.MC_METHODyC();
    if (this.active && this.length > 0) {
      DynamicTexture.getDynamicTexture().setInt(this.length);
      this.length = 0;
    }
  }

  @Override
  public void MC_METHODyC() {
    super.MC_METHODyC();
    if (this.active && this.length > 0) {
      DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();
      Object value = null;
      Object value2 = null;
      int length2 = this.length;
      dynamicTexture.createInt(length2, value2, value);
    }
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELDaB;
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDAB != null) {
      double doubleValue = 1.0;
      MC_CLASSVC depthTexture2 = this.MC_FIELDAB;
      int size2 = this.size;
      MC_CLASSVC colorTexture2 = this.MC_FIELD_A;
      DrawContextHelper.updateObject(colorTexture2, size2, depthTexture2, doubleValue);
    } else {
      DrawContextHelper.updateObject(this.MC_FIELD_A, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSVD.MC_METHODzC(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {}

  public void setMcZC(MC_CLASSZC mcZC) {
    if (this.getCapacity() >= 0) {
      MC_CLASSvB mcvB =
          GlFramebufferPool1_21_5.createMcvB(MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDwB);
      this.onUpdate();
      float width2 = this.MC_FIELDXB;
      float height2 = this.MC_FIELDYB;
      mcvB.MC_METHODNC(0.0F, height2, 0.0F).MC_METHODOC(0.0F, 0.0F).MC_METHODPC(255, 255, 255, 255);
      mcvB.MC_METHODNC(width2, height2, 0.0F)
          .MC_METHODOC(1.0F, 0.0F)
          .MC_METHODPC(255, 255, 255, 255);
      mcvB.MC_METHODNC(width2, 0.0F, 0.0F).MC_METHODOC(1.0F, 1.0F).MC_METHODPC(255, 255, 255, 255);
      mcvB.MC_METHODNC(0.0F, 0.0F, 0.0F).MC_METHODOC(0.0F, 1.0F).MC_METHODPC(255, 255, 255, 255);
      this.applyMcLD(mcvB.MC_METHOD1C(), mcZC);
    }
  }

  public void applyMcZC(
      MC_CLASSZC gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSvB mcvB =
          GlFramebufferPool1_21_5.createMcvB(MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDwB);
      this.onUpdate();
      float width2 = this.MC_FIELDXB;
      float height2 = this.MC_FIELDYB;
      mcvB.MC_METHODNC(0.0F, height2, 0.0F)
          .MC_METHODOC(0.0F, 0.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(width2, height2, 0.0F)
          .MC_METHODOC(1.0F, 0.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(width2, 0.0F, 0.0F)
          .MC_METHODOC(1.0F, 1.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(0.0F, 0.0F, 0.0F)
          .MC_METHODOC(0.0F, 1.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      this.applyMcLD(mcvB.MC_METHOD1C(), gpuTextureView);
    }
  }

  public void updateMcZC(
      MC_CLASSZC gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSvB mcvB =
          GlFramebufferPool1_21_5.createMcvB(MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDwB);
      this.onUpdate();
      float width2 = this.MC_FIELDXB;
      float height2 = this.MC_FIELDYB;
      mcvB.MC_METHODNC(0.0F, 0.0F, 0.0F)
          .MC_METHODOC(0.0F, 0.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(0.0F, height2, 0.0F)
          .MC_METHODOC(0.0F, 1.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(width2, height2, 0.0F)
          .MC_METHODOC(1.0F, 1.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      mcvB.MC_METHODNC(height2, 0.0F, 0.0F)
          .MC_METHODOC(1.0F, 0.0F)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
      this.applyMcLD(mcvB.MC_METHOD1C(), gpuTextureView);
    }
  }

  public void applyMcLD(MC_CLASSLD meshData, MC_CLASSZC gpuTextureView) {
    MC_CLASSWC renderPipeline = (MC_CLASSWC) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASS0C gpuBufferSlice =
          (MC_CLASS0C)
              DrawContextHelper.computeObject(
                  Vec3dAccess.getObject18(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASS4C mc4C =
          GlFramebufferPool1_21_5.createMc4C(renderPipeline.MC_METHODRC(0), meshData.MC_METHODSC());
      MC_CLASS4C buffer;
      C c;
      if (meshData.MC_METHOD2C() == null) {
        MC_CLASS8C sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASS2C.MC_METHODqB(meshData.MC_METHODTC().MC_METHOD3C()))
                .MC_METHODrB(meshData.MC_METHODTC().MC_METHODUC());
        c = sequentialBuffer.MC_METHOD1B();
      } else {
        buffer =
            GlFramebufferPool1_21_5.computeMc4C(
                renderPipeline.MC_METHODRC(0), meshData.MC_METHOD2C());
        c = meshData.MC_METHODTC().MC_METHOD4C();
      }

      if (this.active) {
        DynamicTexture.getDynamicTexture().execute();
      }
      {
        MC_CLASS9C renderPass =
            MC_CLASS2C.MC_METHODjB()
                .MC_METHODkB()
                .MC_METHODuB(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    Optional.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODvB(renderPipeline);
          MC_CLASS2C.MC_METHODwB(renderPass);
          renderPass.MC_METHODYC(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHODzB(0, mc4C.MC_METHODyB());
          if (this.active) {
            DrawContextHelper.updateObject(renderPass);
          }

          MC_CLASSaD scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASS2C.MC_METHOD5C()).MC_METHOD6C()) {
            renderPass.MC_METHODZC(
                scissorStateForRenderTypeDraws.MC_METHOD7C(),
                scissorStateForRenderTypeDraws.MC_METHOD8C(),
                scissorStateForRenderTypeDraws.MC_METHOD9C(),
                scissorStateForRenderTypeDraws.MC_METHOD0C());
          }

          renderPass.MC_METHOD2B(buffer, c);
          renderPass.MC_METHOD3B(meshData.MC_METHODTC().MC_METHODUC(), 1, 0, 0, 0);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD4B();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODbC();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODbC();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  private void onUpdate() {
    if (this.active) {
      TesselatorHelper.setInt(this.getCapacity());
    } else {
      MC_CLASSWD.MC_METHODpC(this.getCapacity());
    }
  }

  @Override
  public int getCapacity() {
    MC_CLASSVC colorTexture2;
    if ((colorTexture2 = this.MC_METHOD$C()) == null) {
      return -1;
    } else if (colorTexture2 instanceof MC_CLASSYD) {
      return ((MC_CLASSYD) colorTexture2).MC_METHOD_C();
    } else if (this.active) {
      return colorTexture2.MC_METHODcC() ? -1 : this.length;
    } else {
      return colorTexture2.MC_METHODcC() ? -1 : 1;
    }
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELDXB;
  }

  @Override
  public int getLength() {
    return this.MC_FIELDYB;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width2 = this.MC_FIELDXB;
      float height2 = this.MC_FIELDYB;
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      renderHelper.applyFloat(
          floatValue6,
          floatValue5,
          width2,
          height2,
          floatValue4,
          floatValue3,
          floatValue2,
          floatValue,
          -1);
    }
  }

  @Override
  public Object readObject() {
    return this.MC_METHOD$C();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODAD();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODsB();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODtB();
  }

  public void setObject(Object object) {
    this.setMcZC((MC_CLASSZC) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcZC((MC_CLASSZC) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcZC((MC_CLASSZC) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
