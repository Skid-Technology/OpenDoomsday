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
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import org.lwjgl.system.MemoryUtil;

public class RenderPipelinePass1_19_3 extends RenderPipelinePass {
  private MC_CLASSVB mcVB;
  private MC_CLASSVB mcVB2;
  private final MC_CLASSVB mcVB3 = (MC_CLASSVB) this.getObject();
  private final MC_CLASSVB mcVB4 = (MC_CLASSVB) this.readObject();
  public MC_CLASSaB mcaB;
  public MC_CLASSaB mcaB2;

  @Override
  public Object getObject() {
    if (this.mcVB == null) {
      this.mcVB = new MC_CLASSVB(32768);
    }

    return this.mcVB;
  }

  @Override
  public Object readObject() {
    if (this.mcVB2 == null) {
      this.mcVB2 = new MC_CLASSVB(32768);
    }

    return this.mcVB2;
  }

  public RenderPipelinePass1_19_3(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASScB shader = MC_CLASSQA.MC_METHODQC();
      MC_CLASSQA.MC_METHODNA((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSXB instance;
        MC_CLASSVB builder;
        (builder = (instance = MC_CLASSXB.MC_METHODIC()).MC_METHODJC()).MC_METHODSC();
        instance.MC_METHODJC().MC_METHODKC(MC_CLASSYB.MC_FIELDLB, MC_CLASSdB.MC_FIELDMB);
        builder.MC_METHODEC(0.0, 0.0, 0.0).MC_METHODTC();
        builder.MC_METHODEC(1.0, 1.0, 1.0).MC_METHODTC();
        instance.MC_METHODLC();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSQA.MC_METHODNA((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcVB4.MC_METHODSC();
    this.mcVB3.MC_METHODSC();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcVB3.MC_METHODKC(MC_CLASSYB.MC_FIELDNB, MC_CLASSdB.MC_FIELDOB);
      this.mcVB4.MC_METHODKC(MC_CLASSYB.MC_FIELDPB, MC_CLASSdB.MC_FIELDOB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcVB3.MC_METHODKC(MC_CLASSYB.MC_FIELDNB, MC_CLASSdB.MC_FIELDQB);
      this.mcVB4.MC_METHODKC(MC_CLASSYB.MC_FIELDPB, MC_CLASSdB.MC_FIELDQB);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcVB3.MC_METHODKC(MC_CLASSYB.MC_FIELDLB, MC_CLASSdB.MC_FIELDRB);
      } else {
        this.mcVB3.MC_METHODKC(MC_CLASSYB.MC_FIELDNB, MC_CLASSdB.MC_FIELDSB);
      }

      this.mcVB4.MC_METHODKC(MC_CLASSYB.MC_FIELDPB, MC_CLASSdB.MC_FIELDRB);
    }

    this.mcaB = null;
    this.mcaB2 = null;
  }

  @Override
  public void update() {
    MC_CLASSVB mcVB32 = this.mcVB3;
    MC_CLASSVB mcVB42 = this.mcVB4;
    if (mcVB32.MC_METHODOC()) {
      this.mcaB = mcVB32.MC_METHODMC();
    }

    if (mcVB42.MC_METHODOC()) {
      this.mcaB2 = mcVB42.MC_METHODMC();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSVB mcVB32 = this.mcVB3;
    MC_CLASSVB mcVB42 = this.mcVB4;
    if (this.mcaB == null && mcVB32.MC_METHODOC()) {
      this.mcaB = mcVB32.MC_METHODMC();
    }

    if (this.mcaB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSbB.MC_METHODPC(this.mcaB);
      } else {
        MC_CLASScB shader = MC_CLASSQA.MC_METHODQC();
        MC_CLASSQA.MC_METHODRC(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSQA.MC_METHODNA((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSbB.MC_METHODPC(this.mcaB);
        MC_CLASSQA.MC_METHODNA((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcaB2 == null && mcVB42.MC_METHODOC()) {
      this.mcaB2 = mcVB42.MC_METHODMC();
    }

    if (this.mcaB2 != null) {
      MC_CLASSbB.MC_METHODPC(this.mcaB2);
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
          MC_CLASSGA.MC_METHODUC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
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
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODTC();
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
          MC_CLASSGA.MC_METHODUC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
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
          MC_CLASSGA.MC_METHODUC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(count3, size3, length3, index3)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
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
    this.mcVB3.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z3).MC_METHODVC(count3, size3, length3, index3).MC_METHODTC();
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
          MC_CLASSGA.MC_METHODUC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB3.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB4.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB4.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB4.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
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
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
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
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(count2, size2, length2, index2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcVB3.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x2, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z2).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y2, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
    this.mcVB3.MC_METHODEC(x3, y3, z3).MC_METHODVC(count2, size2, length2, index2).MC_METHODTC();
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
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODXC(floatValue, floatValue4)
        .MC_METHODVC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODXC(floatValue3, floatValue4)
        .MC_METHODVC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODXC(floatValue3, floatValue2)
        .MC_METHODVC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODTC();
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
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODXC(floatValue, floatValue4)
        .MC_METHODVC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODXC(floatValue3, floatValue4)
        .MC_METHODVC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODXC(floatValue3, floatValue2)
        .MC_METHODVC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODTC();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcVB4.MC_METHODOC() && !this.mcVB3.MC_METHODOC());
  }

  @Override
  public void tick() {
    this.mcVB4.MC_METHODSC();
    this.mcVB3.MC_METHODSC();
    if (this.mcVB4 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcVB4);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer));
    }

    if (this.mcVB3 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer2 =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcVB3);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer2));
    }
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcVB4.MC_METHODEC(x2, y2, 0.0).MC_METHODXC(floatValue, floatValue2).MC_METHODTC();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcVB4.MC_METHODEC(x2, y2, 0.0).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, 0.0).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, 0.0).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, 0.0).MC_METHODTC();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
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
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODXC(floatValue3, floatValue2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODXC(floatValue3, floatValue4)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue4)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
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
    this.mcVB4.MC_METHODEC(x2, y2, 0.0).MC_METHODXC(floatValue, floatValue2).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x2, y3, 0.0).MC_METHODXC(floatValue, floatValue4).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y3, 0.0).MC_METHODXC(floatValue3, floatValue4).MC_METHODTC();
    this.mcVB4.MC_METHODEC(x3, y2, 0.0).MC_METHODXC(floatValue3, floatValue2).MC_METHODTC();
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
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODXC(floatValue, floatValue4)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODXC(floatValue3, floatValue4)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODXC(floatValue3, floatValue2)
        .MC_METHODVC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODTC();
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
    this.mcVB4
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODXC(floatValue, floatValue2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, 0.0)
        .MC_METHODXC(floatValue, floatValue4)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODXC(floatValue3, floatValue4)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, 0.0)
        .MC_METHODXC(floatValue3, floatValue2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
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
          MC_CLASSGA.MC_METHODUC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(difference, difference2, difference3)
          .MC_METHODTC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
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
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 0.0F, 1.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(1.0F, 0.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x2, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z2)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y2, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, z3)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(0.0F, 1.0F, 0.0F)
          .MC_METHODTC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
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
          MC_CLASSGA.MC_METHODUC(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcVB3
          .MC_METHODEC(x2, y2, 0.0)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(difference, difference2, 0.0F)
          .MC_METHODTC();
      this.mcVB3
          .MC_METHODEC(x3, y3, 0.0)
          .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODWC(difference, difference2, 0.0F)
          .MC_METHODTC();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB3
        .MC_METHODEC(x2, y2, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB3
        .MC_METHODEC(x3, y3, 0.0)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z2)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x3, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y3, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
    this.mcVB4
        .MC_METHODEC(x2, y2, z3)
        .MC_METHODVC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODTC();
  }
}
