package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.shader.PositionColorVertexFormat;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSbC;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSvB;

public class RenderPipelinePass1_21 extends RenderPipelinePass {
  private MC_CLASSbC mcbC = (MC_CLASSbC) this.getObject();
  private MC_CLASSbC mcbC2 = (MC_CLASSbC) this.readObject();
  private MC_CLASSIC mcIC;
  private MC_CLASSIC mcIC2;
  public MC_CLASSKC mcKC;
  public MC_CLASSKC mcKC2;
  private boolean initialized;

  @Override
  public Object getObject() {
    if (this.mcbC == null) {
      this.mcbC = new MC_CLASSbC(32768);
    }

    return this.mcbC;
  }

  @Override
  public Object readObject() {
    if (this.mcbC2 == null) {
      this.mcbC2 = new MC_CLASSbC(32768);
    }

    return this.mcbC2;
  }

  public RenderPipelinePass1_21(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mcbC.MC_METHODIF();
    this.mcbC2.MC_METHODIF();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcIC = new MC_CLASSIC(this.mcbC, MC_CLASS5A.MC_FIELDCC, MC_CLASS7A.MC_FIELDDC);
      this.mcIC2 = new MC_CLASSIC(this.mcbC2, MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDDC);
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcIC = new MC_CLASSIC(this.mcbC, MC_CLASS5A.MC_FIELDCC, MC_CLASS7A.MC_FIELDkA);
      this.mcIC2 = new MC_CLASSIC(this.mcbC2, MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA);
    } else {
      if (super.packetReadBuffer.enabled) {
        this.mcIC = new MC_CLASSIC(this.mcbC, MC_CLASS5A.MC_FIELDEC, MC_CLASS7A.MC_FIELDFC);
      } else {
        this.mcIC = new MC_CLASSIC(this.mcbC, MC_CLASS5A.MC_FIELDCC, MC_CLASS7A.MC_FIELDGC);
      }

      this.mcIC2 = new MC_CLASSIC(this.mcbC2, MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDFC);
    }

    this.initialized = true;
  }

  @Override
  public void tick() {
    this.initialized = false;
    this.reset4();
    this.mcIC = null;
    this.mcIC2 = null;
    this.mcbC2.MC_METHODIF();
    this.mcbC.MC_METHODIF();
    this.mcbC2.MC_METHODJF();
    this.mcbC.MC_METHODJF();
  }

  private void reset4() {
    if (this.mcKC != null) {
      this.mcKC.MC_METHOD0G();
      this.mcKC = null;
    }

    if (this.mcKC2 != null) {
      this.mcKC2.MC_METHOD0G();
      this.mcKC2 = null;
    }
  }

  @Override
  public void update() {
    if (this.initialized) {
      this.initialized = false;
      this.mcKC = this.mcIC.MC_METHOD1E();
      this.mcKC2 = this.mcIC2.MC_METHOD1E();
    }
  }

  @Override
  public void refresh() {
    if (this.initialized) {
      this.update();
    }

    if (this.mcKC != null) {
      MC_CLASSKC mcKC3 = this.mcKC;
      this.mcKC = null;
      if (super.packetReadBuffer.enabled) {
        MC_CLASSjB.MC_METHOD2E(mcKC3);
      } else {
        Object value = DrawContextHelper.createObject();
        MC_CLASS2A.MC_METHODKF(2.0F);
        super.tesselatorHelper.reset7();
        super.tesselatorHelper.reset8();
        DrawContextHelper.setObject4(PositionColorVertexFormat.buildObject());
        MC_CLASSjB.MC_METHOD2E(mcKC3);
        DrawContextHelper.setObject4(value);
        super.tesselatorHelper.reset7();
      }
    }

    if (this.mcKC2 != null) {
      MC_CLASSKC mcKC22 = this.mcKC2;
      this.mcKC2 = null;
      MC_CLASSjB.MC_METHOD2E(mcKC22);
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
          MC_CLASSvB.MC_METHODLF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODNF(difference, difference2, difference3);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODNF(difference, difference2, difference3);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(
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
          MC_CLASSvB.MC_METHODLF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(difference, difference2, difference3);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(difference, difference2, difference3);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSvB.MC_METHODLF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(difference, difference2, difference3);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(count3, size3, length3, index3)
          .MC_METHODNF(difference, difference2, difference3);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count3, size3, length3, index3);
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
          MC_CLASSvB.MC_METHODLF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(difference, difference2, difference3);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(difference, difference2, difference3);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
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
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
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
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue2, intValue3, intValue4)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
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
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(count2, size2, length2, index2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.initialized;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcIC2.MC_METHODtE(floatValue, floatValue2, 0.0F).MC_METHODOF(floatValue3, floatValue4);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue3, floatValue4)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcIC2.MC_METHODtE(floatValue, floatValue2, 0.0F);
    this.mcIC2.MC_METHODtE(floatValue, floatValue4, 0.0F);
    this.mcIC2.MC_METHODtE(floatValue3, floatValue4, 0.0F);
    this.mcIC2.MC_METHODtE(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODOF(floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODOF(floatValue7, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODOF(floatValue7, floatValue8)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue5, floatValue8)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2.MC_METHODtE(floatValue, floatValue2, 0.0F).MC_METHODOF(floatValue5, floatValue6);
    this.mcIC2.MC_METHODtE(floatValue, floatValue4, 0.0F).MC_METHODOF(floatValue5, floatValue8);
    this.mcIC2.MC_METHODtE(floatValue3, floatValue4, 0.0F).MC_METHODOF(floatValue7, floatValue8);
    this.mcIC2.MC_METHODtE(floatValue3, floatValue2, 0.0F).MC_METHODOF(floatValue7, floatValue6);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODOF(floatValue5, floatValue8)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODOF(floatValue7, floatValue8)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODOF(floatValue7, floatValue6)
        .MC_METHODMF(intValue, intValue2, intValue3, intValue4);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODOF(floatValue5, floatValue8)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODOF(floatValue7, floatValue8)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODOF(floatValue7, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue5, intValue4, intValue3);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODOF(floatValue5, floatValue8)
        .MC_METHODMF(intValue, intValue5, intValue4, intValue3);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODOF(floatValue7, floatValue8)
        .MC_METHODMF(intValue2, intValue8, intValue7, intValue6);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODOF(floatValue7, floatValue6)
        .MC_METHODMF(intValue2, intValue8, intValue7, intValue6);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODOF(floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue5, intValue4, intValue3);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue4, 0.0F)
        .MC_METHODOF(floatValue5, floatValue8)
        .MC_METHODMF(intValue2, intValue8, intValue7, intValue6);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODOF(floatValue7, floatValue8)
        .MC_METHODMF(intValue2, intValue8, intValue7, intValue6);
    this.mcIC2
        .MC_METHODtE(floatValue3, floatValue2, 0.0F)
        .MC_METHODOF(floatValue7, floatValue6)
        .MC_METHODMF(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSvB.MC_METHODLF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(difference, difference2, difference3);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(difference, difference2, difference3);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 0.0F, 1.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(1.0F, 0.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue3)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue2, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue4, floatValue5, floatValue6)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(0.0F, 1.0F, 0.0F);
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
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSvB.MC_METHODLF(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcIC
          .MC_METHODtE(floatValue, floatValue2, 0.0F)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(difference, difference2, 0.0F);
      this.mcIC
          .MC_METHODtE(floatValue3, floatValue4, 0.0F)
          .MC_METHODMF(intValue, intValue4, intValue3, intValue2)
          .MC_METHODNF(difference, difference2, 0.0F);
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcIC
        .MC_METHODtE(floatValue, floatValue2, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC
        .MC_METHODtE(floatValue3, floatValue4, 0.0F)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue5)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue5)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue5)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue5)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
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
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue3)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue4, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue5, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
    this.mcIC2
        .MC_METHODtE(floatValue, floatValue2, floatValue6)
        .MC_METHODMF(intValue, intValue4, intValue3, intValue2);
  }
}
