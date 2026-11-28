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
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSkA;

public class RenderPipelinePass1_20_5 extends RenderPipelinePass {
  private MC_CLASSEA mcEA;
  private MC_CLASSEA mcEA2;
  private final MC_CLASSEA mcEA3 = (MC_CLASSEA) this.getObject();
  private final MC_CLASSEA mcEA4 = (MC_CLASSEA) this.readObject();
  public MC_CLASSLB mcLB;
  public MC_CLASSLB mcLB2;

  @Override
  public Object getObject() {
    if (this.mcEA == null) {
      this.mcEA = new MC_CLASSEA(32768);
    }

    return this.mcEA;
  }

  @Override
  public Object readObject() {
    if (this.mcEA2 == null) {
      this.mcEA2 = new MC_CLASSEA(32768);
    }

    return this.mcEA2;
  }

  public RenderPipelinePass1_20_5(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASSNB shader = MC_CLASSkA.MC_METHODPB();
      MC_CLASSkA.MC_METHODQB((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSIB instance;
        MC_CLASSEA builder;
        (builder = (instance = MC_CLASSIB.MC_METHODJB()).MC_METHODKB()).MC_METHODIB();
        instance.MC_METHODKB().MC_METHODLB(MC_CLASSJB.MC_FIELDIB, MC_CLASSOB.MC_FIELDJB);
        builder.MC_METHODCB(0.0, 0.0, 0.0).MC_METHODRB();
        builder.MC_METHODCB(1.0, 1.0, 1.0).MC_METHODRB();
        instance.MC_METHODMB();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSkA.MC_METHODQB((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcEA4.MC_METHODIB();
    this.mcEA3.MC_METHODIB();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcEA3.MC_METHODLB(MC_CLASSJB.MC_FIELDKB, MC_CLASSOB.MC_FIELDLB);
      this.mcEA4.MC_METHODLB(MC_CLASSJB.MC_FIELDMB, MC_CLASSOB.MC_FIELDLB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcEA3.MC_METHODLB(MC_CLASSJB.MC_FIELDKB, MC_CLASSOB.MC_FIELDNB);
      this.mcEA4.MC_METHODLB(MC_CLASSJB.MC_FIELDMB, MC_CLASSOB.MC_FIELDNB);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcEA3.MC_METHODLB(MC_CLASSJB.MC_FIELDIB, MC_CLASSOB.MC_FIELDOB);
      } else {
        this.mcEA3.MC_METHODLB(MC_CLASSJB.MC_FIELDKB, MC_CLASSOB.MC_FIELDPB);
      }

      this.mcEA4.MC_METHODLB(MC_CLASSJB.MC_FIELDMB, MC_CLASSOB.MC_FIELDOB);
    }

    this.mcLB = null;
    this.mcLB2 = null;
  }

  @Override
  public void update() {
    MC_CLASSEA mcEA32 = this.mcEA3;
    MC_CLASSEA mcEA42 = this.mcEA4;
    if (mcEA32.MC_METHODSB()) {
      this.mcLB = mcEA32.MC_METHODNB();
    }

    if (mcEA42.MC_METHODSB()) {
      this.mcLB2 = mcEA42.MC_METHODNB();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSEA mcEA32 = this.mcEA3;
    MC_CLASSEA mcEA42 = this.mcEA4;
    if (this.mcLB == null && mcEA32.MC_METHODSB()) {
      this.mcLB = mcEA32.MC_METHODNB();
    }

    if (this.mcLB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSMB.MC_METHODTB(this.mcLB);
      } else {
        MC_CLASSNB shader = MC_CLASSkA.MC_METHODPB();
        MC_CLASSkA.MC_METHODUB(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSkA.MC_METHODQB((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSMB.MC_METHODTB(this.mcLB);
        MC_CLASSkA.MC_METHODQB((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcLB2 == null && mcEA42.MC_METHODSB()) {
      this.mcLB2 = mcEA42.MC_METHODNB();
    }

    if (this.mcLB2 != null) {
      MC_CLASSMB.MC_METHODTB(this.mcLB2);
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
          MC_CLASSPB.MC_METHODVB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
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
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODRB();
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
          MC_CLASSPB.MC_METHODVB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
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
          MC_CLASSPB.MC_METHODVB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(count3, size3, length3, index3)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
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
    this.mcEA3.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z3).MC_METHODWB(count3, size3, length3, index3).MC_METHODRB();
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
          MC_CLASSPB.MC_METHODVB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA3.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA4.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA4.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA4.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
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
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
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
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(count2, size2, length2, index2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcEA3.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x2, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z2).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y2, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
    this.mcEA3.MC_METHODCB(x3, y3, z3).MC_METHODWB(count2, size2, length2, index2).MC_METHODRB();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcEA4.MC_METHODSB() && !this.mcEA3.MC_METHODSB());
  }

  @Override
  public void tick() {
    this.mcEA4.MC_METHODIB();
    this.mcEA3.MC_METHODIB();
    this.mcEA3.MC_METHODYB();
    this.mcEA4.MC_METHODYB();
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcEA4.MC_METHODCB(x2, y2, 0.0).MC_METHODZB(floatValue, floatValue2).MC_METHODRB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcEA4.MC_METHODCB(x2, y2, 0.0).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, 0.0).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, 0.0).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, 0.0).MC_METHODRB();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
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
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODZB(floatValue3, floatValue2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODZB(floatValue3, floatValue4)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue4)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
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
    this.mcEA4.MC_METHODCB(x2, y2, 0.0).MC_METHODZB(floatValue, floatValue2).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x2, y3, 0.0).MC_METHODZB(floatValue, floatValue4).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y3, 0.0).MC_METHODZB(floatValue3, floatValue4).MC_METHODRB();
    this.mcEA4.MC_METHODCB(x3, y2, 0.0).MC_METHODZB(floatValue3, floatValue2).MC_METHODRB();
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
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODZB(floatValue, floatValue4)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODZB(floatValue3, floatValue4)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODZB(floatValue3, floatValue2)
        .MC_METHODWB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODRB();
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
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODZB(floatValue, floatValue4)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODZB(floatValue3, floatValue4)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODZB(floatValue3, floatValue2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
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
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODZB(floatValue, floatValue4)
        .MC_METHODWB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODZB(floatValue3, floatValue4)
        .MC_METHODWB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODZB(floatValue3, floatValue2)
        .MC_METHODWB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODRB();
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
    this.mcEA4
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODZB(floatValue, floatValue2)
        .MC_METHODWB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, 0.0)
        .MC_METHODZB(floatValue, floatValue4)
        .MC_METHODWB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODZB(floatValue3, floatValue4)
        .MC_METHODWB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, 0.0)
        .MC_METHODZB(floatValue3, floatValue2)
        .MC_METHODWB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODRB();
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
          MC_CLASSPB.MC_METHODVB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(difference, difference2, difference3)
          .MC_METHODRB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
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
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 0.0F, 1.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(1.0F, 0.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x2, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z2)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y2, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, z3)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(0.0F, 1.0F, 0.0F)
          .MC_METHODRB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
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
          MC_CLASSPB.MC_METHODVB(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcEA3
          .MC_METHODCB(x2, y2, 0.0)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(difference, difference2, 0.0F)
          .MC_METHODRB();
      this.mcEA3
          .MC_METHODCB(x3, y3, 0.0)
          .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXB(difference, difference2, 0.0F)
          .MC_METHODRB();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA3
        .MC_METHODCB(x2, y2, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA3
        .MC_METHODCB(x3, y3, 0.0)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z2)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x3, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y3, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
    this.mcEA4
        .MC_METHODCB(x2, y2, z3)
        .MC_METHODWB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODRB();
  }
}
