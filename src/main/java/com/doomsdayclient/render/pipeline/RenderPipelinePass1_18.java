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
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import org.lwjgl.system.MemoryUtil;

public class RenderPipelinePass1_18 extends RenderPipelinePass {
  private MC_CLASSWA mcWA;
  private MC_CLASSWA mcWA2;
  private final MC_CLASSWA mcWA3 = (MC_CLASSWA) this.getObject();
  private final MC_CLASSWA mcWA4 = (MC_CLASSWA) this.readObject();

  @Override
  public Object getObject() {
    if (this.mcWA == null) {
      this.mcWA = new MC_CLASSWA(32768);
    }

    return this.mcWA;
  }

  @Override
  public Object readObject() {
    if (this.mcWA2 == null) {
      this.mcWA2 = new MC_CLASSWA(32768);
    }

    return this.mcWA2;
  }

  public RenderPipelinePass1_18(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASS9A shader = MC_CLASS0A.MC_METHODtB();
      MC_CLASS0A.MC_METHODvB((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSdB instance;
        MC_CLASSWA builder;
        (builder = (instance = MC_CLASSdB.MC_METHODdC()).MC_METHODeC()).MC_METHODhC();
        instance.MC_METHODeC().MC_METHODfC(MC_CLASSeB.MC_FIELDTB, MC_CLASSfB.MC_FIELDUB);
        builder.MC_METHODZC(0.0, 0.0, 0.0).MC_METHODiC();
        builder.MC_METHODZC(1.0, 1.0, 1.0).MC_METHODiC();
        instance.MC_METHODgC();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASS0A.MC_METHODvB((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcWA4.MC_METHODhC();
    this.mcWA3.MC_METHODhC();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcWA3.MC_METHODfC(MC_CLASSeB.MC_FIELDVB, MC_CLASSfB.MC_FIELDWB);
      this.mcWA4.MC_METHODfC(MC_CLASSeB.MC_FIELDXB, MC_CLASSfB.MC_FIELDWB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcWA3.MC_METHODfC(MC_CLASSeB.MC_FIELDVB, MC_CLASSfB.MC_FIELDYB);
      this.mcWA4.MC_METHODfC(MC_CLASSeB.MC_FIELDXB, MC_CLASSfB.MC_FIELDYB);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcWA3.MC_METHODfC(MC_CLASSeB.MC_FIELDTB, MC_CLASSfB.MC_FIELDZB);
      } else {
        this.mcWA3.MC_METHODfC(MC_CLASSeB.MC_FIELDVB, MC_CLASSfB.MC_FIELDaB);
      }

      this.mcWA4.MC_METHODfC(MC_CLASSeB.MC_FIELDXB, MC_CLASSfB.MC_FIELDZB);
    }
  }

  @Override
  public void update() {
    MC_CLASSWA mcWA42 = this.mcWA3;
    if (this.mcWA3.MC_METHODlB()) {
      mcWA42.MC_METHODYA();
    }

    mcWA42 = this.mcWA4;
    if (this.mcWA4.MC_METHODlB()) {
      mcWA42.MC_METHODYA();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSWA mcWA32 = this.mcWA3;
    MC_CLASSWA mcWA42 = this.mcWA4;
    if (mcWA32.MC_METHODlB()) {
      mcWA32.MC_METHODYA();
    }

    if (super.packetReadBuffer.enabled) {
      MC_CLASSXA.MC_METHODZA(mcWA32);
    } else {
      MC_CLASS9A shader = MC_CLASS0A.MC_METHODtB();
      MC_CLASS0A.MC_METHODuB(2.0F);
      super.tesselatorHelper.reset7();
      super.tesselatorHelper.reset8();
      MC_CLASS0A.MC_METHODvB((Supplier) PositionColorVertexFormat.buildObject());
      MC_CLASSXA.MC_METHODZA(mcWA32);
      MC_CLASS0A.MC_METHODvB((Supplier) ProjectionMatrixAccessor.findObject(shader));
      super.tesselatorHelper.reset7();
    }

    if (mcWA42.MC_METHODlB()) {
      mcWA42.MC_METHODYA();
    }

    MC_CLASSXA.MC_METHODZA(mcWA42);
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
          MC_CLASSgB.MC_METHODjC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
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
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODiC();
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
          MC_CLASSgB.MC_METHODjC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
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
          MC_CLASSgB.MC_METHODjC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(count3, size3, length3, index3)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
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
    this.mcWA3.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z3).MC_METHODkC(count3, size3, length3, index3).MC_METHODiC();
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
          MC_CLASSgB.MC_METHODjC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA3.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA4.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA4.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA4.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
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
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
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
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(count2, size2, length2, index2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcWA3.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x2, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z2).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y2, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
    this.mcWA3.MC_METHODZC(x3, y3, z3).MC_METHODkC(count2, size2, length2, index2).MC_METHODiC();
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
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODmC(floatValue, floatValue4)
        .MC_METHODkC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODmC(floatValue3, floatValue4)
        .MC_METHODkC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODmC(floatValue3, floatValue2)
        .MC_METHODkC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODiC();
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
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODmC(floatValue, floatValue4)
        .MC_METHODkC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODmC(floatValue3, floatValue4)
        .MC_METHODkC(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODmC(floatValue3, floatValue2)
        .MC_METHODkC(intValue, intValue5, intValue4, intValue3)
        .MC_METHODiC();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcWA4.MC_METHODlB() && !this.mcWA3.MC_METHODlB());
  }

  @Override
  public void tick() {
    this.mcWA4.MC_METHODhC();
    this.mcWA3.MC_METHODhC();
    if (this.mcWA4 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcWA4);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer));
    }

    if (this.mcWA3 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer2 =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcWA3);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer2));
    }
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcWA4.MC_METHODZC(x2, y2, 0.0).MC_METHODmC(floatValue, floatValue2).MC_METHODiC();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcWA4.MC_METHODZC(x2, y2, 0.0).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, 0.0).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, 0.0).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, 0.0).MC_METHODiC();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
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
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODmC(floatValue3, floatValue2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODmC(floatValue3, floatValue4)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue4)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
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
    this.mcWA4.MC_METHODZC(x2, y2, 0.0).MC_METHODmC(floatValue, floatValue2).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x2, y3, 0.0).MC_METHODmC(floatValue, floatValue4).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y3, 0.0).MC_METHODmC(floatValue3, floatValue4).MC_METHODiC();
    this.mcWA4.MC_METHODZC(x3, y2, 0.0).MC_METHODmC(floatValue3, floatValue2).MC_METHODiC();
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
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODmC(floatValue, floatValue4)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODmC(floatValue3, floatValue4)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODmC(floatValue3, floatValue2)
        .MC_METHODkC(intValue, intValue2, intValue3, intValue4)
        .MC_METHODiC();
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
    this.mcWA4
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODmC(floatValue, floatValue2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, 0.0)
        .MC_METHODmC(floatValue, floatValue4)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODmC(floatValue3, floatValue4)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, 0.0)
        .MC_METHODmC(floatValue3, floatValue2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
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
          MC_CLASSgB.MC_METHODjC(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(difference, difference2, difference3)
          .MC_METHODiC();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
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
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 0.0F, 1.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(1.0F, 0.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x2, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z2)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y2, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, z3)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(0.0F, 1.0F, 0.0F)
          .MC_METHODiC();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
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
          MC_CLASSgB.MC_METHODjC(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcWA3
          .MC_METHODZC(x2, y2, 0.0)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(difference, difference2, 0.0F)
          .MC_METHODiC();
      this.mcWA3
          .MC_METHODZC(x3, y3, 0.0)
          .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODlC(difference, difference2, 0.0F)
          .MC_METHODiC();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA3
        .MC_METHODZC(x2, y2, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA3
        .MC_METHODZC(x3, y3, 0.0)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z2)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x3, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y3, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
    this.mcWA4
        .MC_METHODZC(x2, y2, z3)
        .MC_METHODkC(intValue, intValue4, intValue3, intValue2)
        .MC_METHODiC();
  }
}
