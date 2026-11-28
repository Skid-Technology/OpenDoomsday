package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStack1_21_5;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSnA;
import org.lwjgl.opengl.GL11C;

public class Framebuffer1_21_5 extends MC_CLASSNA
    implements ModernFramebufferTarget, FramebufferTarget {
  public int index;
  public boolean enabled;
  public float[] floats;
  public int count;
  public int size = MC_CLASSjA.MC_METHODWB(0, 255, 255, 255);

  public Framebuffer1_21_5(boolean flag) {
    super(StringTable.STR_EMPTY4.readString(), flag);
  }

  private MC_CLASSQA createMcQA(
      String text, MC_CLASSWA textureFormat, int intValue, int intValue2, int count2) {
    if (count2 <= 0) {
      throw new ClientIllegalArgumentException(StringTable.STR_MIPLEVELS_MUST_BE_AT_LEAST_1);
    } else {
      MC_CLASSaA.MC_METHODXB();
      int intValue3 = MC_CLASSaA.MC_METHODYB();
      if (text == null) {
        text = String.valueOf(intValue3);
      }

      MC_CLASSaA.MC_METHODFB(intValue3);
      MC_CLASSaA.MC_METHODZB(3553, 33085, count2 - 1);
      MC_CLASSaA.MC_METHODZB(3553, 33082, 0);
      MC_CLASSaA.MC_METHODZB(3553, 33083, count2 - 1);
      if (textureFormat.MC_METHODaB()) {
        MC_CLASSaA.MC_METHODZB(3553, 34892, 0);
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
      if ((intValue4 = MC_CLASSaA.MC_METHODbB()) == 1285) {
        throw new MC_CLASSkA(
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
        return new FramebufferAdapter1_21_5(
            text, textureFormat, intValue, intValue2, count2, intValue3);
      }
    }
  }

  @Override
  public void MC_METHODcB(int viewWidth, int viewHeight) {
    if (ClientState.strict) {
      super.MC_METHODcB(viewWidth, viewHeight);
      if (this.MC_FIELDMA instanceof MC_CLASSVA) {
        ((MC_CLASSVA) this.MC_FIELDMA).MC_METHODuA();
      }

      this.MC_FIELDMA =
          this.createMcQA(
              StringTable.STR_EMPTY4.readString(), MC_CLASSWA.MC_FIELDJA, viewWidth, viewHeight, 1);
      this.MC_FIELDMA.MC_METHODdB(MC_CLASSXA.MC_FIELDNA);
      this.MC_METHODeB(MC_CLASSYA.MC_FIELDOA, true);
    } else {
      MC_CLASSKA.MC_METHODfB();
      int maxTextureSize = MC_CLASSKA.MC_METHODRA().MC_METHODgB();
      if (viewWidth > 0
          && viewWidth <= maxTextureSize
          && viewHeight > 0
          && viewHeight <= maxTextureSize) {
        this.MC_FIELDPA = viewWidth;
        this.MC_FIELDQA = viewHeight;
        this.MC_FIELDRA = viewWidth;
        this.MC_FIELDSA = viewHeight;
        if (this.enabled) {
          this.MC_FIELDVA =
              MC_CLASSKA
                  .MC_METHODRA()
                  .MC_METHODhB(
                      new ProtectedStringBuilder()
                          .appendString(this.MC_FIELDTA)
                          .appendProtectedCharSeque(StringTable.STR_DEPTH)
                          .readString(),
                      MC_CLASSWA.MC_FIELDUA,
                      viewWidth,
                      viewHeight,
                      1);
          this.MC_FIELDVA.MC_METHODiB(MC_CLASSYA.MC_FIELDOA, false);
          this.MC_FIELDVA.MC_METHODdB(MC_CLASSXA.MC_FIELDNA);
        }

        this.MC_FIELDMA =
            this.createMcQA(
                StringTable.STR_EMPTY4.readString(),
                MC_CLASSWA.MC_FIELDJA,
                viewWidth,
                viewHeight,
                1);
        this.MC_FIELDMA.MC_METHODdB(MC_CLASSXA.MC_FIELDNA);
        this.MC_METHODeB(MC_CLASSYA.MC_FIELDOA, true);
      } else {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_WINDOW)
                .appendInt(viewWidth)
                .appendProtectedCharSeque(StringTable.STR_X2)
                .appendInt(viewHeight)
                .appendProtectedCharSeque(StringTable.STR_SIZE_OUT_OF_BOUNDS_MAX_SIZE)
                .appendInt(maxTextureSize)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_29));
      }
    }
  }

  private void MC_METHODeB(MC_CLASSYA filterMode, boolean flag) {
    if (this.MC_FIELDMA == null) {
      throw new ClientIllegalStateException(StringTable.STR_CAN_T_CHANGE_FILTER_MODE_COLOR_TEX);
    } else {
      if (flag || filterMode != this.MC_FIELDWA) {
        this.MC_FIELDWA = filterMode;
        this.MC_FIELDMA.MC_METHODiB(filterMode, false);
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
    this.MC_METHODjB(intValue, intValue2);
  }

  @Override
  public int readInt() {
    return this.index;
  }

  @Override
  public int getInt() {
    return ((MC_CLASSVA) this.MC_FIELDMA)
        .MC_METHODlB(((MC_CLASSlA) MC_CLASSKA.MC_METHODRA()).MC_METHODkB(), this.MC_FIELDVA);
  }

  @Override
  public void update() {
    this.MC_METHODmB();
  }

  @Override
  public void execute() {
    this.tick();
  }

  @Override
  public void tick() {
    if (this.enabled && this.MC_FIELDVA != null) {
      MC_CLASSKA
          .MC_METHODRA()
          .MC_METHODSA()
          .MC_METHODnB(this.MC_FIELDMA, this.size, this.MC_FIELDVA, 1.0);
    } else {
      if (this.MC_FIELDMA != null) {
        MC_CLASSKA.MC_METHODRA().MC_METHODSA().MC_METHODoB(this.MC_FIELDMA, this.size);
      }
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.size = MC_CLASSjA.MC_METHODpB(floatValue4, floatValue, floatValue2, floatValue3);
  }

  public void setInt(int intValue) {
    if (intValue == 9728) {
      this.MC_METHODqB(MC_CLASSYA.MC_FIELDOA);
    } else {
      this.MC_METHODqB(MC_CLASSYA.MC_FIELDXA);
    }
  }

  public void setMcQA(MC_CLASSQA mcQA) {
    if (this.getCapacity() >= 0) {
      MC_CLASSBA bufferBuilder =
          MC_CLASSnA.MC_METHODrB().MC_METHODsB(MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA);
      DrawContextHelper.updateInt(0, this.getCapacity());
      float width = this.MC_FIELDRA;
      float height = this.MC_FIELDSA;
      bufferBuilder
          .MC_METHODhA(0.0F, height, 0.0F)
          .MC_METHODkA(0.0F, 0.0F)
          .MC_METHODiA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODhA(width, height, 0.0F)
          .MC_METHODkA(1.0F, 0.0F)
          .MC_METHODiA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODhA(width, 0.0F, 0.0F)
          .MC_METHODkA(1.0F, 1.0F)
          .MC_METHODiA(255, 255, 255, 255);
      bufferBuilder
          .MC_METHODhA(0.0F, 0.0F, 0.0F)
          .MC_METHODkA(0.0F, 1.0F)
          .MC_METHODiA(255, 255, 255, 255);
      this.applyMcCA(bufferBuilder.MC_METHODCA(), mcQA);
    }
  }

  public void applyMcQA(
      MC_CLASSQA gpuTexture, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSBA bufferBuilder =
          MC_CLASSnA.MC_METHODrB().MC_METHODsB(MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA);
      DrawContextHelper.updateInt(0, this.getCapacity());
      float width = this.MC_FIELDRA;
      float height = this.MC_FIELDSA;
      bufferBuilder
          .MC_METHODhA(0.0F, height, 0.0F)
          .MC_METHODkA(0.0F, 0.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(width, height, 0.0F)
          .MC_METHODkA(1.0F, 0.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(width, 0.0F, 0.0F)
          .MC_METHODkA(1.0F, 1.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(0.0F, 0.0F, 0.0F)
          .MC_METHODkA(0.0F, 1.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      this.applyMcCA(bufferBuilder.MC_METHODCA(), gpuTexture);
    }
  }

  public void updateMcQA(
      MC_CLASSQA gpuTexture, int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getCapacity() >= 0) {
      MC_CLASSBA bufferBuilder =
          MC_CLASSnA.MC_METHODrB().MC_METHODsB(MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA);
      DrawContextHelper.updateInt(0, this.getCapacity());
      float width = this.MC_FIELDRA;
      float height = this.MC_FIELDSA;
      bufferBuilder
          .MC_METHODhA(0.0F, 0.0F, 0.0F)
          .MC_METHODkA(0.0F, 0.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(0.0F, height, 0.0F)
          .MC_METHODkA(0.0F, 1.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(width, height, 0.0F)
          .MC_METHODkA(1.0F, 1.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      bufferBuilder
          .MC_METHODhA(height, 0.0F, 0.0F)
          .MC_METHODkA(1.0F, 0.0F)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
      this.applyMcCA(bufferBuilder.MC_METHODCA(), gpuTexture);
    }
  }

  public void applyMcCA(MC_CLASSCA meshData, MC_CLASSQA gpuTexture) {
    MC_CLASSDA renderPipeline = PoseStack1_21_5.MC_DA;

    try {
      MC_CLASSHA gpuBuffer = renderPipeline.MC_METHODDA().MC_METHODFA(meshData.MC_METHODEA());
      MC_CLASSHA buffer;
      MC_CLASSLA indexType;
      if (meshData.MC_METHODGA() == null) {
        MC_CLASSJA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKA.MC_METHODJA(meshData.MC_METHODHA().MC_METHODIA()))
                .MC_METHODLA(meshData.MC_METHODHA().MC_METHODKA());
        indexType = sequentialBuffer.MC_METHODMA();
      } else {
        buffer = renderPipeline.MC_METHODDA().MC_METHODNA(meshData.MC_METHODGA());
        indexType = meshData.MC_METHODHA().MC_METHODOA();
      }
      {
        MC_CLASSRA renderPass =
            MC_CLASSKA
                .MC_METHODRA()
                .MC_METHODSA()
                .MC_METHODVA(gpuTexture, OptionalInt.empty(), null, OptionalDouble.empty());

        try {
          renderPass.MC_METHODWA(renderPipeline);
          renderPass.MC_METHODXA(0, gpuBuffer);
          if (MC_CLASSKA.MC_FIELDIA.MC_METHODYA()) {
            renderPass.MC_METHODZA(MC_CLASSKA.MC_FIELDIA);
          }

          MC_CLASSQA shaderTexture;
          if ((shaderTexture = MC_CLASSKA.MC_METHODaA(0)) != null) {
            renderPass.MC_METHODbA(StringTable.STR_SAMPLER0.readString(), shaderTexture);
          }

          renderPass.MC_METHODcA(buffer, indexType);
          renderPass.MC_METHODdA(0, meshData.MC_METHODHA().MC_METHODKA());
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODeA();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODfA();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODfA();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public int getCapacity() {
    return this.MC_METHODTA() == null ? -1 : ((MC_CLASSVA) this.MC_METHODTA()).MC_METHODtB();
  }

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public boolean isValid() {
    return this.MC_FIELDHA;
  }

  @Override
  public int getSize() {
    return this.MC_FIELDRA;
  }

  @Override
  public int getLength() {
    return this.MC_FIELDSA;
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float width = this.MC_FIELDRA;
      float height = this.MC_FIELDSA;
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
    return this.MC_METHODTA();
  }

  @Override
  public Object buildObject() {
    return this.MC_METHODUA();
  }

  @Override
  public Object createObject() {
    return null;
  }

  @Override
  public Object computeObject() {
    return null;
  }

  public void setObject(Object object) {
    this.setMcQA((MC_CLASSQA) object);
  }

  @Override
  public void applyObject(
      Object gpuTexture, int intValue, int intValue2, int intValue3, int intValue4) {
    this.applyMcQA((MC_CLASSQA) gpuTexture, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateObject(
      Object gpuTexture, int intValue, int intValue2, int intValue3, int intValue4) {
    this.updateMcQA((MC_CLASSQA) gpuTexture, intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return this;
  }
}
