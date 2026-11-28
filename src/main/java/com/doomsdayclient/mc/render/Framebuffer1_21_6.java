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
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer1_21_6 extends MC_CLASSNB implements ModernFramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSaB.MC_METHOD5B(0, 255, 255, 255);

  public Framebuffer1_21_6(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag);
  }

  private MC_CLASS5A createMc5A(
      String text, MC_CLASSbB textureFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSRB.MC_METHOD6B();
      int intValue3 = MC_CLASSRB.MC_METHODbB();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSRB.MC_METHODcB(intValue3);
      MC_CLASSRB.MC_METHODaB(3553, 33085, count2 - 1);
      MC_CLASSRB.MC_METHODaB(3553, 33082, 0);
      MC_CLASSRB.MC_METHODaB(3553, 33083, count2 - 1);
      if (textureFormat.MC_METHOD7B()) {
        MC_CLASSRB.MC_METHODaB(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSRB.MC_METHOD8B()) == 1285) {
        throw new MC_CLASScB(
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
        return new FramebufferAdapter1_21_6(
            text, textureFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHOD9B(int width, int height) {
    if (ClientState.strict) {
      super.MC_METHOD9B(width, height);
      if (this.MC_FIELDpB instanceof MC_CLASS6A) {
        ((MC_CLASS6A) this.MC_FIELDpB).MC_METHOD0B();
        ((MC_CLASSdB) this.MC_FIELDqB).MC_METHOD$B();
      }

      this.MC_FIELDpB =
          this.createMc5A(
              StringTable.STR_EMPTY4.readString(), MC_CLASSbB.MC_FIELDrB, width, height, 1);
      this.MC_FIELDqB = MC_CLASSSB.MC_METHOD_B().MC_METHODAC(this.MC_FIELDpB);
      this.MC_FIELDpB.MC_METHODBC(MC_CLASSfB.MC_FIELDsB);
      this.MC_METHODCC(MC_CLASSgB.MC_FIELDtB, true);
    } else {
      MC_CLASSSB.MC_METHODDC();
      int maxTextureSize = MC_CLASSSB.MC_METHOD_B().MC_METHODEC();
      if (width > 0 && width <= maxTextureSize && height > 0 && height <= maxTextureSize) {
        this.MC_FIELDuB = width;
        this.MC_FIELDvB = height;
        if (this.enabled) {
          this.MC_FIELDyB =
              MC_CLASSSB
                  .MC_METHOD_B()
                  .MC_METHODFC(
                      new ProtectedStringBuilder()
                          .appendString(this.MC_FIELDwB)
                          .appendProtectedCharSeque(StringTable.STR_DEPTH)
                          .readString(),
                      15,
                      MC_CLASSbB.MC_FIELDxB,
                      width,
                      height,
                      1,
                      1);
          this.MC_FIELDzB = MC_CLASSSB.MC_METHOD_B().MC_METHODAC(this.MC_FIELDyB);
          this.MC_FIELDyB.MC_METHODGC(MC_CLASSgB.MC_FIELDtB, false);
          this.MC_FIELDyB.MC_METHODBC(MC_CLASSfB.MC_FIELDsB);
        }

        this.MC_FIELDpB =
            this.createMc5A(
                StringTable.STR_EMPTY4.readString(), MC_CLASSbB.MC_FIELDrB, width, height, 1);
        this.MC_FIELDqB = MC_CLASSSB.MC_METHOD_B().MC_METHODAC(this.MC_FIELDpB);
        this.MC_FIELDpB.MC_METHODBC(MC_CLASSfB.MC_FIELDsB);
        this.MC_METHODCC(MC_CLASSgB.MC_FIELDtB, true);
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

  private void MC_METHODCC(MC_CLASSgB filterMode, boolean flag) {
    if (this.MC_FIELDpB == null) {
      throw new ClientIllegalStateException(StringTable.STR_CAN_T_CHANGE_FILTER_MODE_COLOR_TEX);
    } else {
      if (flag || filterMode != this.MC_FIELD1B) {
        this.MC_FIELD1B = filterMode;
        this.MC_FIELDpB.MC_METHODGC(filterMode, false);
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
    this.MC_METHODHC(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    return ((MC_CLASS6A) this.MC_FIELDpB)
        .MC_METHODJC(((MC_CLASShB) MC_CLASSSB.MC_METHOD_B()).MC_METHODIC(), this.MC_FIELDyB);
  }

  @Override
  public void update() {
    this.MC_METHODKC();
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELD2B;
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDyB != null) {
      MC_CLASSSB
          .MC_METHOD_B()
          .MC_METHODLC()
          .MC_METHODMC(this.MC_FIELDpB, this.size, this.MC_FIELDyB, 1.0);
    } else {
      MC_CLASSSB.MC_METHOD_B().MC_METHODLC().MC_METHODNC(this.MC_FIELDpB, this.size);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSaB.MC_METHODOC(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {
    if (intValue == 9728) {
      this.MC_METHODPC(MC_CLASSgB.MC_FIELDtB);
    } else {
      this.MC_METHODPC(MC_CLASSgB.MC_FIELD3B);
    }
  }

  public void setMcOB(MC_CLASSOB mcOB) {
    if (this.getCapacity() >= 0) {
      MC_CLASSoB bufferBuilder =
          MC_CLASSkB.MC_METHODQC().MC_METHODRC(MC_CLASSlB.MC_FIELD4B, MC_CLASSnB.MC_FIELD5B);
      MC_CLASSRB.MC_METHODcB(this.getCapacity());
      float width = this.MC_FIELDuB;
      float height = this.MC_FIELDvB;
      bufferBuilder
          .MC_METHODSC(0.0F, height, 0.0F)
          .MC_METHODTC(0.0F, 0.0F)
          .MC_METHODUC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODSC(width, height, 0.0F)
          .MC_METHODTC(1.0F, 0.0F)
          .MC_METHODUC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODSC(width, 0.0F, 0.0F)
          .MC_METHODTC(1.0F, 1.0F)
          .MC_METHODUC(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODSC(0.0F, 0.0F, 0.0F)
          .MC_METHODTC(0.0F, 1.0F)
          .MC_METHODUC(255, 255, 255, 255);
      this.applyMcpB(bufferBuilder.MC_METHODVC(), mcOB);
    }
  }

  public void applyMcOB(
      MC_CLASSOB gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSoB bufferBuilder =
          MC_CLASSkB.MC_METHODQC().MC_METHODRC(MC_CLASSlB.MC_FIELD4B, MC_CLASSnB.MC_FIELD5B);
      MC_CLASSRB.MC_METHODcB(this.getCapacity());
      float width = this.MC_FIELDuB;
      float height = this.MC_FIELDvB;
      bufferBuilder
          .MC_METHODSC(0.0F, height, 0.0F)
          .MC_METHODTC(0.0F, 0.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(width, height, 0.0F)
          .MC_METHODTC(1.0F, 0.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(width, 0.0F, 0.0F)
          .MC_METHODTC(1.0F, 1.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(0.0F, 0.0F, 0.0F)
          .MC_METHODTC(0.0F, 1.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      this.applyMcpB(bufferBuilder.MC_METHODVC(), gpuTextureView);
    }
  }

  public void updateMcOB(
      MC_CLASSOB gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSoB bufferBuilder =
          MC_CLASSkB.MC_METHODQC().MC_METHODRC(MC_CLASSlB.MC_FIELD4B, MC_CLASSnB.MC_FIELD5B);
      MC_CLASSRB.MC_METHODcB(this.getCapacity());
      float width = this.MC_FIELDuB;
      float height = this.MC_FIELDvB;
      bufferBuilder
          .MC_METHODSC(0.0F, 0.0F, 0.0F)
          .MC_METHODTC(0.0F, 0.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(0.0F, height, 0.0F)
          .MC_METHODTC(0.0F, 1.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(width, height, 0.0F)
          .MC_METHODTC(1.0F, 1.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODSC(height, 0.0F, 0.0F)
          .MC_METHODTC(1.0F, 0.0F)
          .MC_METHODUC(intValue, intValue2, intValue3, intValue4);
      this.applyMcpB(bufferBuilder.MC_METHODVC(), gpuTextureView);
    }
  }

  public void applyMcpB(MC_CLASSpB meshData, MC_CLASSOB gpuTextureView) {
    MC_CLASSqB renderPipeline = (MC_CLASSqB) PoseStackProvider.getObject8();

    try {
      Vector3f vector3f = new Vector3f();
      MC_CLASSIB gpuBufferSlice =
          MC_CLASSSB.MC_METHODsB()
              .MC_METHODtB(
                  MC_CLASSSB.MC_METHODWC(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  MC_CLASSSB.MC_METHODXC(),
                  MC_CLASSSB.MC_METHODYC());
      MC_CLASSTB gpuBuffer = renderPipeline.MC_METHODZC().MC_METHODbC(meshData.MC_METHODaC());
      MC_CLASSTB buffer;
      MC_CLASStB indexType;
      if (meshData.MC_METHODcC() == null) {
        MC_CLASSsB sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSSB.MC_METHODfC(meshData.MC_METHODdC().MC_METHODeC()))
                .MC_METHODhC(meshData.MC_METHODdC().MC_METHODgC());
        indexType = sequentialBuffer.MC_METHODiC();
      } else {
        buffer = renderPipeline.MC_METHODZC().MC_METHODjC(meshData.MC_METHODcC());
        indexType = meshData.MC_METHODdC().MC_METHODkC();
      }
      {
        MC_CLASSuB renderPass =
            MC_CLASSSB
                .MC_METHOD_B()
                .MC_METHODLC()
                .MC_METHODlC(
                    UnsafeMemory.directBufferUtil,
                    gpuTextureView,
                    OptionalInt.empty(),
                    null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODmC(renderPipeline);
          MC_CLASSSB.MC_METHODnC(renderPass);
          renderPass.MC_METHODoC(StringTable.STR_DYNAMICTRANSFORMS.readString(), gpuBufferSlice);
          renderPass.MC_METHODpC(0, gpuBuffer);
          MC_CLASSvB scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSSB.MC_METHODqC()).MC_METHODrC()) {
            renderPass.MC_METHODwC(
                scissorStateForRenderTypeDraws.MC_METHODsC(),
                scissorStateForRenderTypeDraws.MC_METHODtC(),
                scissorStateForRenderTypeDraws.MC_METHODuC(),
                scissorStateForRenderTypeDraws.MC_METHODvC());
          }

          renderPass.MC_METHODxC(buffer, indexType);
          renderPass.MC_METHODyC(0, 0, meshData.MC_METHODdC().MC_METHODgC(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODzC();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHOD1C();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHOD1C();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public int getCapacity() {
    return this.MC_METHODMB() == null ? -1 : ((MC_CLASS6A) this.MC_METHODMB()).MC_METHODsA();
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public int getSize() {
    return this.MC_FIELDuB;
  }

  @Override
  public int getLength() {
    return this.MC_FIELDvB;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width = this.MC_FIELDuB;
      float height = this.MC_FIELDvB;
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
    return this.MC_METHODMB();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODOB();
  }

  @Override
  public Object createObject() {
    return this.MC_METHODPB();
  }

  @Override
  public Object computeObject() {
    return this.MC_METHODQB();
  }

  public void setObject(Object object) {
    this.setMcOB((MC_CLASSOB) object);
  }

  @Override
  public void applyObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcOB((MC_CLASSOB) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTextureView, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcOB((MC_CLASSOB) gpuTextureView, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
