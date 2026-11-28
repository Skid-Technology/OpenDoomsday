package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStack1_21_5;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.io.PacketReadBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTA;

public class RenderPipelinePass1_21_5 extends RenderPipelinePass {
  private MC_CLASSAA mcAA2 = (MC_CLASSAA) this.getObject();
  private MC_CLASSAA mcAA3 = (MC_CLASSAA) this.readObject();
  private MC_CLASSBA mcBA;
  private MC_CLASSBA mcBA2;
  public MC_CLASSCA mcCA;
  public MC_CLASSCA mcCA2;
  private MC_CLASSDA mcDA = PoseStack1_21_5.MC_DA2;
  private MC_CLASSDA mcDA2 = PoseStack1_21_5.MC_DA13;
  private boolean initialized;

  @Override
  public Object getObject() {
    if (this.mcAA2 == null) {
      this.mcAA2 = new MC_CLASSAA(32768);
    }

    return this.mcAA2;
  }

  @Override
  public Object readObject() {
    if (this.mcAA3 == null) {
      this.mcAA3 = new MC_CLASSAA(32768);
    }

    return this.mcAA3;
  }

  public RenderPipelinePass1_21_5(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mcAA2.MC_METHODAA();
    this.mcAA3.MC_METHODAA();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcBA = new MC_CLASSBA(this.mcAA2, MC_CLASSEA.MC_FIELDAA, MC_CLASSGA.MC_FIELDBA);
      this.mcBA2 = new MC_CLASSBA(this.mcAA3, MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDBA);
      this.mcDA = PoseStack1_21_5.MC_DA3;
      this.mcDA2 = PoseStack1_21_5.MC_DA14;
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6) {
      this.mcBA = new MC_CLASSBA(this.mcAA2, MC_CLASSEA.MC_FIELDAA, MC_CLASSGA.MC_FIELDDA);
      this.mcBA2 = new MC_CLASSBA(this.mcAA3, MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA);
      this.mcDA = PoseStack1_21_5.MC_DA;
      this.mcDA2 = PoseStack1_21_5.MC_DA13;
    } else {
      this.mcDA = PoseStack1_21_5.MC_DA2;
      this.mcDA2 = PoseStack1_21_5.MC_DA13;
      if (super.packetReadBuffer.enabled) {
        this.mcBA = new MC_CLASSBA(this.mcAA2, MC_CLASSEA.MC_FIELDEA, MC_CLASSGA.MC_FIELDFA);
      } else {
        this.mcBA = new MC_CLASSBA(this.mcAA2, MC_CLASSEA.MC_FIELDAA, MC_CLASSGA.MC_FIELDGA);
      }

      this.mcBA2 = new MC_CLASSBA(this.mcAA3, MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDFA);
    }

    this.initialized = true;
  }

  @Override
  public void tick() {
    this.initialized = false;
    this.reset4();
    this.mcBA = null;
    this.mcBA2 = null;
    this.mcAA3.MC_METHODAA();
    this.mcAA2.MC_METHODAA();
    this.mcAA3.MC_METHODBA();
    this.mcAA2.MC_METHODBA();
  }

  private void reset4() {
    if (this.mcCA != null) {
      this.mcCA.MC_METHODfA();
      this.mcCA = null;
    }

    if (this.mcCA2 != null) {
      this.mcCA2.MC_METHODfA();
      this.mcCA2 = null;
    }
  }

  @Override
  public void update() {
    if (this.initialized) {
      this.initialized = false;
      this.mcCA = this.mcBA.MC_METHODCA();
      this.mcCA2 = this.mcBA2.MC_METHODCA();
    }
  }

  @Override
  public void refresh() {
    if (this.initialized) {
      this.update();
    }

    if (this.mcCA != null) {
      MC_CLASSCA mcCA3 = this.mcCA;
      this.mcCA = null;
      this.applyMcCA(mcCA3, this.mcDA2);
    }

    if (this.mcCA2 != null) {
      MC_CLASSCA mcCA22 = this.mcCA2;
      this.mcCA2 = null;
      this.applyMcCA(mcCA22, this.mcDA);
    }
  }

  private void applyMcCA(MC_CLASSCA meshData, MC_CLASSDA renderPipeline) {
    try {
      MC_CLASSHA gpuBuffer = renderPipeline.MC_METHODDA().MC_METHODFA(meshData.MC_METHODEA());
      MC_CLASSHA buffer;
      MC_CLASSLA indexType;
      if (meshData.MC_METHODGA() == null) {
        MC_CLASSJA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKA.MC_METHODJA(meshData.MC_METHODHA().MC_METHODIA()))
                .MC_METHODLA(meshData.MC_METHODHA().MC_METHODKA());
        indexType = sequentialBuffer.MC_METHODMA();
      } else {
        buffer = renderPipeline.MC_METHODDA().MC_METHODNA(meshData.MC_METHODGA());
        indexType = meshData.MC_METHODHA().MC_METHODOA();
      }

      MC_CLASSNA mainRenderTarget = MC_CLASSMA.MC_METHODPA().MC_METHODQA();
      Throwable exception = null;

      {
        MC_CLASSRA renderPass =
            MC_CLASSKA
                .MC_METHODRA()
                .MC_METHODSA()
                .MC_METHODVA(
                    mainRenderTarget.MC_METHODTA(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELDHA ? mainRenderTarget.MC_METHODUA() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODWA(renderPipeline);
          renderPass.MC_METHODXA(0, gpuBuffer);
          if (MC_CLASSKA.MC_FIELDIA.MC_METHODYA()) {
            renderPass.MC_METHODZA(MC_CLASSKA.MC_FIELDIA);
          }

          MC_CLASSQA shaderTexture;
          if ((shaderTexture = MC_CLASSKA.MC_METHODaA(0)) != null) {
            renderPass.MC_METHODbA("Sampler0", shaderTexture);
          }

          renderPass.MC_METHODcA(buffer, indexType);
          renderPass.MC_METHODdA(0, meshData.MC_METHODHA().MC_METHODKA());
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODeA();
          }
        }
      }
    } catch (Throwable exception2) {
      if (meshData != null) {
        try {
          meshData.MC_METHODfA();
        } catch (Throwable exception3) {
          exception2.addSuppressed(exception3);
        }
      }

      throw exception2;
    }

    if (meshData != null) {
      meshData.MC_METHODfA();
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
          MC_CLASSTA.MC_METHODgA(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODjA(difference, difference2, difference3);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODjA(difference, difference2, difference3);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(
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
          MC_CLASSTA.MC_METHODgA(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(difference, difference2, difference3);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(difference, difference2, difference3);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSTA.MC_METHODgA(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(difference, difference2, difference3);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(count3, size3, length3, index3)
          .MC_METHODjA(difference, difference2, difference3);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count3, size3, length3, index3);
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
          MC_CLASSTA.MC_METHODgA(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(difference, difference2, difference3);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(difference, difference2, difference3);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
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
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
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
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue2, intValue3, intValue4)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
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
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(count2, size2, length2, index2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.initialized;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcBA2.MC_METHODhA(floatValue, floatValue2, 0.0F).MC_METHODkA(floatValue3, floatValue4);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue3, floatValue4)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcBA2.MC_METHODhA(floatValue, floatValue2, 0.0F);
    this.mcBA2.MC_METHODhA(floatValue, floatValue4, 0.0F);
    this.mcBA2.MC_METHODhA(floatValue3, floatValue4, 0.0F);
    this.mcBA2.MC_METHODhA(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODkA(floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODkA(floatValue7, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODkA(floatValue7, floatValue8)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue5, floatValue8)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2.MC_METHODhA(floatValue, floatValue2, 0.0F).MC_METHODkA(floatValue5, floatValue6);
    this.mcBA2.MC_METHODhA(floatValue, floatValue4, 0.0F).MC_METHODkA(floatValue5, floatValue8);
    this.mcBA2.MC_METHODhA(floatValue3, floatValue4, 0.0F).MC_METHODkA(floatValue7, floatValue8);
    this.mcBA2.MC_METHODhA(floatValue3, floatValue2, 0.0F).MC_METHODkA(floatValue7, floatValue6);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODkA(floatValue5, floatValue8)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODkA(floatValue7, floatValue8)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODkA(floatValue7, floatValue6)
        .MC_METHODiA(intValue, intValue2, intValue3, intValue4);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODkA(floatValue5, floatValue8)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODkA(floatValue7, floatValue8)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODkA(floatValue7, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue5, intValue4, intValue3);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODkA(floatValue5, floatValue8)
        .MC_METHODiA(intValue, intValue5, intValue4, intValue3);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODkA(floatValue7, floatValue8)
        .MC_METHODiA(intValue2, intValue8, intValue7, intValue6);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODkA(floatValue7, floatValue6)
        .MC_METHODiA(intValue2, intValue8, intValue7, intValue6);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODkA(floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue5, intValue4, intValue3);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue4, 0.0F)
        .MC_METHODkA(floatValue5, floatValue8)
        .MC_METHODiA(intValue2, intValue8, intValue7, intValue6);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODkA(floatValue7, floatValue8)
        .MC_METHODiA(intValue2, intValue8, intValue7, intValue6);
    this.mcBA2
        .MC_METHODhA(floatValue3, floatValue2, 0.0F)
        .MC_METHODkA(floatValue7, floatValue6)
        .MC_METHODiA(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSTA.MC_METHODgA(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(difference, difference2, difference3);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(difference, difference2, difference3);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 0.0F, 1.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(1.0F, 0.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue3)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue2, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue4, floatValue5, floatValue6)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(0.0F, 1.0F, 0.0F);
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
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSTA.MC_METHODgA(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcBA
          .MC_METHODhA(floatValue, floatValue2, 0.0F)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(difference, difference2, 0.0F);
      this.mcBA
          .MC_METHODhA(floatValue3, floatValue4, 0.0F)
          .MC_METHODiA(intValue, intValue4, intValue3, intValue2)
          .MC_METHODjA(difference, difference2, 0.0F);
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcBA
        .MC_METHODhA(floatValue, floatValue2, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA
        .MC_METHODhA(floatValue3, floatValue4, 0.0F)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue5)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue5)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue5)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue5)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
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
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue3)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue4, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue5, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
    this.mcBA2
        .MC_METHODhA(floatValue, floatValue2, floatValue6)
        .MC_METHODiA(intValue, intValue4, intValue3, intValue2);
  }
}
