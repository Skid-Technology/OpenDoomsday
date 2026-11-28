package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.mc.block.BlockPosAccess;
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
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer26_1 extends MC_CLASSRA implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSNB.MC_METHODaB(0, 255, 255, 255);

  public Framebuffer26_1(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag);
  }

  private MC_CLASS8A createMc8A(
      String text, MC_CLASSKB textureFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSOB.MC_METHODbB();
      int intValue3 = MC_CLASSOB.MC_METHODcB();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSOB.MC_METHODdB(intValue3);
      MC_CLASSOB.MC_METHODeB(3553, 33085, count2 - 1);
      MC_CLASSOB.MC_METHODeB(3553, 33082, 0);
      MC_CLASSOB.MC_METHODeB(3553, 33083, count2 - 1);
      if (textureFormat.MC_METHODfB()) {
        MC_CLASSOB.MC_METHODeB(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSOB.MC_METHODgB()) == 1285) {
        throw new MC_CLASSPB(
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
        return new FramebufferAdapter26_1(
            text, textureFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODhB(int width2, int height2) {
    if (ClientState.dirty) {
      super.MC_METHODhB(width2, height2);
    } else if (ClientState.strict) {
      super.MC_METHODhB(width2, height2);
      if (this.MC_FIELDlA instanceof MC_CLASSQB) {
        ((MC_CLASSQB) this.MC_FIELDlA).MC_METHODiB();
        ((MC_CLASSRB) this.MC_FIELDmA).MC_METHODjB();
      }

      this.MC_FIELDlA =
          this.createMc8A(
              StringTable.STR_EMPTY4.readString(), MC_CLASSKB.MC_FIELDnA, width2, height2, 1);
      this.MC_FIELDmA = (MC_CLASSbA) DrawContextHelper.findObject(this.MC_FIELDlA);
      this.applyA(A.MC_FIELDdA, true);
    } else {
      MC_CLASSoA.MC_METHODkB();
      int intValue = DrawContextHelper.getInt8();
      if (width2 > 0 && width2 <= intValue && height2 > 0 && height2 <= intValue) {
        this.MC_FIELDIA = width2;
        this.MC_FIELDJA = height2;
        if (this.enabled) {
          String text = StringTable.STR_DEPTH2.readString();
          MC_CLASSKB depth32 = MC_CLASSKB.MC_FIELDhA;
          this.MC_FIELDoA =
              (MC_CLASS8A)
                  DrawContextHelper.computeObject(text, 15, depth32, width2, height2, 1, 1);
          this.MC_FIELDpA = (MC_CLASSbA) DrawContextHelper.findObject(this.MC_FIELDoA);
        }

        this.MC_FIELDlA =
            this.createMc8A(
                StringTable.STR_EMPTY4.readString(), MC_CLASSKB.MC_FIELDnA, width2, height2, 1);
        this.MC_FIELDmA = (MC_CLASSbA) DrawContextHelper.findObject(this.MC_FIELDlA);
        this.applyA(A.MC_FIELDdA, true);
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

  private void applyA(A a, boolean flag) {
    if (this.MC_FIELDlA == null) {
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
    this.MC_METHODlB(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    if (this.MC_FIELDlA == null) {
      return -1;
    } else {
      return !(this.MC_FIELDlA instanceof MC_CLASSQB)
          ? -1
          : ((MC_CLASSQB) this.MC_FIELDlA)
              .MC_METHODmB((MC_CLASSSB) BlockPosAccess.getObject6(), this.MC_FIELDoA);
    }
  }

  @Override
  public void update() {
    this.MC_METHODnB();
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELDLA;
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDoA != null) {
      double doubleValue = 1.0;
      MC_CLASS8A depthTexture2 = this.MC_FIELDoA;
      int size2 = this.size;
      MC_CLASS8A colorTexture2 = this.MC_FIELDlA;
      DrawContextHelper.updateObject(colorTexture2, size2, depthTexture2, doubleValue);
    } else {
      DrawContextHelper.updateObject(this.MC_FIELDlA, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSNB.MC_METHODoB(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {}

  public void setMcbA(MC_CLASSbA mcbA) {
    if (this.getCapacity() >= 0) {
      MC_CLASSEB bufferBuilder =
          MC_CLASSBB.MC_METHODAB().MC_METHODBB(MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDgA);
      MC_CLASSOB.MC_METHODdB(this.getCapacity());
      float width2 = this.MC_FIELDIA;
      float height2 = this.MC_FIELDJA;
      bufferBuilder
          .MC_METHODCB(0.0F, height2, 0.0F)
          .MC_METHODDB(0.0F, 0.0F)
          .MC_METHODEB(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODCB(width2, height2, 0.0F)
          .MC_METHODDB(1.0F, 0.0F)
          .MC_METHODEB(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODCB(width2, 0.0F, 0.0F)
          .MC_METHODDB(1.0F, 1.0F)
          .MC_METHODEB(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODCB(0.0F, 0.0F, 0.0F)
          .MC_METHODDB(0.0F, 1.0F)
          .MC_METHODEB(255, 255, 255, 255);
      this.applyMcGB(bufferBuilder.MC_METHODpB(), mcbA);
    }
  }

  public void applyMcbA(
      MC_CLASSbA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSEB bufferBuilder =
          MC_CLASSBB.MC_METHODAB().MC_METHODBB(MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDgA);
      MC_CLASSOB.MC_METHODdB(this.getCapacity());
      float width2 = this.MC_FIELDIA;
      float height2 = this.MC_FIELDJA;
      bufferBuilder
          .MC_METHODCB(0.0F, height2, 0.0F)
          .MC_METHODDB(0.0F, 0.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(width2, height2, 0.0F)
          .MC_METHODDB(1.0F, 0.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(width2, 0.0F, 0.0F)
          .MC_METHODDB(1.0F, 1.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(0.0F, 0.0F, 0.0F)
          .MC_METHODDB(0.0F, 1.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      this.applyMcGB(bufferBuilder.MC_METHODpB(), gpuTextureView);
    }
  }

  public void updateMcbA(
      MC_CLASSbA gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSEB bufferBuilder =
          MC_CLASSBB.MC_METHODAB().MC_METHODBB(MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDgA);
      MC_CLASSOB.MC_METHODdB(this.getCapacity());
      float width2 = this.MC_FIELDIA;
      float height2 = this.MC_FIELDJA;
      bufferBuilder
          .MC_METHODCB(0.0F, 0.0F, 0.0F)
          .MC_METHODDB(0.0F, 0.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(0.0F, height2, 0.0F)
          .MC_METHODDB(0.0F, 1.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(width2, height2, 0.0F)
          .MC_METHODDB(1.0F, 1.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODCB(height2, 0.0F, 0.0F)
          .MC_METHODDB(1.0F, 0.0F)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
      this.applyMcGB(bufferBuilder.MC_METHODpB(), gpuTextureView);
    }
  }

  public void applyMcGB(MC_CLASSGB meshData, MC_CLASSbA gpuTextureView) {
    MC_CLASSwA renderPipeline = (MC_CLASSwA) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSJB gpuBufferSlice =
          (MC_CLASSJB)
              DrawContextHelper.computeObject(
                  MC_CLASSoA.MC_METHODdA(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSqA gpuBuffer = renderPipeline.MC_METHODGB().MC_METHODIB(meshData.MC_METHODHB());
      MC_CLASSqA buffer;
      MC_CLASSxA indexType;
      if (meshData.MC_METHODqB() == null) {
        MC_CLASSuA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSoA.MC_METHODeA(meshData.MC_METHODJB().MC_METHODrB()))
                .MC_METHODfA(meshData.MC_METHODJB().MC_METHODKB());
        indexType = sequentialBuffer.MC_METHODmA();
      } else {
        buffer = renderPipeline.MC_METHODGB().MC_METHODsB(meshData.MC_METHODqB());
        indexType = meshData.MC_METHODJB().MC_METHODtB();
      }
      {
        MC_CLASSvA renderPass =
            MC_CLASSoA.MC_METHODWA()
                .MC_METHODXA()
                .MC_METHODhA(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    OptionalInt.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODiA(renderPipeline);
          MC_CLASSoA.MC_METHODjA(renderPass);
          renderPass.MC_METHODOB(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHODlA(0, gpuBuffer);
          MC_CLASSTB scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSoA.MC_METHODuB()).MC_METHODvB()) {
            renderPass.MC_METHODPB(
                scissorStateForRenderTypeDraws.MC_METHODwB(),
                scissorStateForRenderTypeDraws.MC_METHODxB(),
                scissorStateForRenderTypeDraws.MC_METHODyB(),
                scissorStateForRenderTypeDraws.MC_METHODzB());
          }

          renderPass.MC_METHODnA(buffer, indexType);
          renderPass.MC_METHODoA(0, 0, meshData.MC_METHODJB().MC_METHODKB(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODpA();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODRB();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODRB();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public int getCapacity() {
    MC_CLASS8A colorTexture2;
    if ((colorTexture2 = this.MC_METHOD1B()) == null) {
      return -1;
    } else if (colorTexture2 instanceof MC_CLASSQB) {
      return ((MC_CLASSQB) colorTexture2).MC_METHOD2B();
    } else {
      return colorTexture2.MC_METHODSB() ? -1 : 1;
    }
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELDIA;
  }

  @Override
  public int getLength() {
    return this.MC_FIELDJA;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width2 = this.MC_FIELDIA;
      float height2 = this.MC_FIELDJA;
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
    return this.MC_METHOD1B();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHOD3B();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODIA();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODgA();
  }

  public void setObject(Object object) {
    this.setMcbA((MC_CLASSbA) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcbA((MC_CLASSbA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcbA((MC_CLASSbA) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
