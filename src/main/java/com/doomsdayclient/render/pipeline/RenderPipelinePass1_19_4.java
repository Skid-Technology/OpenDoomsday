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
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import org.lwjgl.system.MemoryUtil;

public class RenderPipelinePass1_19_4 extends RenderPipelinePass {
  private MC_CLASSUB mcUB;
  private MC_CLASSUB mcUB2;
  private final MC_CLASSUB mcUB3 = (MC_CLASSUB) this.getObject();
  private final MC_CLASSUB mcUB4 = (MC_CLASSUB) this.readObject();
  public MC_CLASSZB mcZB;
  public MC_CLASSZB mcZB2;

  @Override
  public Object getObject() {
    if (this.mcUB == null) {
      this.mcUB = new MC_CLASSUB(32768);
    }

    return this.mcUB;
  }

  @Override
  public Object readObject() {
    if (this.mcUB2 == null) {
      this.mcUB2 = new MC_CLASSUB(32768);
    }

    return this.mcUB2;
  }

  public RenderPipelinePass1_19_4(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASSbB shader = MC_CLASSJA.MC_METHODRC();
      MC_CLASSJA.MC_METHODJA((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSWB instance;
        MC_CLASSUB builder;
        (builder = (instance = MC_CLASSWB.MC_METHODJC()).MC_METHODKC()).MC_METHODTC();
        instance.MC_METHODKC().MC_METHODLC(MC_CLASSXB.MC_FIELDFB, MC_CLASScB.MC_FIELDGB);
        builder.MC_METHODFC(0.0, 0.0, 0.0).MC_METHODUC();
        builder.MC_METHODFC(1.0, 1.0, 1.0).MC_METHODUC();
        instance.MC_METHODMC();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSJA.MC_METHODJA((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcUB4.MC_METHODTC();
    this.mcUB3.MC_METHODTC();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcUB3.MC_METHODLC(MC_CLASSXB.MC_FIELDHB, MC_CLASScB.MC_FIELDIB);
      this.mcUB4.MC_METHODLC(MC_CLASSXB.MC_FIELDJB, MC_CLASScB.MC_FIELDIB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcUB3.MC_METHODLC(MC_CLASSXB.MC_FIELDHB, MC_CLASScB.MC_FIELDKB);
      this.mcUB4.MC_METHODLC(MC_CLASSXB.MC_FIELDJB, MC_CLASScB.MC_FIELDKB);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcUB3.MC_METHODLC(MC_CLASSXB.MC_FIELDFB, MC_CLASScB.MC_FIELDLB);
      } else {
        this.mcUB3.MC_METHODLC(MC_CLASSXB.MC_FIELDHB, MC_CLASScB.MC_FIELDMB);
      }

      this.mcUB4.MC_METHODLC(MC_CLASSXB.MC_FIELDJB, MC_CLASScB.MC_FIELDLB);
    }

    this.mcZB = null;
    this.mcZB2 = null;
  }

  @Override
  public void update() {
    MC_CLASSUB mcUB32 = this.mcUB3;
    MC_CLASSUB mcUB42 = this.mcUB4;
    if (mcUB32.MC_METHODPC()) {
      this.mcZB = mcUB32.MC_METHODNC();
    }

    if (mcUB42.MC_METHODPC()) {
      this.mcZB2 = mcUB42.MC_METHODNC();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSUB mcUB32 = this.mcUB3;
    MC_CLASSUB mcUB42 = this.mcUB4;
    if (this.mcZB == null && mcUB32.MC_METHODPC()) {
      this.mcZB = mcUB32.MC_METHODNC();
    }

    if (this.mcZB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSaB.MC_METHODQC(this.mcZB);
      } else {
        MC_CLASSbB shader = MC_CLASSJA.MC_METHODRC();
        MC_CLASSJA.MC_METHODSC(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSJA.MC_METHODJA((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSaB.MC_METHODQC(this.mcZB);
        MC_CLASSJA.MC_METHODJA((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcZB2 == null && mcUB42.MC_METHODPC()) {
      this.mcZB2 = mcUB42.MC_METHODNC();
    }

    if (this.mcZB2 != null) {
      MC_CLASSaB.MC_METHODQC(this.mcZB2);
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
          MC_CLASSTB.MC_METHODVC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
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
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODUC();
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
          MC_CLASSTB.MC_METHODVC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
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
          MC_CLASSTB.MC_METHODVC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(count3, size3, length3, index3)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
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
    this.mcUB3.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z3).MC_METHODWC(count3, size3, length3, index3).MC_METHODUC();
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
          MC_CLASSTB.MC_METHODVC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB3.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB4.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB4.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB4.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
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
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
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
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(count2, size2, length2, index2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcUB3.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x2, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z2).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y2, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
    this.mcUB3.MC_METHODFC(x3, y3, z3).MC_METHODWC(count2, size2, length2, index2).MC_METHODUC();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcUB4.MC_METHODPC() && !this.mcUB3.MC_METHODPC());
  }

  @Override
  public void tick() {
    this.mcUB4.MC_METHODTC();
    this.mcUB3.MC_METHODTC();
    if (this.mcUB4 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcUB4);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer));
    }

    if (this.mcUB3 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer2 =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcUB3);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer2));
    }
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcUB4.MC_METHODFC(x2, y2, 0.0).MC_METHODYC(floatValue, floatValue2).MC_METHODUC();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcUB4.MC_METHODFC(x2, y2, 0.0).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, 0.0).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, 0.0).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, 0.0).MC_METHODUC();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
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
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODYC(floatValue3, floatValue2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODYC(floatValue3, floatValue4)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue4)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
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
    this.mcUB4.MC_METHODFC(x2, y2, 0.0).MC_METHODYC(floatValue, floatValue2).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x2, y3, 0.0).MC_METHODYC(floatValue, floatValue4).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y3, 0.0).MC_METHODYC(floatValue3, floatValue4).MC_METHODUC();
    this.mcUB4.MC_METHODFC(x3, y2, 0.0).MC_METHODYC(floatValue3, floatValue2).MC_METHODUC();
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
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODYC(floatValue, floatValue4)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODYC(floatValue3, floatValue4)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODYC(floatValue3, floatValue2)
        .MC_METHODWC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODUC();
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
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODYC(floatValue, floatValue4)
        .MC_METHODWC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODYC(floatValue3, floatValue4)
        .MC_METHODWC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODYC(floatValue3, floatValue2)
        .MC_METHODWC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODUC();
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
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODYC(floatValue, floatValue4)
        .MC_METHODWC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODYC(floatValue3, floatValue4)
        .MC_METHODWC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODYC(floatValue3, floatValue2)
        .MC_METHODWC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODUC();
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
    this.mcUB4
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODYC(floatValue, floatValue2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, 0.0)
        .MC_METHODYC(floatValue, floatValue4)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODYC(floatValue3, floatValue4)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, 0.0)
        .MC_METHODYC(floatValue3, floatValue2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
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
          MC_CLASSTB.MC_METHODVC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(difference, difference2, difference3)
          .MC_METHODUC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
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
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 0.0F, 1.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(1.0F, 0.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x2, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z2)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y2, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, z3)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(0.0F, 1.0F, 0.0F)
          .MC_METHODUC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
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
          MC_CLASSTB.MC_METHODVC(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcUB3
          .MC_METHODFC(x2, y2, 0.0)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(difference, difference2, 0.0F)
          .MC_METHODUC();
      this.mcUB3
          .MC_METHODFC(x3, y3, 0.0)
          .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODXC(difference, difference2, 0.0F)
          .MC_METHODUC();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB3
        .MC_METHODFC(x2, y2, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB3
        .MC_METHODFC(x3, y3, 0.0)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z2)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x3, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y3, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
    this.mcUB4
        .MC_METHODFC(x2, y2, z3)
        .MC_METHODWC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODUC();
  }
}
