package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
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
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSUF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSaG;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASScG;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASSeG;
import net.minecraft.obf.MC_CLASSfG;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSwB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer26_3 extends MC_CLASSJB implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSaG.MC_METHODWL(0, 255, 255, 255);
  private final boolean active = RenderBackend.isActive();
  private int length;

  public Framebuffer26_3(boolean flag) {
    super(
        StringTable.STR_EMPTY4.readString(),
        MC_CLASSjF.MC_FIELDyF,
        flag ? MC_CLASSjF.MC_FIELDSE : null);
  }

  private MC_CLASSWC createMcWC(
      String text, MC_CLASSjF gpuFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSbG.MC_METHODXL();
      int intValue3 = MC_CLASSbG.MC_METHODYL();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSbG.MC_METHODZL(intValue3);
      MC_CLASSbG.MC_METHODaL(3553, 33085, count2 - 1);
      MC_CLASSbG.MC_METHODaL(3553, 33082, 0);
      MC_CLASSbG.MC_METHODaL(3553, 33083, count2 - 1);
      if (gpuFormat.MC_METHODbL()) {
        MC_CLASSbG.MC_METHODaL(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSbG.MC_METHODcL()) == 1285) {
        throw new MC_CLASScG(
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
        return new FramebufferAdapter26_3(text, gpuFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODdL(int width2, int height2) {
    if (ClientState.dirty || this.active) {
      super.MC_METHODdL(width2, height2);
      if (this.active) {
        DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();
        MC_CLASSaC colorTextureView2 = this.MC_FIELDDB;
        MC_CLASSWC colorTexture2 = this.MC_FIELD_A;
        int length2 = this.length;
        this.length = dynamicTexture.createInt(length2, colorTexture2, colorTextureView2);
      }
    } else if (ClientState.strict) {
      super.MC_METHODdL(width2, height2);
      if (this.MC_FIELD_A instanceof MC_CLASSdG) {
        ((MC_CLASSdG) this.MC_FIELD_A).MC_METHODeL();
        ((MC_CLASSeG) this.MC_FIELDDB).MC_METHODfL();
      }

      this.MC_FIELD_A =
          this.createMcWC(
              StringTable.STR_EMPTY4.readString(), MC_CLASSjF.MC_FIELDyF, width2, height2, 1);
      this.MC_FIELDDB = (MC_CLASSaC) DrawContextHelper.findObject(this.MC_FIELD_A);
      this.applyMcdF(MC_CLASSdF.MC_FIELDOE, true);
    } else {
      MC_CLASSKF.MC_METHODgL();
      int intValue = DrawContextHelper.getInt8();
      if (width2 > 0 && width2 <= intValue && height2 > 0 && height2 <= intValue) {
        this.MC_FIELD0D = width2;
        this.MC_FIELD$D = height2;
        if (this.enabled) {
          String text = StringTable.STR_DEPTH2.readString();
          MC_CLASSjF d32_FLOAT = MC_CLASSjF.MC_FIELDSE;
          this.MC_FIELDAB =
              (MC_CLASSWC)
                  DrawContextHelper.computeObject(text, 15, d32_FLOAT, width2, height2, 1, 1);
          this.MC_FIELDEB = (MC_CLASSaC) DrawContextHelper.findObject(this.MC_FIELDAB);
        }

        this.MC_FIELD_A =
            this.createMcWC(
                StringTable.STR_EMPTY4.readString(), MC_CLASSjF.MC_FIELDyF, width2, height2, 1);
        this.MC_FIELDDB = (MC_CLASSaC) DrawContextHelper.findObject(this.MC_FIELD_A);
        this.applyMcdF(MC_CLASSdF.MC_FIELDOE, true);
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

  private void applyMcdF(MC_CLASSdF filterMode, boolean flag) {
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
    this.MC_METHODhL(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    if (this.MC_FIELD_A == null) {
      return -1;
    } else if (!(this.MC_FIELD_A instanceof MC_CLASSdG)) {
      return -1;
    } else {
      MC_CLASSdG colorTexture2 = (MC_CLASSdG) this.MC_FIELD_A;
      return GlFramebufferPool26_1.createInt(
          BlockPosAccess.getObject6(), colorTexture2, this.MC_FIELDAB);
    }
  }

  @Override
  public void update() {
    this.MC_METHODiL();
    if (this.active && this.length > 0) {
      DynamicTexture.getDynamicTexture().setInt(this.length);
      this.length = 0;
    }
  }

  @Override
  public void MC_METHODiL() {
    super.MC_METHODiL();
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
    return this.MC_METHODuI();
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDAB != null) {
      double doubleValue = 1.0;
      MC_CLASSWC depthTexture2 = this.MC_FIELDAB;
      int size2 = this.size;
      MC_CLASSWC colorTexture2 = this.MC_FIELD_A;
      DrawContextHelper.updateObject(colorTexture2, size2, depthTexture2, doubleValue);
    } else {
      DrawContextHelper.updateObject(this.MC_FIELD_A, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSaG.MC_METHODjL(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {}

  public void setMcaC(MC_CLASSaC mcaC) {
    if (this.getCapacity() >= 0) {
      MC_CLASSwB mcwB =
          GlFramebufferPool26_1.createMcwB(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE);
      this.onUpdate();
      float width2 = this.MC_FIELD0D;
      float height2 = this.MC_FIELD$D;
      mcwB.MC_METHODXJ(0.0F, height2, 0.0F).MC_METHODYJ(0.0F, 0.0F).MC_METHODZJ(255, 255, 255, 255);
      mcwB.MC_METHODXJ(width2, height2, 0.0F)
          .MC_METHODYJ(1.0F, 0.0F)
          .MC_METHODZJ(255, 255, 255, 255);
      mcwB.MC_METHODXJ(width2, 0.0F, 0.0F).MC_METHODYJ(1.0F, 1.0F).MC_METHODZJ(255, 255, 255, 255);
      mcwB.MC_METHODXJ(0.0F, 0.0F, 0.0F).MC_METHODYJ(0.0F, 1.0F).MC_METHODZJ(255, 255, 255, 255);
      this.applyMchF(mcwB.MC_METHODkL(), mcaC);
    }
  }

  public void applyMcaC(
      MC_CLASSaC gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSwB mcwB =
          GlFramebufferPool26_1.createMcwB(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE);
      this.onUpdate();
      float width2 = this.MC_FIELD0D;
      float height2 = this.MC_FIELD$D;
      mcwB.MC_METHODXJ(0.0F, height2, 0.0F)
          .MC_METHODYJ(0.0F, 0.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(width2, height2, 0.0F)
          .MC_METHODYJ(1.0F, 0.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(width2, 0.0F, 0.0F)
          .MC_METHODYJ(1.0F, 1.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(0.0F, 0.0F, 0.0F)
          .MC_METHODYJ(0.0F, 1.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      this.applyMchF(mcwB.MC_METHODkL(), gpuTextureView);
    }
  }

  public void updateMcaC(
      MC_CLASSaC gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSwB mcwB =
          GlFramebufferPool26_1.createMcwB(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE);
      this.onUpdate();
      float width2 = this.MC_FIELD0D;
      float height2 = this.MC_FIELD$D;
      mcwB.MC_METHODXJ(0.0F, 0.0F, 0.0F)
          .MC_METHODYJ(0.0F, 0.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(0.0F, height2, 0.0F)
          .MC_METHODYJ(0.0F, 1.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(width2, height2, 0.0F)
          .MC_METHODYJ(1.0F, 1.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      mcwB.MC_METHODXJ(height2, 0.0F, 0.0F)
          .MC_METHODYJ(1.0F, 0.0F)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
      this.applyMchF(mcwB.MC_METHODkL(), gpuTextureView);
    }
  }

  public void applyMchF(MC_CLASShF meshData, MC_CLASSaC gpuTextureView) {
    MC_CLASSXC renderPipeline = (MC_CLASSXC) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSTF gpuBufferSlice =
          (MC_CLASSTF)
              DrawContextHelper.computeObject(
                  Vec3dAccess.getObject18(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSMF mcMF =
          GlFramebufferPool26_1.createMcMF(renderPipeline.MC_METHODbJ(0), meshData.MC_METHODcJ());
      MC_CLASSMF buffer;
      MC_CLASSUF indexType;
      if (meshData.MC_METHODlL() == null) {
        MC_CLASSQF sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKF.MC_METHODrI(meshData.MC_METHODdJ().MC_METHODmL()))
                .MC_METHODsI(meshData.MC_METHODdJ().MC_METHODeJ());
        indexType = sequentialBuffer.MC_METHOD4I();
      } else {
        buffer =
            GlFramebufferPool26_1.computeMcMF(
                renderPipeline.MC_METHODbJ(0), meshData.MC_METHODlL());
        indexType = meshData.MC_METHODdJ().MC_METHODnL();
      }

      if (this.active) {
        DynamicTexture.getDynamicTexture().execute();
      }
      {
        MC_CLASSRF renderPass =
            MC_CLASSKF.MC_METHODkI()
                .MC_METHODlI()
                .MC_METHODwI(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    Optional.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(renderPipeline));
          MC_CLASSKF.MC_METHODzI(renderPass);
          renderPass.MC_METHODiJ(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHOD3I(0, mcMF.MC_METHOD2I());
          if (this.active) {
            DrawContextHelper.updateObject(renderPass);
          } else {
            DrawContextHelper.updateObject(renderPass, StringTable.STR_SAMPLER0, this.MC_FIELDDB);
          }

          MC_CLASSfG scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSKF.MC_METHODoL()).MC_METHODpL()) {
            renderPass.MC_METHODjJ(
                scissorStateForRenderTypeDraws.MC_METHODqL(),
                scissorStateForRenderTypeDraws.MC_METHODrL(),
                scissorStateForRenderTypeDraws.MC_METHODsL(),
                scissorStateForRenderTypeDraws.MC_METHODtL());
          }

          renderPass.MC_METHOD5I(buffer, indexType);
          renderPass.MC_METHOD6I(meshData.MC_METHODdJ().MC_METHODeJ(), 1, 0, 0, 0);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD7I();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODlJ();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODlJ();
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
      MC_CLASSbG.MC_METHODZL(this.getCapacity());
    }
  }

  @Override
  public int getCapacity() {
    MC_CLASSWC colorTexture2;
    if ((colorTexture2 = this.MC_METHODuL()) == null) {
      return -1;
    } else if (colorTexture2 instanceof MC_CLASSdG) {
      return ((MC_CLASSdG) colorTexture2).MC_METHODvL();
    } else if (this.active) {
      return colorTexture2.MC_METHODmJ() ? -1 : this.length;
    } else {
      return colorTexture2.MC_METHODmJ() ? -1 : 1;
    }
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELD0D;
  }

  @Override
  public int getLength() {
    return this.MC_FIELD$D;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width2 = this.MC_FIELD0D;
      float height2 = this.MC_FIELD$D;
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
    return this.MC_METHODuL();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODwL();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODtI();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODvI();
  }

  public void setObject(Object object) {
    this.setMcaC((MC_CLASSaC) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcaC((MC_CLASSaC) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcaC((MC_CLASSaC) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
