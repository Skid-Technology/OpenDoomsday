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
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSoA;
import org.lwjgl.system.MemoryUtil;

public class RenderPipelinePass1_20 extends RenderPipelinePass {
  private MC_CLASSHB mcHB;
  private MC_CLASSHB mcHB2;
  public MC_CLASSMB mcMB;
  public MC_CLASSMB mcMB2;
  private final MC_CLASSHB mcHB3 = (MC_CLASSHB) this.getObject();
  private final MC_CLASSHB mcHB4 = (MC_CLASSHB) this.readObject();

  @Override
  public Object getObject() {
    if (this.mcHB == null) {
      this.mcHB = new MC_CLASSHB(32768);
    }

    return this.mcHB;
  }

  @Override
  public Object readObject() {
    if (this.mcHB2 == null) {
      this.mcHB2 = new MC_CLASSHB(32768);
    }

    return this.mcHB2;
  }

  public RenderPipelinePass1_20(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    if (super.packetReadBuffer == null) {
      MC_CLASSOB shader = MC_CLASSoA.MC_METHODrB();
      MC_CLASSoA.MC_METHODtB((Supplier) PositionVertexFormat.buildObject());

      try {
        MC_CLASSJB instance;
        MC_CLASSHB builder;
        (builder = (instance = MC_CLASSJB.MC_METHODjB()).MC_METHODkB()).MC_METHODuB();
        instance.MC_METHODkB().MC_METHODlB(MC_CLASSKB.MC_FIELD_A, MC_CLASSPB.MC_FIELDAB);
        builder.MC_METHODfB(0.0, 0.0, 0.0).MC_METHODvB();
        builder.MC_METHODfB(1.0, 1.0, 1.0).MC_METHODvB();
        instance.MC_METHODmB();
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      } catch (Throwable exception) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }

      MC_CLASSoA.MC_METHODtB((Supplier) ProjectionMatrixAccessor.findObject(shader));
    }

    this.mcHB4.MC_METHODuB();
    this.mcHB3.MC_METHODuB();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcHB3.MC_METHODlB(MC_CLASSKB.MC_FIELDBB, MC_CLASSPB.MC_FIELDCB);
      this.mcHB4.MC_METHODlB(MC_CLASSKB.MC_FIELDDB, MC_CLASSPB.MC_FIELDCB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcHB3.MC_METHODlB(MC_CLASSKB.MC_FIELDBB, MC_CLASSPB.MC_FIELDEB);
      this.mcHB4.MC_METHODlB(MC_CLASSKB.MC_FIELDDB, MC_CLASSPB.MC_FIELDEB);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcHB3.MC_METHODlB(MC_CLASSKB.MC_FIELD_A, MC_CLASSPB.MC_FIELDFB);
      } else {
        this.mcHB3.MC_METHODlB(MC_CLASSKB.MC_FIELDBB, MC_CLASSPB.MC_FIELDGB);
      }

      this.mcHB4.MC_METHODlB(MC_CLASSKB.MC_FIELDDB, MC_CLASSPB.MC_FIELDFB);
    }

    this.mcMB = null;
    this.mcMB2 = null;
  }

  @Override
  public void update() {
    MC_CLASSHB mcHB32 = this.mcHB3;
    MC_CLASSHB mcHB42 = this.mcHB4;
    if (mcHB32.MC_METHODpB()) {
      this.mcMB = mcHB32.MC_METHODnB();
    }

    if (mcHB42.MC_METHODpB()) {
      this.mcMB2 = mcHB42.MC_METHODnB();
    }
  }

  @Override
  public void refresh() {
    MC_CLASSHB mcHB32 = this.mcHB3;
    MC_CLASSHB mcHB42 = this.mcHB4;
    if (this.mcMB == null && mcHB32.MC_METHODpB()) {
      this.mcMB = mcHB32.MC_METHODnB();
    }

    if (this.mcMB != null) {
      if (super.packetReadBuffer.enabled) {
        MC_CLASSNB.MC_METHODqB(this.mcMB);
      } else {
        MC_CLASSOB shader = MC_CLASSoA.MC_METHODrB();
        MC_CLASSoA.MC_METHODsB(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        MC_CLASSoA.MC_METHODtB((Supplier) PositionColorVertexFormat.buildObject());
        MC_CLASSNB.MC_METHODqB(this.mcMB);
        MC_CLASSoA.MC_METHODtB((Supplier) ProjectionMatrixAccessor.findObject(shader));
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcMB2 == null && mcHB42.MC_METHODpB()) {
      this.mcMB2 = mcHB42.MC_METHODnB();
    }

    if (this.mcMB2 != null) {
      MC_CLASSNB.MC_METHODqB(this.mcMB2);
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
          MC_CLASSGB.MC_METHODwB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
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
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(
            packedColorUtil2.kind,
            packedColorUtil2.tag,
            packedColorUtil2.opcode,
            packedColorUtil2.flags)
        .MC_METHODvB();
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
          MC_CLASSGB.MC_METHODwB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
    }
  }

  private final void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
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
          MC_CLASSGB.MC_METHODwB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(count3, size3, length3, index3)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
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
    this.mcHB3.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z3).MC_METHODxB(count3, size3, length3, index3).MC_METHODvB();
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
          MC_CLASSGB.MC_METHODwB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB3.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double y3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB4.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void applyDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void updateDouble(
      double x2, double y2, double z2, double x3, double z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB4.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB4.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public void writeFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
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
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
    }
  }

  private final void dispatch(
      float x2, float y2, float z2, float x3, float y3, float z3, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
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
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(count2, size2, length2, index2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, ColorSetting colorSetting) {
    int count2 = colorSetting.getCount();
    int size2 = colorSetting.getSize();
    int length2 = colorSetting.getLength();
    int index2 = colorSetting.getIndex();
    this.mcHB3.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x2, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z2).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y2, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
    this.mcHB3.MC_METHODfB(x3, y3, z3).MC_METHODxB(count2, size2, length2, index2).MC_METHODvB();
  }

  @Override
  public boolean isActive() {
    return !(!this.mcHB4.MC_METHODpB() && !this.mcHB3.MC_METHODpB());
  }

  @Override
  public void tick() {
    this.mcHB4.MC_METHODuB();
    this.mcHB3.MC_METHODuB();
    if (this.mcHB4 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcHB4);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer));
    }

    if (this.mcHB3 != null && super.clientSessionStateAdapter.memberAccessorBase38 != null) {
      ByteBuffer buffer2 =
          (ByteBuffer) super.clientSessionStateAdapter.memberAccessorBase38.readObject(this.mcHB3);
      MemoryUtil.getAllocator(false).free(MemoryUtil.memAddress0(buffer2));
    }
  }

  @Override
  public void applyFloat(float x2, float y2, float floatValue, float floatValue2) {
    this.mcHB4.MC_METHODfB(x2, y2, 0.0).MC_METHODzB(floatValue, floatValue2).MC_METHODvB();
  }

  @Override
  public void applyFloat(
      float x2, float y2, float floatValue, float floatValue2, PackedColorUtil packedColorUtil) {
    int intValue = packedColorUtil.kind & 255;
    int intValue2 = packedColorUtil.tag & 255;
    int intValue3 = packedColorUtil.opcode & 255;
    int intValue4 = packedColorUtil.flags & 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
  }

  @Override
  public void applyFloat(float x2, float y2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void updateFloat(float x2, float y2, float x3, float y3) {
    this.mcHB4.MC_METHODfB(x2, y2, 0.0).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, 0.0).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, 0.0).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, 0.0).MC_METHODvB();
  }

  @Override
  public void applyFloat(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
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
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODzB(floatValue3, floatValue2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODzB(floatValue3, floatValue4)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue4)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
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
    this.mcHB4.MC_METHODfB(x2, y2, 0.0).MC_METHODzB(floatValue, floatValue2).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x2, y3, 0.0).MC_METHODzB(floatValue, floatValue4).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y3, 0.0).MC_METHODzB(floatValue3, floatValue4).MC_METHODvB();
    this.mcHB4.MC_METHODfB(x3, y2, 0.0).MC_METHODzB(floatValue3, floatValue2).MC_METHODvB();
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
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODzB(floatValue, floatValue4)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODzB(floatValue3, floatValue4)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODzB(floatValue3, floatValue2)
        .MC_METHODxB(intValue, intValue2, intValue3, intValue4)
        .MC_METHODvB();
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
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODzB(floatValue, floatValue4)
        .MC_METHODxB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODzB(floatValue3, floatValue4)
        .MC_METHODxB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODzB(floatValue3, floatValue2)
        .MC_METHODxB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODvB();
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
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODzB(floatValue, floatValue4)
        .MC_METHODxB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODzB(floatValue3, floatValue4)
        .MC_METHODxB(intValue2, intValue8, intValue7, intValue6)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODzB(floatValue3, floatValue2)
        .MC_METHODxB(intValue, intValue5, intValue4, intValue3)
        .MC_METHODvB();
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
    this.mcHB4
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODzB(floatValue, floatValue2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, 0.0)
        .MC_METHODzB(floatValue, floatValue4)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODzB(floatValue3, floatValue4)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, 0.0)
        .MC_METHODzB(floatValue3, floatValue2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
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
          MC_CLASSGB.MC_METHODwB(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue;
      difference2 /= floatValue;
      difference3 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(difference, difference2, difference3)
          .MC_METHODvB();
    }
  }

  private final void applyFloat2(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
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
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 0.0F, 1.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(1.0F, 0.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x2, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z2)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y2, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, z3)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(0.0F, 1.0F, 0.0F)
          .MC_METHODvB();
    }
  }

  private final void applyFloat3(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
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
          MC_CLASSGB.MC_METHODwB(difference * difference + difference2 * difference2);
      difference /= floatValue;
      difference2 /= floatValue;
      this.mcHB3
          .MC_METHODfB(x2, y2, 0.0)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(difference, difference2, 0.0F)
          .MC_METHODvB();
      this.mcHB3
          .MC_METHODfB(x3, y3, 0.0)
          .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
          .MC_METHODyB(difference, difference2, 0.0F)
          .MC_METHODvB();
    }
  }

  public void dispatch(float x2, float y2, float x3, float y3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB3
        .MC_METHODfB(x2, y2, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB3
        .MC_METHODfB(x3, y3, 0.0)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void writeFloat(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void processFloat(
      float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void applyFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void updateFloat(float x2, float y2, float z2, float x3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }

  @Override
  public void dispatch(float x2, float y2, float z2, float x3, float y3, float z3, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z2)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x3, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y3, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
    this.mcHB4
        .MC_METHODfB(x2, y2, z3)
        .MC_METHODxB(intValue, intValue4, intValue3, intValue2)
        .MC_METHODvB();
  }
}
