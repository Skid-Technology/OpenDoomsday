package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.shader.PositionColorVertexFormat;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSnA;

public class RenderPipelinePass1_21_4 extends RenderPipelinePass {
  private MC_CLASS3B mc3B = (MC_CLASS3B) this.getObject();
  private MC_CLASS3B mc3B2 = (MC_CLASS3B) this.readObject();
  private MC_CLASSLB mcLB;
  private MC_CLASSLB mcLB2;
  public MC_CLASSOB mcOB;
  public MC_CLASSOB mcOB2;
  private boolean initialized;

  @Override
  public Object getObject() {
    if (this.mc3B == null) {
      this.mc3B = new MC_CLASS3B(32768);
    }

    return this.mc3B;
  }

  @Override
  public Object readObject() {
    if (this.mc3B2 == null) {
      this.mc3B2 = new MC_CLASS3B(32768);
    }

    return this.mc3B2;
  }

  public RenderPipelinePass1_21_4(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mc3B.MC_METHODUD();
    this.mc3B2.MC_METHODUD();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcLB = new MC_CLASSLB(this.mc3B, MC_CLASS1A.MC_FIELDaB, MC_CLASS3A.MC_FIELDbB);
      this.mcLB2 = new MC_CLASSLB(this.mc3B2, MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDbB);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcLB = new MC_CLASSLB(this.mc3B, MC_CLASS1A.MC_FIELDaB, MC_CLASS3A.MC_FIELDoA);
      this.mcLB2 = new MC_CLASSLB(this.mc3B2, MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcLB = new MC_CLASSLB(this.mc3B, MC_CLASS1A.MC_FIELDcB, MC_CLASS3A.MC_FIELDdB);
      } else {
        this.mcLB = new MC_CLASSLB(this.mc3B, MC_CLASS1A.MC_FIELDaB, MC_CLASS3A.MC_FIELDeB);
      }

      this.mcLB2 = new MC_CLASSLB(this.mc3B2, MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDdB);
    }

    this.initialized = true;
  }

  @Override
  public void tick() {
    this.initialized = false;
    this.reset4();
    this.mcLB = null;
    this.mcLB2 = null;
    this.mc3B2.MC_METHODUD();
    this.mc3B.MC_METHODUD();
    this.mc3B2.MC_METHODVD();
    this.mc3B.MC_METHODVD();
  }

  private void reset4() {
    if (this.mcOB != null) {
      this.mcOB.MC_METHODqG();
      this.mcOB = null;
    }

    if (this.mcOB2 != null) {
      this.mcOB2.MC_METHODqG();
      this.mcOB2 = null;
    }
  }

  @Override
  public void update() {
    if (this.initialized) {
      this.initialized = false;
      this.mcOB = this.mcLB.MC_METHODiC();
      this.mcOB2 = this.mcLB2.MC_METHODiC();
    }
  }

  @Override
  public void refresh() {
    if (this.initialized) {
      this.update();
    }

    if (this.mcOB != null) {
      MC_CLASSOB mcOB3 = this.mcOB;
      this.mcOB = null;
      if (super.packetReadBuffer.enabled) {
        MC_CLASSBA.MC_METHODjC(mcOB3);
      } else {
        Object value = DrawContextHelper.createObject();
        MC_CLASS4A.MC_METHODWD(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        DrawContextHelper.setObject4(PositionColorVertexFormat.buildObject());
        MC_CLASSBA.MC_METHODjC(mcOB3);
        DrawContextHelper.setObject4(value);
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcOB2 != null) {
      MC_CLASSOB mcOB22 = this.mcOB2;
      this.mcOB2 = null;
      MC_CLASSBA.MC_METHODjC(mcOB22);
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
          MC_CLASSnA.MC_METHODXD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODZD(difference, difference2, difference3);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODZD(difference, difference2, difference3);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(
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
          MC_CLASSnA.MC_METHODXD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(difference, difference2, difference3);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(difference, difference2, difference3);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSnA.MC_METHODXD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(difference, difference2, difference3);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(count3, size3, length3, index3)
          .MC_METHODZD(difference, difference2, difference3);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count3, size3, length3, index3);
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
          MC_CLASSnA.MC_METHODXD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(difference, difference2, difference3);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(difference, difference2, difference3);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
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
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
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
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue2, intValue3, intValue4)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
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
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(count2, size2, length2, index2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.initialized;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcLB2.MC_METHODbC(floatValue, floatValue2, 0.0F).MC_METHODaD(floatValue3, floatValue4);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue3, floatValue4)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcLB2.MC_METHODbC(floatValue, floatValue2, 0.0F);
    this.mcLB2.MC_METHODbC(floatValue, floatValue4, 0.0F);
    this.mcLB2.MC_METHODbC(floatValue3, floatValue4, 0.0F);
    this.mcLB2.MC_METHODbC(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODaD(floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODaD(floatValue7, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODaD(floatValue7, floatValue8)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue5, floatValue8)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2.MC_METHODbC(floatValue, floatValue2, 0.0F).MC_METHODaD(floatValue5, floatValue6);
    this.mcLB2.MC_METHODbC(floatValue, floatValue4, 0.0F).MC_METHODaD(floatValue5, floatValue8);
    this.mcLB2.MC_METHODbC(floatValue3, floatValue4, 0.0F).MC_METHODaD(floatValue7, floatValue8);
    this.mcLB2.MC_METHODbC(floatValue3, floatValue2, 0.0F).MC_METHODaD(floatValue7, floatValue6);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODaD(floatValue5, floatValue8)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODaD(floatValue7, floatValue8)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODaD(floatValue7, floatValue6)
        .MC_METHODYD(intValue, intValue2, intValue3, intValue4);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODaD(floatValue5, floatValue8)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODaD(floatValue7, floatValue8)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODaD(floatValue7, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue5, intValue4, intValue3);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODaD(floatValue5, floatValue8)
        .MC_METHODYD(intValue, intValue5, intValue4, intValue3);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODaD(floatValue7, floatValue8)
        .MC_METHODYD(intValue2, intValue8, intValue7, intValue6);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODaD(floatValue7, floatValue6)
        .MC_METHODYD(intValue2, intValue8, intValue7, intValue6);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODaD(floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue5, intValue4, intValue3);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue4, 0.0F)
        .MC_METHODaD(floatValue5, floatValue8)
        .MC_METHODYD(intValue2, intValue8, intValue7, intValue6);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODaD(floatValue7, floatValue8)
        .MC_METHODYD(intValue2, intValue8, intValue7, intValue6);
    this.mcLB2
        .MC_METHODbC(floatValue3, floatValue2, 0.0F)
        .MC_METHODaD(floatValue7, floatValue6)
        .MC_METHODYD(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSnA.MC_METHODXD(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(difference, difference2, difference3);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(difference, difference2, difference3);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 0.0F, 1.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(1.0F, 0.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue3)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue2, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue4, floatValue5, floatValue6)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(0.0F, 1.0F, 0.0F);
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
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSnA.MC_METHODXD(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcLB
          .MC_METHODbC(floatValue, floatValue2, 0.0F)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(difference, difference2, 0.0F);
      this.mcLB
          .MC_METHODbC(floatValue3, floatValue4, 0.0F)
          .MC_METHODYD(intValue, intValue4, intValue3, intValue2)
          .MC_METHODZD(difference, difference2, 0.0F);
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcLB
        .MC_METHODbC(floatValue, floatValue2, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB
        .MC_METHODbC(floatValue3, floatValue4, 0.0F)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue5)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue5)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue5)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue5)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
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
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue3)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue4, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue5, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
    this.mcLB2
        .MC_METHODbC(floatValue, floatValue2, floatValue6)
        .MC_METHODYD(intValue, intValue4, intValue3, intValue2);
  }
}
