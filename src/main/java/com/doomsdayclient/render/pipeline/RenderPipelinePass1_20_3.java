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
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSWA;

public class RenderPipelinePass1_20_3 extends RenderPipelinePass {
  private MC_CLASSBB mcBB;
  private MC_CLASSBB mcBB2;
  private final MC_CLASSBB mcBB3 = (MC_CLASSBB) this.getObject();
  private final MC_CLASSBB mcBB4 = (MC_CLASSBB) this.readObject();
  public MC_CLASSGB mcGB;
  public MC_CLASSGB mcGB2;

  @Override
  public Object getObject() {
    if (this.mcBB == null) {
      this.mcBB = new MC_CLASSBB(32768);
    }

    return this.mcBB;
  }

  @Override
  public Object readObject() {
    if (this.mcBB2 == null) {
      this.mcBB2 = new MC_CLASSBB(32768);
    }

    return this.mcBB2;
  }

  public RenderPipelinePass1_20_3(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASSIB shader = MC_CLASSWA.MC_METHODUB();
      MC_CLASSWA.MC_METHODWB((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSDB instance;
        MC_CLASSBB builder;
        (builder = (instance = MC_CLASSDB.MC_METHODMB()).MC_METHODNB()).MC_METHODXB();
        instance.MC_METHODNB().MC_METHODOB(MC_CLASSEB.MC_FIELD7A, MC_CLASSJB.MC_FIELD8A);
        builder.MC_METHODIB(0.0, 0.0, 0.0).MC_METHODYB();
        builder.MC_METHODIB(1.0, 1.0, 1.0).MC_METHODYB();
        instance.MC_METHODPB();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSWA.MC_METHODWB((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcBB4.MC_METHODXB();
    this.mcBB3.MC_METHODXB();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcBB3.MC_METHODOB(MC_CLASSEB.MC_FIELD9A, MC_CLASSJB.MC_FIELD0A);
      this.mcBB4.MC_METHODOB(MC_CLASSEB.MC_FIELD$A, MC_CLASSJB.MC_FIELD0A);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcBB3.MC_METHODOB(MC_CLASSEB.MC_FIELD9A, MC_CLASSJB.MC_FIELD_A);
      this.mcBB4.MC_METHODOB(MC_CLASSEB.MC_FIELD$A, MC_CLASSJB.MC_FIELD_A);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcBB3.MC_METHODOB(MC_CLASSEB.MC_FIELD7A, MC_CLASSJB.MC_FIELDAB);
      } else {
        this.mcBB3.MC_METHODOB(MC_CLASSEB.MC_FIELD9A, MC_CLASSJB.MC_FIELDBB);
      }

      this.mcBB4.MC_METHODOB(MC_CLASSEB.MC_FIELD$A, MC_CLASSJB.MC_FIELDAB);
    }

    this.mcGB = null;
    this.mcGB2 = null;
  }

  @Override
  public void update() {
    MC_CLASSBB mcBB32 = this.mcBB3;
    MC_CLASSBB mcBB42 = this.mcBB4;
    if (mcBB32.MC_METHODSB()) {
      this.mcGB = mcBB32.MC_METHODQB();
    }

    if (mcBB42.MC_METHODSB()) {
      this.mcGB2 = mcBB42.MC_METHODQB();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSBB mcBB32 = this.mcBB3;
    MC_CLASSBB mcBB42 = this.mcBB4;
    if (this.mcGB == null && mcBB32.MC_METHODSB()) {
      this.mcGB = mcBB32.MC_METHODQB();
    }

    if (this.mcGB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSHB.MC_METHODTB(this.mcGB);
      } else {
        MC_CLASSIB shader = MC_CLASSWA.MC_METHODUB();
        MC_CLASSWA.MC_METHODVB(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSWA.MC_METHODWB((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSHB.MC_METHODTB(this.mcGB);
        MC_CLASSWA.MC_METHODWB((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcGB2 == null && mcBB42.MC_METHODSB()) {
      this.mcGB2 = mcBB42.MC_METHODQB();
    }

    if (this.mcGB2 != null) {
      MC_CLASSHB.MC_METHODTB(this.mcGB2);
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
          MC_CLASSAB.MC_METHODZB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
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
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODYB();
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
          MC_CLASSAB.MC_METHODZB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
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
          MC_CLASSAB.MC_METHODZB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(count3, size3, length3, index3)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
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
    this.mcBB3.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z3).MC_METHODaB(count3, size3, length3, index3).MC_METHODYB();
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
          MC_CLASSAB.MC_METHODZB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB3.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB4.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB4.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB4.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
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
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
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
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(count2, size2, length2, index2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcBB3.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x2, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z2).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y2, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
    this.mcBB3.MC_METHODIB(x3, y3, z3).MC_METHODaB(count2, size2, length2, index2).MC_METHODYB();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcBB4.MC_METHODSB() && !this.mcBB3.MC_METHODSB());
  }

  @Override
  public void tick() {
    this.mcBB4.MC_METHODXB();
    this.mcBB3.MC_METHODXB();
    this.mcBB3.MC_METHODfB();
    this.mcBB4.MC_METHODfB();
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcBB4.MC_METHODIB(x2, y2, 0.0).MC_METHODcB(floatValue, floatValue2).MC_METHODYB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcBB4.MC_METHODIB(x2, y2, 0.0).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, 0.0).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, 0.0).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, 0.0).MC_METHODYB();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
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
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODcB(floatValue3, floatValue2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODcB(floatValue3, floatValue4)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue4)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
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
    this.mcBB4.MC_METHODIB(x2, y2, 0.0).MC_METHODcB(floatValue, floatValue2).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x2, y3, 0.0).MC_METHODcB(floatValue, floatValue4).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y3, 0.0).MC_METHODcB(floatValue3, floatValue4).MC_METHODYB();
    this.mcBB4.MC_METHODIB(x3, y2, 0.0).MC_METHODcB(floatValue3, floatValue2).MC_METHODYB();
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
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODcB(floatValue, floatValue4)
        .MC_METHODaB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODcB(floatValue3, floatValue4)
        .MC_METHODaB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODcB(floatValue3, floatValue2)
        .MC_METHODaB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODYB();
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
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODcB(floatValue, floatValue4)
        .MC_METHODaB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODcB(floatValue3, floatValue4)
        .MC_METHODaB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODcB(floatValue3, floatValue2)
        .MC_METHODaB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODYB();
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
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODcB(floatValue, floatValue4)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODcB(floatValue3, floatValue4)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODcB(floatValue3, floatValue2)
        .MC_METHODaB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODYB();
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
    this.mcBB4
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODcB(floatValue, floatValue2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, 0.0)
        .MC_METHODcB(floatValue, floatValue4)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODcB(floatValue3, floatValue4)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, 0.0)
        .MC_METHODcB(floatValue3, floatValue2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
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
          MC_CLASSAB.MC_METHODZB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(difference, difference2, difference3)
          .MC_METHODYB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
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
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 0.0F, 1.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(1.0F, 0.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x2, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z2)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y2, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, z3)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(0.0F, 1.0F, 0.0F)
          .MC_METHODYB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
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
      float floatValue =
          MC_CLASSAB.MC_METHODZB(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcBB3
          .MC_METHODIB(x2, y2, 0.0)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(difference, difference2, 0.0F)
          .MC_METHODYB();
      this.mcBB3
          .MC_METHODIB(x3, y3, 0.0)
          .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODbB(difference, difference2, 0.0F)
          .MC_METHODYB();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB3
        .MC_METHODIB(x2, y2, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB3
        .MC_METHODIB(x3, y3, 0.0)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z2)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x3, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y3, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
    this.mcBB4
        .MC_METHODIB(x2, y2, z3)
        .MC_METHODaB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODYB();
  }
}
