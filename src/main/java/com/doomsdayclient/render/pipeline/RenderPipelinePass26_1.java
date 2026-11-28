package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTB;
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

public class RenderPipelinePass26_1 extends RenderPipelinePass {
  public final MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  private MC_CLASS6B mc6B = (MC_CLASS6B) this.getObject();
  private MC_CLASS6B mc6B2 = (MC_CLASS6B) this.readObject();
  private MC_CLASSEB mcEB;
  private MC_CLASSEB mcEB2;
  public MC_CLASSGB mcGB;
  public MC_CLASSGB mcGB2;
  private MC_CLASSwA mcwA = (MC_CLASSwA) PoseStackProvider.getObject6();
  private MC_CLASSwA mcwA2 = (MC_CLASSwA) PoseStackProvider.getObject7();
  private boolean initialized;

  @Override
  public Object getObject() {
    if (this.mc6B == null) {
      this.mc6B = new MC_CLASS6B(32768);
    }

    return this.mc6B;
  }

  @Override
  public Object readObject() {
    if (this.mc6B2 == null) {
      this.mc6B2 = new MC_CLASS6B(32768);
    }

    return this.mc6B2;
  }

  public RenderPipelinePass26_1(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mc6B.MC_METHODED();
    this.mc6B2.MC_METHODED();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcEB = new MC_CLASSEB(this.mc6B, MC_CLASStA.MC_FIELDAB, MC_CLASSDB.MC_FIELDzA);
      this.mcEB2 = new MC_CLASSEB(this.mc6B2, MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDzA);
      this.mcwA = (MC_CLASSwA) PoseStackProvider.getObject5();
      this.mcwA2 = (MC_CLASSwA) PoseStackProvider.getObject9();
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6
        || super.vertexAttributeModes == VertexAttributeMode.VALUES5) {
      this.mcEB = new MC_CLASSEB(this.mc6B, MC_CLASStA.MC_FIELDAB, MC_CLASSDB.MC_FIELDgA);
      this.mcEB2 = new MC_CLASSEB(this.mc6B2, MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDgA);
      this.mcwA = (MC_CLASSwA) PoseStackProvider.getObject8();
      this.mcwA2 = (MC_CLASSwA) PoseStackProvider.getObject7();
    } else {
      this.mcwA = (MC_CLASSwA) PoseStackProvider.getObject6();
      this.mcwA2 = (MC_CLASSwA) PoseStackProvider.getObject7();
      if (super.packetReadBuffer.enabled) {
        this.mcEB = new MC_CLASSEB(this.mc6B, MC_CLASStA.MC_FIELD3A, MC_CLASSDB.MC_FIELDyA);
      } else {
        this.mcEB = new MC_CLASSEB(this.mc6B, MC_CLASStA.MC_FIELDAB, MC_CLASSDB.MC_FIELDBB);
      }

      this.mcEB2 = new MC_CLASSEB(this.mc6B2, MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDyA);
    }

    this.initialized = true;
  }

  @Override
  public void tick() {
    this.initialized = false;
    this.reset4();
    this.mcEB = null;
    this.mcEB2 = null;
    this.mc6B2.MC_METHODED();
    this.mc6B.MC_METHODED();
    this.mc6B2.MC_METHODFD();
    this.mc6B.MC_METHODFD();
  }

  private void reset4() {
    if (this.mcGB != null) {
      this.mcGB.MC_METHODRB();
      this.mcGB = null;
    }

    if (this.mcGB2 != null) {
      this.mcGB2.MC_METHODRB();
      this.mcGB2 = null;
    }
  }

  @Override
  public void update() {
    if (this.initialized) {
      this.initialized = false;
      this.mcGB = this.mcEB.MC_METHODpB();
      this.mcGB2 = this.mcEB2.MC_METHODpB();
    }
  }

  @Override
  public void refresh() {
    if (this.initialized) {
      this.update();
    }

    if (this.mcGB != null) {
      MC_CLASSGB mcGB3 = this.mcGB;
      this.mcGB = null;
      this.applyMcGB(mcGB3, this.mcwA2);
    }

    if (this.mcGB2 != null) {
      MC_CLASSGB mcGB22 = this.mcGB2;
      this.mcGB2 = null;
      this.applyMcGB(mcGB22, this.mcwA);
    }
  }

  public void applyMcGB(MC_CLASSGB meshData, MC_CLASSwA renderPipeline) {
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

      MC_CLASSRA mainRenderTarget = this.mcMA.MC_METHODJA();
      Throwable exception = null;

      {
        MC_CLASSvA renderPass =
            MC_CLASSoA.MC_METHODWA()
                .MC_METHODXA()
                .MC_METHODhA(
                    UnsafeMemory.directBufferUtil,
                    mainRenderTarget.MC_METHODIA(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELDLA ? mainRenderTarget.MC_METHODgA() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODiA(renderPipeline);
          MC_CLASSTB scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSoA.MC_METHODuB()).MC_METHODvB()) {
            renderPass.MC_METHODPB(
                scissorStateForRenderTypeDraws.MC_METHODwB(),
                scissorStateForRenderTypeDraws.MC_METHODxB(),
                scissorStateForRenderTypeDraws.MC_METHODyB(),
                scissorStateForRenderTypeDraws.MC_METHODzB());
          }

          MC_CLASSoA.MC_METHODjA(renderPass);
          renderPass.MC_METHODOB("DynamicTransforms", gpuBufferSlice);
          renderPass.MC_METHODlA(0, gpuBuffer);
          renderPass.MC_METHODnA(buffer, indexType);
          renderPass.MC_METHODoA(0, 0, meshData.MC_METHODJB().MC_METHODKB(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODpA();
          }
        }
      }
    } catch (Throwable exception2) {
      if (meshData != null) {
        try {
          meshData.MC_METHODRB();
        } catch (Throwable exception3) {
          exception2.addSuppressed(exception3);
        }
      }

      throw exception2;
    }

    if (meshData != null) {
      meshData.MC_METHODRB();
    }
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    if (super.packetReadBuffer.enabled) {
      this.updateFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          packedColorUtil,
          packedColorUtil2);
    } else {
      float difference = floatValue4 - floatValue;
      float difference2 = floatValue5 - floatValue2;
      float difference3 = floatValue6 - floatValue3;
      float floatValue7 =
          MC_CLASS7B.MC_METHODGD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODHD(difference, difference2, difference3);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODHD(difference, difference2, difference3);
    }
  }

  private final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    if (super.packetReadBuffer.enabled) {
      this.processFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          packedColorUtil);
    } else {
      int intValue = packedColorUtil.kind & 255;
      int intValue2 = packedColorUtil.tag & 255;
      int intValue3 = packedColorUtil.opcode & 255;
      int intValue4 = packedColorUtil.flags & 255;
      float difference = floatValue4 - floatValue;
      float difference2 = floatValue5 - floatValue2;
      float difference3 = floatValue6 - floatValue3;
      float floatValue7 =
          MC_CLASS7B.MC_METHODGD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(difference, difference2, difference3);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(difference, difference2, difference3);
    }
  }

  private final void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    if (super.packetReadBuffer.enabled) {
      this.updateFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          colorSetting,
          colorSetting2);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      int count3 = colorSetting2.getCount();
      int size3 = colorSetting2.getSize();
      int length3 = colorSetting2.getLength();
      int index3 = colorSetting2.getIndex();
      float difference = floatValue4 - floatValue;
      float difference2 = floatValue5 - floatValue2;
      float difference3 = floatValue6 - floatValue3;
      float floatValue7 =
          MC_CLASS7B.MC_METHODGD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(difference, difference2, difference3);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(count3, size3, length3, index3)
          .MC_METHODHD(difference, difference2, difference3);
    }
  }

  private final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    int count3 = colorSetting2.getCount();
    int size3 = colorSetting2.getSize();
    int length3 = colorSetting2.getLength();
    int index3 = colorSetting2.getIndex();
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count3, size3, length3, index3);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat2(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          colorSetting);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      float difference = floatValue4 - floatValue;
      float difference2 = floatValue5 - floatValue2;
      float difference3 = floatValue6 - floatValue3;
      float floatValue7 =
          MC_CLASS7B.MC_METHODGD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(difference, difference2, difference3);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(difference, difference2, difference3);
    }
  }

  private final void applyFloat2(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void updateDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void updateDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    if (super.packetReadBuffer.enabled) {
      this.dispatch(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          packedColorUtil);
    } else {
      int intValue = packedColorUtil.kind & 255;
      int intValue2 = packedColorUtil.tag & 255;
      int intValue3 = packedColorUtil.opcode & 255;
      int intValue4 = packedColorUtil.flags & 255;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
    }
  }

  private final void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat3(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          colorSetting);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(count2, size2, length2, index2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
    }
  }

  private final void applyFloat3(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.initialized;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcEB2.MC_METHODCB(floatValue, floatValue2, 0.0F).MC_METHODDB(floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue3, floatValue4)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcEB2.MC_METHODCB(floatValue, floatValue2, 0.0F);
    this.mcEB2.MC_METHODCB(floatValue, floatValue4, 0.0F);
    this.mcEB2.MC_METHODCB(floatValue3, floatValue4, 0.0F);
    this.mcEB2.MC_METHODCB(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODDB(floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODDB(floatValue7, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODDB(floatValue7, floatValue8)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue5, floatValue8)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8) {
    this.mcEB2.MC_METHODCB(floatValue, floatValue2, 0.0F).MC_METHODDB(floatValue5, floatValue6);
    this.mcEB2.MC_METHODCB(floatValue, floatValue4, 0.0F).MC_METHODDB(floatValue5, floatValue8);
    this.mcEB2.MC_METHODCB(floatValue3, floatValue4, 0.0F).MC_METHODDB(floatValue7, floatValue8);
    this.mcEB2.MC_METHODCB(floatValue3, floatValue2, 0.0F).MC_METHODDB(floatValue7, floatValue6);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODDB(floatValue5, floatValue8)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODDB(floatValue7, floatValue8)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODDB(floatValue7, floatValue6)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODDB(floatValue5, floatValue8)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODDB(floatValue7, floatValue8)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODDB(floatValue7, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2) {
    int intValue3 = intValue >>> 24;
    int intValue4 = intValue >> 16 & 0xFF;
    int intValue5 = intValue >> 8 & 0xFF;
    intValue &= 255;
    int intValue6 = intValue2 >>> 24;
    int intValue7 = intValue2 >> 16 & 0xFF;
    int intValue8 = intValue2 >> 8 & 0xFF;
    intValue2 &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue5, intValue4, intValue3);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODDB(floatValue5, floatValue8)
        .MC_METHODEB(intValue, intValue5, intValue4, intValue3);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODDB(floatValue7, floatValue8)
        .MC_METHODEB(intValue2, intValue8, intValue7, intValue6);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODDB(floatValue7, floatValue6)
        .MC_METHODEB(intValue2, intValue8, intValue7, intValue6);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2) {
    int intValue3 = intValue >>> 24;
    int intValue4 = intValue >> 16 & 0xFF;
    int intValue5 = intValue >> 8 & 0xFF;
    intValue &= 255;
    int intValue6 = intValue2 >>> 24;
    int intValue7 = intValue2 >> 16 & 0xFF;
    int intValue8 = intValue2 >> 8 & 0xFF;
    intValue2 &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODDB(floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue5, intValue4, intValue3);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue4, 0.0F)
        .MC_METHODDB(floatValue5, floatValue8)
        .MC_METHODEB(intValue2, intValue8, intValue7, intValue6);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODDB(floatValue7, floatValue8)
        .MC_METHODEB(intValue2, intValue8, intValue7, intValue6);
    this.mcEB2
        .MC_METHODCB(floatValue3, floatValue2, 0.0F)
        .MC_METHODDB(floatValue7, floatValue6)
        .MC_METHODEB(intValue, intValue5, intValue4, intValue3);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat2(
          floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      float difference = floatValue4 - floatValue;
      float difference2 = floatValue5 - floatValue2;
      float difference3 = floatValue6 - floatValue3;
      float floatValue7 =
          MC_CLASS7B.MC_METHODGD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(difference, difference2, difference3);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(difference, difference2, difference3);
    }
  }

  private final void applyFloat2(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat3(
          floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 0.0F, 1.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(1.0F, 0.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue3)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue2, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue4, floatValue5, floatValue6)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(0.0F, 1.0F, 0.0F);
    }
  }

  private final void applyFloat3(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.dispatch(floatValue, floatValue2, floatValue3, floatValue4, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      float difference = floatValue3 - floatValue;
      float difference2 = floatValue4 - floatValue2;
      float floatValue5 =
          MC_CLASS7B.MC_METHODGD(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcEB
          .MC_METHODCB(floatValue, floatValue2, 0.0F)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(difference, difference2, 0.0F);
      this.mcEB
          .MC_METHODCB(floatValue3, floatValue4, 0.0F)
          .MC_METHODEB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODHD(difference, difference2, 0.0F);
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB
        .MC_METHODCB(floatValue, floatValue2, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB
        .MC_METHODCB(floatValue3, floatValue4, 0.0F)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue5)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue5)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue5)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue5)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue3)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue4, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue5, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
    this.mcEB2
        .MC_METHODCB(floatValue, floatValue2, floatValue6)
        .MC_METHODEB(intValue, intValue4, intValue3, intValue2);
  }
}
