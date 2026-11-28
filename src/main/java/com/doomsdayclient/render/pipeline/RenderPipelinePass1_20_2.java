package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.shader.PositionColorVertexFormat;
import com.doomsdayclient.render.shader.PositionVertexFormat;
import com.doomsdayclient.render.shader.ProjectionMatrixAccessor;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import java.nio.ByteBuffer;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSeA;
import org.lwjgl.system.MemoryUtil;

public class RenderPipelinePass1_20_2 extends RenderPipelinePass {
  private MC_CLASS_A mc_A;
  private MC_CLASS_A mc_A2;
  public MC_CLASSEB mcEB;
  public MC_CLASSEB mcEB2;
  private final MC_CLASS_A mc_A3 = (MC_CLASS_A) this.getObject();
  private final MC_CLASS_A mc_A4 = (MC_CLASS_A) this.readObject();

  @Override
  public Object getObject() {
    if (this.mc_A == null) {
      this.mc_A = new MC_CLASS_A(32768);
    }

    return this.mc_A;
  }

  @Override
  public Object readObject() {
    if (this.mc_A2 == null) {
      this.mc_A2 = new MC_CLASS_A(32768);
    }

    return this.mc_A2;
  }

  public RenderPipelinePass1_20_2(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASSGB shader = MC_CLASSeA.MC_METHODYB();
      MC_CLASSeA.MC_METHODaB((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSBB instance;
        MC_CLASS_A builder;
        (builder = (instance = MC_CLASSBB.MC_METHODQB()).MC_METHODRB()).MC_METHODbB();
        instance.MC_METHODRB().MC_METHODSB(MC_CLASSCB.MC_FIELD4A, MC_CLASSHB.MC_FIELD5A);
        builder.MC_METHODMB(0.0, 0.0, 0.0).MC_METHODcB();
        builder.MC_METHODMB(1.0, 1.0, 1.0).MC_METHODcB();
        instance.MC_METHODTB();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSeA.MC_METHODaB((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mc_A4.MC_METHODbB();
    this.mc_A3.MC_METHODbB();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mc_A3.MC_METHODSB(MC_CLASSCB.MC_FIELD6A, MC_CLASSHB.MC_FIELD7A);
      this.mc_A4.MC_METHODSB(MC_CLASSCB.MC_FIELD8A, MC_CLASSHB.MC_FIELD7A);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mc_A3.MC_METHODSB(MC_CLASSCB.MC_FIELD6A, MC_CLASSHB.MC_FIELD9A);
      this.mc_A4.MC_METHODSB(MC_CLASSCB.MC_FIELD8A, MC_CLASSHB.MC_FIELD9A);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mc_A3.MC_METHODSB(MC_CLASSCB.MC_FIELD4A, MC_CLASSHB.MC_FIELD0A);
      } else {
        this.mc_A3.MC_METHODSB(MC_CLASSCB.MC_FIELD6A, MC_CLASSHB.MC_FIELD$A);
      }

      this.mc_A4.MC_METHODSB(MC_CLASSCB.MC_FIELD8A, MC_CLASSHB.MC_FIELD0A);
    }

    this.mcEB = null;
    this.mcEB2 = null;
  }

  @Override
  public void update() {
    MC_CLASS_A bufferBuilder = this.mc_A3;
    MC_CLASS_A bufferBuilder2 = this.mc_A4;
    if (bufferBuilder.MC_METHODWB()) {
      this.mcEB = bufferBuilder.MC_METHODUB();
    }

    if (bufferBuilder2.MC_METHODWB()) {
      this.mcEB2 = bufferBuilder2.MC_METHODUB();
    }
  }

  @Override
  public void refresh() {
    MC_CLASS_A bufferBuilder = this.mc_A3;
    MC_CLASS_A bufferBuilder2 = this.mc_A4;
    if (this.mcEB == null && bufferBuilder.MC_METHODWB()) {
      this.mcEB = bufferBuilder.MC_METHODUB();
    }

    if (this.mcEB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSFB.MC_METHODXB(this.mcEB);
      } else {
        MC_CLASSGB shader = MC_CLASSeA.MC_METHODYB();
        MC_CLASSeA.MC_METHODZB(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSeA.MC_METHODaB((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSFB.MC_METHODXB(this.mcEB);
        MC_CLASSeA.MC_METHODaB((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcEB2 == null && bufferBuilder2.MC_METHODWB()) {
      this.mcEB2 = bufferBuilder2.MC_METHODUB();
    }

    if (this.mcEB2 != null) {
      MC_CLASSFB.MC_METHODXB(this.mcEB2);
    }
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    if (super.packetReadBuffer.enabled) {
      this.updateFloat(x2, y2, z2, x3, y3, z3, packedColorUtil, packedColorUtil2);
    } else {
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float difference3 = z3 - z2;
      float floatValue =
          A.MC_METHODdB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
    }
  }

  private final void updateFloat(
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    if (super.packetReadBuffer.enabled) {
      this.processFloat(x2, y2, z2, x3, y3, z3, packedColorUtil);
    } else {
      int intValue = packedColorUtil.kind & 255;
      int intValue2 = packedColorUtil.tag & 255;
      int intValue3 = packedColorUtil.opcode & 255;
      int intValue4 = packedColorUtil.flags & 255;
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float difference3 = z3 - z2;
      float floatValue =
          A.MC_METHODdB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    if (super.packetReadBuffer.enabled) {
      this.updateFloat(x2, y2, z2, x3, y3, z3, colorSetting, colorSetting2);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      int count3 = colorSetting2.getCount();
      int size3 = colorSetting2.getSize();
      int length3 = colorSetting2.getLength();
      int index3 = colorSetting2.getIndex();
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float difference3 = z3 - z2;
      float floatValue =
          A.MC_METHODdB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(count3, size3, length3, index3)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
    }
  }

  private final void updateFloat(
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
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
    this.mc_A3.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z3).MC_METHODeB(count3, size3, length3, index3).MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat2(x2, y2, z2, x3, y3, z3, colorSetting);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float difference3 = z3 - z2;
      float floatValue =
          A.MC_METHODdB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A3.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A4.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A4.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A4.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    if (super.packetReadBuffer.enabled) {
      this.dispatch(x2, y2, z2, x3, y3, z3, packedColorUtil);
    } else {
      int intValue = packedColorUtil.kind & 255;
      int intValue2 = packedColorUtil.tag & 255;
      int intValue3 = packedColorUtil.opcode & 255;
      int intValue4 = packedColorUtil.flags & 255;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat3(x2, y2, z2, x3, y3, z3, colorSetting);
    } else {
      int count2 = colorSetting.getCount();
      int size2 = colorSetting.getSize();
      int length2 = colorSetting.getLength();
      int index2 = colorSetting.getIndex();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(count2, size2, length2, index2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mc_A3.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x2, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z2).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y2, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
    this.mc_A3.MC_METHODMB(x3, y3, z3).MC_METHODeB(count2, size2, length2, index2).MC_METHODcB();
  }

  @Override
  public boolean isActive() {
    return !(!this.mc_A4.MC_METHODWB() && !this.mc_A3.MC_METHODWB());
  }

  @Override
  public void tick() {
    this.mc_A4.MC_METHODbB();
    this.mc_A3.MC_METHODbB();
    if (this.mc_A4 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mc_A4);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer));
    }

    if (this.mc_A3 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer2 =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mc_A3);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer2));
    }
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mc_A4.MC_METHODMB(x2, y2, 0.0).MC_METHODgB(floatValue, floatValue2).MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mc_A4.MC_METHODMB(x2, y2, 0.0).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, 0.0).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, 0.0).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, 0.0).MC_METHODcB();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODgB(floatValue3, floatValue2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODgB(floatValue3, floatValue4)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue4)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    this.mc_A4.MC_METHODMB(x2, y2, 0.0).MC_METHODgB(floatValue, floatValue2).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x2, y3, 0.0).MC_METHODgB(floatValue, floatValue4).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y3, 0.0).MC_METHODgB(floatValue3, floatValue4).MC_METHODcB();
    this.mc_A4.MC_METHODMB(x3, y2, 0.0).MC_METHODgB(floatValue3, floatValue2).MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODgB(floatValue, floatValue4)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODgB(floatValue3, floatValue4)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODgB(floatValue3, floatValue2)
        .MC_METHODeB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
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
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODgB(floatValue, floatValue4)
        .MC_METHODeB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODgB(floatValue3, floatValue4)
        .MC_METHODeB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODgB(floatValue3, floatValue2)
        .MC_METHODeB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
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
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODgB(floatValue, floatValue4)
        .MC_METHODeB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODgB(floatValue3, floatValue4)
        .MC_METHODeB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODgB(floatValue3, floatValue2)
        .MC_METHODeB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(
      float x2,
      float y2,
      float x3,
      float y3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODgB(floatValue, floatValue2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, 0.0)
        .MC_METHODgB(floatValue, floatValue4)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODgB(floatValue3, floatValue4)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, 0.0)
        .MC_METHODgB(floatValue3, floatValue2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat2(x2, y2, z2, x3, y3, z3, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float difference3 = z3 - z2;
      float floatValue =
          A.MC_METHODdB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(difference, difference2, difference3)
          .MC_METHODcB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.applyFloat3(x2, y2, z2, x3, y3, z3, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 0.0F, 1.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(1.0F, 0.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x2, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z2)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y2, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, z3)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(0.0F, 1.0F, 0.0F)
          .MC_METHODcB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3, int intValue) {
    if (super.packetReadBuffer.enabled) {
      this.dispatch(x2, y2, x3, y3, intValue);
    } else {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      float difference = x3 - x2;
      float difference2 = y3 - y2;
      float floatValue = A.MC_METHODdB(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mc_A3
          .MC_METHODMB(x2, y2, 0.0)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(difference, difference2, 0.0F)
          .MC_METHODcB();
      this.mc_A3
          .MC_METHODMB(x3, y3, 0.0)
          .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODfB(difference, difference2, 0.0F)
          .MC_METHODcB();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A3
        .MC_METHODMB(x2, y2, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A3
        .MC_METHODMB(x3, y3, 0.0)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z2)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x3, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y3, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
    this.mc_A4
        .MC_METHODMB(x2, y2, z3)
        .MC_METHODeB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODcB();
  }
}
