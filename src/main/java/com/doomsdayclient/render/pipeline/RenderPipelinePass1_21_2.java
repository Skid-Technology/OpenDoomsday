package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.shader.PositionColorVertexFormat;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSwA;

public class RenderPipelinePass1_21_2 extends RenderPipelinePass {
  private MC_CLASS7B mc7B = (MC_CLASS7B) this.getObject();
  private MC_CLASS7B mc7B2 = (MC_CLASS7B) this.readObject();
  private MC_CLASSdB mcdB;
  private MC_CLASSdB mcdB2;
  public MC_CLASSgB mcgB;
  public MC_CLASSgB mcgB2;
  private boolean initialized;

  @Override
  public Object getObject() {
    if (this.mc7B == null) {
      this.mc7B = new MC_CLASS7B(32768);
    }

    return this.mc7B;
  }

  @Override
  public Object readObject() {
    if (this.mc7B2 == null) {
      this.mc7B2 = new MC_CLASS7B(32768);
    }

    return this.mc7B2;
  }

  public RenderPipelinePass1_21_2(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mc7B.MC_METHODdE();
    this.mc7B2.MC_METHODdE();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcdB = new MC_CLASSdB(this.mc7B, MC_CLASS0A.MC_FIELD0B, MC_CLASS_A.MC_FIELD$B);
      this.mcdB2 = new MC_CLASSdB(this.mc7B2, MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELD$B);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcdB = new MC_CLASSdB(this.mc7B, MC_CLASS0A.MC_FIELD0B, MC_CLASS_A.MC_FIELDtA);
      this.mcdB2 = new MC_CLASSdB(this.mc7B2, MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDtA);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcdB = new MC_CLASSdB(this.mc7B, MC_CLASS0A.MC_FIELD_B, MC_CLASS_A.MC_FIELDAC);
      } else {
        this.mcdB = new MC_CLASSdB(this.mc7B, MC_CLASS0A.MC_FIELD0B, MC_CLASS_A.MC_FIELDBC);
      }

      this.mcdB2 = new MC_CLASSdB(this.mc7B2, MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDAC);
    }

    this.initialized = true;
  }

  @Override
  public void tick() {
    this.initialized = false;
    this.reset4();
    this.mcdB = null;
    this.mcdB2 = null;
    this.mc7B2.MC_METHODdE();
    this.mc7B.MC_METHODdE();
    this.mc7B2.MC_METHODeE();
    this.mc7B.MC_METHODeE();
  }

  private void reset4() {
    if (this.mcgB != null) {
      this.mcgB.MC_METHODTG();
      this.mcgB = null;
    }

    if (this.mcgB2 != null) {
      this.mcgB2.MC_METHODTG();
      this.mcgB2 = null;
    }
  }

  @Override
  public void update() {
    if (this.initialized) {
      this.initialized = false;
      this.mcgB = this.mcdB.MC_METHODEE();
      this.mcgB2 = this.mcdB2.MC_METHODEE();
    }
  }

  @Override
  public void refresh() {
    if (this.initialized) {
      this.update();
    }

    if (this.mcgB != null) {
      MC_CLASSgB mcgB3 = this.mcgB;
      this.mcgB = null;
      if (super.packetReadBuffer.enabled) {
        MC_CLASSRA.MC_METHODFE(mcgB3);
      } else {
        Object value = DrawContextHelper.createObject();
        MC_CLASSAB.MC_METHODfE(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        DrawContextHelper.setObject4(PositionColorVertexFormat.buildObject());
        MC_CLASSRA.MC_METHODFE(mcgB3);
        DrawContextHelper.setObject4(value);
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcgB2 != null) {
      MC_CLASSgB mcgB22 = this.mcgB2;
      this.mcgB2 = null;
      MC_CLASSRA.MC_METHODFE(mcgB22);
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
          MC_CLASSwA.MC_METHODgE(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODiE(difference, difference2, difference3);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODiE(difference, difference2, difference3);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(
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
          MC_CLASSwA.MC_METHODgE(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(difference, difference2, difference3);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(difference, difference2, difference3);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSwA.MC_METHODgE(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(difference, difference2, difference3);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(count3, size3, length3, index3)
          .MC_METHODiE(difference, difference2, difference3);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count3, size3, length3, index3);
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
          MC_CLASSwA.MC_METHODgE(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(difference, difference2, difference3);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(difference, difference2, difference3);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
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
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue2, intValue3, intValue4)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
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
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(count2, size2, length2, index2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.initialized;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcdB2.MC_METHOD0D(floatValue, floatValue2, 0.0F).MC_METHODjE(floatValue3, floatValue4);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue3, floatValue4)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcdB2.MC_METHOD0D(floatValue, floatValue2, 0.0F);
    this.mcdB2.MC_METHOD0D(floatValue, floatValue4, 0.0F);
    this.mcdB2.MC_METHOD0D(floatValue3, floatValue4, 0.0F);
    this.mcdB2.MC_METHOD0D(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODjE(floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODjE(floatValue7, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODjE(floatValue7, floatValue8)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue5, floatValue8)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2.MC_METHOD0D(floatValue, floatValue2, 0.0F).MC_METHODjE(floatValue5, floatValue6);
    this.mcdB2.MC_METHOD0D(floatValue, floatValue4, 0.0F).MC_METHODjE(floatValue5, floatValue8);
    this.mcdB2.MC_METHOD0D(floatValue3, floatValue4, 0.0F).MC_METHODjE(floatValue7, floatValue8);
    this.mcdB2.MC_METHOD0D(floatValue3, floatValue2, 0.0F).MC_METHODjE(floatValue7, floatValue6);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODjE(floatValue5, floatValue8)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODjE(floatValue7, floatValue8)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODjE(floatValue7, floatValue6)
        .MC_METHODhE(intValue, intValue2, intValue3, intValue4);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODjE(floatValue5, floatValue8)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODjE(floatValue7, floatValue8)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODjE(floatValue7, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue5, intValue4, intValue3);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODjE(floatValue5, floatValue8)
        .MC_METHODhE(intValue, intValue5, intValue4, intValue3);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODjE(floatValue7, floatValue8)
        .MC_METHODhE(intValue2, intValue8, intValue7, intValue6);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODjE(floatValue7, floatValue6)
        .MC_METHODhE(intValue2, intValue8, intValue7, intValue6);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODjE(floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue5, intValue4, intValue3);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue4, 0.0F)
        .MC_METHODjE(floatValue5, floatValue8)
        .MC_METHODhE(intValue2, intValue8, intValue7, intValue6);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODjE(floatValue7, floatValue8)
        .MC_METHODhE(intValue2, intValue8, intValue7, intValue6);
    this.mcdB2
        .MC_METHOD0D(floatValue3, floatValue2, 0.0F)
        .MC_METHODjE(floatValue7, floatValue6)
        .MC_METHODhE(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSwA.MC_METHODgE(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(difference, difference2, difference3);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(difference, difference2, difference3);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 0.0F, 1.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(1.0F, 0.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(0.0F, 1.0F, 0.0F);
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
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSwA.MC_METHODgE(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcdB
          .MC_METHOD0D(floatValue, floatValue2, 0.0F)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(difference, difference2, 0.0F);
      this.mcdB
          .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
          .MC_METHODhE(intValue, intValue4, intValue3, intValue2)
          .MC_METHODiE(difference, difference2, 0.0F);
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcdB
        .MC_METHOD0D(floatValue, floatValue2, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB
        .MC_METHOD0D(floatValue3, floatValue4, 0.0F)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue5)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue5)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue5)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue5)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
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
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue3)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue4, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue5, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
    this.mcdB2
        .MC_METHOD0D(floatValue, floatValue2, floatValue6)
        .MC_METHODhE(intValue, intValue4, intValue3, intValue2);
  }
}
