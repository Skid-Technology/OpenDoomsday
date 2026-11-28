package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.matrix.PoseStack26_2;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.PacketReadBuffer;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSME;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOE;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSaD;
import net.minecraft.obf.MC_CLASSbC;
import net.minecraft.obf.MC_CLASSkD;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderPipelinePass26_2 extends RenderPipelinePass {
  private MC_CLASSME mcME = (MC_CLASSME) this.getObject();
  private MC_CLASSME mcME2 = (MC_CLASSME) this.readObject();
  private MC_CLASSvB mcvB;
  private MC_CLASSvB mcvB2;
  private final boolean initialized;
  private float yaw = 1.0F;
  private MC_CLASSbC mcbC;
  public MC_CLASSLD mcLD;
  public MC_CLASSLD mcLD2;
  private MC_CLASSWC mcWC = (MC_CLASSWC) PoseStackProvider.getObject6();
  private MC_CLASSWC mcWC2 = (MC_CLASSWC) PoseStackProvider.getObject7();
  private boolean running;

  @Override
  public Object getObject() {
    if (this.mcME == null) {
      this.mcME = new MC_CLASSME(32768);
    }

    return this.mcME;
  }

  @Override
  public Object readObject() {
    if (this.mcME2 == null) {
      this.mcME2 = new MC_CLASSME(32768);
    }

    return this.mcME2;
  }

  private void execute26() {
    if (this.mcWC2 == PoseStack26_2.MC_WC15) {
      this.mcvB.MC_METHODEF(this.yaw);
    }
  }

  @Override
  public void setFloat(float yaw2) {
    if (this.initialized) {
      this.yaw = yaw2;
    } else {
      super.setFloat(yaw2);
    }
  }

  @Override
  public float getFloat() {
    return this.initialized ? this.yaw : super.getFloat();
  }

  public RenderPipelinePass26_2(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
    this.initialized = RenderBackend.isActive();
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mcME.MC_METHODFF();
    this.mcME2.MC_METHODFF();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcvB = new MC_CLASSvB(this.mcME, MC_CLASS7C.MC_FIELDSC, MC_CLASSKD.MC_FIELDKC);
      this.mcvB2 = new MC_CLASSvB(this.mcME2, MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDKC);
      this.mcWC = (MC_CLASSWC) PoseStackProvider.getObject5();
      this.mcWC2 = (MC_CLASSWC) PoseStackProvider.getObject9();
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6
        || super.vertexAttributeModes == VertexAttributeMode.VALUES5) {
      this.mcvB = new MC_CLASSvB(this.mcME, MC_CLASS7C.MC_FIELDSC, MC_CLASSKD.MC_FIELDwB);
      this.mcvB2 = new MC_CLASSvB(this.mcME2, MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDwB);
      this.mcWC = (MC_CLASSWC) PoseStackProvider.getObject8();
      this.mcWC2 = (MC_CLASSWC) PoseStackProvider.getObject7();
    } else {
      this.mcWC = (MC_CLASSWC) PoseStackProvider.getObject6();
      this.mcWC2 = (MC_CLASSWC) PoseStackProvider.getObject7();
      if (this.initialized) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
        this.mcWC2 = PoseStack26_2.MC_WC15;
        this.mcvB = new MC_CLASSvB(this.mcME, MC_CLASS7C.MC_FIELDSC, MC_CLASSKD.MC_FIELDRC);
      } else if (super.packetReadBuffer.enabled) {
        this.mcvB = new MC_CLASSvB(this.mcME, MC_CLASS7C.MC_FIELDNC, MC_CLASSKD.MC_FIELDJC);
      } else {
        this.mcvB = new MC_CLASSvB(this.mcME, MC_CLASS7C.MC_FIELDSC, MC_CLASSKD.MC_FIELDjC);
      }

      this.mcvB2 = new MC_CLASSvB(this.mcME2, MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDJC);
    }

    this.running = true;
  }

  @Override
  public void tick() {
    this.running = false;
    this.reset4();
    if (this.mcbC != null) {
      this.mcbC.MC_METHODGF();
      this.mcbC = null;
    }

    this.mcvB = null;
    this.mcvB2 = null;
    this.mcME2.MC_METHODFF();
    this.mcME.MC_METHODFF();
    this.mcME2.MC_METHODCF();
    this.mcME.MC_METHODCF();
  }

  private void reset4() {
    if (this.mcLD != null) {
      this.mcLD.MC_METHODbC();
      this.mcLD = null;
    }

    if (this.mcLD2 != null) {
      this.mcLD2.MC_METHODbC();
      this.mcLD2 = null;
    }
  }

  @Override
  public void update() {
    if (this.running) {
      this.running = false;
      this.mcLD = this.mcvB.MC_METHOD1C();
      this.mcLD2 = this.mcvB2.MC_METHOD1C();
    }
  }

  @Override
  public void refresh() {
    if (this.running) {
      this.update();
    }

    if (this.mcLD != null) {
      MC_CLASSLD mcLD3 = this.mcLD;
      this.mcLD = null;
      this.applyMcLD(mcLD3, this.mcWC2);
    }

    if (this.mcLD2 != null) {
      MC_CLASSLD mcLD22 = this.mcLD2;
      this.mcLD2 = null;
      this.applyMcLD(mcLD22, this.mcWC);
    }
  }

  public void applyMcLD(MC_CLASSLD meshData, MC_CLASSWC renderPipeline) {
    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASS0C gpuBufferSlice =
          (MC_CLASS0C)
              DrawContextHelper.computeObject(
                  Vec3dAccess.getObject18(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASS4C mc4C =
          GlFramebufferPool1_21_5.createMc4C(renderPipeline.MC_METHODRC(0), meshData.MC_METHODSC());
      MC_CLASS4C buffer;
      C c;
      if (meshData.MC_METHOD2C() == null) {
        MC_CLASS8C sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASS2C.MC_METHODqB(meshData.MC_METHODTC().MC_METHOD3C()))
                .MC_METHODrB(meshData.MC_METHODTC().MC_METHODUC());
        c = sequentialBuffer.MC_METHOD1B();
      } else {
        buffer =
            GlFramebufferPool1_21_5.computeMc4C(
                renderPipeline.MC_METHODRC(0), meshData.MC_METHOD2C());
        c = meshData.MC_METHODTC().MC_METHOD4C();
      }

      MC_CLASSIB renderTarget = (MC_CLASSIB) Vec3dAccess.getObject12();
      if (this.initialized) {
        DynamicTexture.getDynamicTexture().execute();
        if (this.mcbC == null && renderPipeline == PoseStack26_2.MC_WC15) {
          MC_CLASS0C shaderFog = MC_CLASS2C.MC_METHODHF();
          this.mcbC = new MC_CLASSbC();
          MC_CLASS2C.MC_METHODIF(shaderFog);
        }
      }

      Throwable exception = null;

      {
        MC_CLASS9C renderPass =
            MC_CLASS2C.MC_METHODjB()
                .MC_METHODkB()
                .MC_METHODuB(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODsB(),
                    Optional.empty(),
                    renderTarget.MC_FIELDaB ? renderTarget.MC_METHODtB() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODvB(renderPipeline);
          MC_CLASSaD scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASS2C.MC_METHOD5C()).MC_METHOD6C()) {
            renderPass.MC_METHODZC(
                scissorStateForRenderTypeDraws.MC_METHOD7C(),
                scissorStateForRenderTypeDraws.MC_METHOD8C(),
                scissorStateForRenderTypeDraws.MC_METHOD9C(),
                scissorStateForRenderTypeDraws.MC_METHOD0C());
          }

          MC_CLASS2C.MC_METHODwB(renderPass);
          renderPass.MC_METHODYC("DynamicTransforms", gpuBufferSlice);
          if (renderPipeline == PoseStack26_2.MC_WC15) {
            renderPass.MC_METHODYC(
                StringTable.STR_FOG.readString(), this.mcbC.MC_METHODJF(MC_CLASSOE.MC_FIELDkC));
          }

          renderPass.MC_METHODzB(0, mc4C.MC_METHODyB());
          MC_CLASSNB vertexFormatBinding;
          if (this.initialized
              && ((vertexFormatBinding = renderPipeline.MC_METHODRC(0)) == MC_CLASSKD.MC_FIELDKC
                  || vertexFormatBinding == MC_CLASSKD.MC_FIELDwB)) {
            DrawContextHelper.updateObject(renderPass);
          }

          renderPass.MC_METHOD2B(buffer, c);
          renderPass.MC_METHOD3B(meshData.MC_METHODTC().MC_METHODUC(), 1, 0, 0, 0);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD4B();
          }
        }
      }
    } catch (Throwable exception2) {
      if (meshData != null) {
        try {
          meshData.MC_METHODbC();
        } catch (Throwable exception3) {
          exception2.addSuppressed(exception3);
        }
      }

      throw exception2;
    }

    if (meshData != null) {
      meshData.MC_METHODbC();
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
          MC_CLASSkD.MC_METHODKF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(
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
          MC_CLASSkD.MC_METHODKF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSkD.MC_METHODKF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(count3, size3, length3, index3)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count3, size3, length3, index3);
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
          MC_CLASSkD.MC_METHODKF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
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
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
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
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue2, intValue3, intValue4)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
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
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(count2, size2, length2, index2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.running;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcvB2.MC_METHODNC(floatValue, floatValue2, 0.0F).MC_METHODOC(floatValue3, floatValue4);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue3, floatValue4)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcvB2.MC_METHODNC(floatValue, floatValue2, 0.0F);
    this.mcvB2.MC_METHODNC(floatValue, floatValue4, 0.0F);
    this.mcvB2.MC_METHODNC(floatValue3, floatValue4, 0.0F);
    this.mcvB2.MC_METHODNC(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODOC(floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODOC(floatValue7, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODOC(floatValue7, floatValue8)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue5, floatValue8)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2.MC_METHODNC(floatValue, floatValue2, 0.0F).MC_METHODOC(floatValue5, floatValue6);
    this.mcvB2.MC_METHODNC(floatValue, floatValue4, 0.0F).MC_METHODOC(floatValue5, floatValue8);
    this.mcvB2.MC_METHODNC(floatValue3, floatValue4, 0.0F).MC_METHODOC(floatValue7, floatValue8);
    this.mcvB2.MC_METHODNC(floatValue3, floatValue2, 0.0F).MC_METHODOC(floatValue7, floatValue6);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODOC(floatValue5, floatValue8)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODOC(floatValue7, floatValue8)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODOC(floatValue7, floatValue6)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODOC(floatValue5, floatValue8)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODOC(floatValue7, floatValue8)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODOC(floatValue7, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue5, intValue4, intValue3);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODOC(floatValue5, floatValue8)
        .MC_METHODPC(intValue, intValue5, intValue4, intValue3);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODOC(floatValue7, floatValue8)
        .MC_METHODPC(intValue2, intValue8, intValue7, intValue6);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODOC(floatValue7, floatValue6)
        .MC_METHODPC(intValue2, intValue8, intValue7, intValue6);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODOC(floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue5, intValue4, intValue3);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue4, 0.0F)
        .MC_METHODOC(floatValue5, floatValue8)
        .MC_METHODPC(intValue2, intValue8, intValue7, intValue6);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODOC(floatValue7, floatValue8)
        .MC_METHODPC(intValue2, intValue8, intValue7, intValue6);
    this.mcvB2
        .MC_METHODNC(floatValue3, floatValue2, 0.0F)
        .MC_METHODOC(floatValue7, floatValue6)
        .MC_METHODPC(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSkD.MC_METHODKF(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(difference, difference2, difference3);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue3)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue2, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue4, floatValue5, floatValue6)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(0.0F, 1.0F, 0.0F);
      this.execute26();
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
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSkD.MC_METHODKF(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcvB
          .MC_METHODNC(floatValue, floatValue2, 0.0F)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(difference, difference2, 0.0F);
      this.execute26();
      this.mcvB
          .MC_METHODNC(floatValue3, floatValue4, 0.0F)
          .MC_METHODPC(intValue, intValue4, intValue3, intValue2)
          .MC_METHODLF(difference, difference2, 0.0F);
      this.execute26();
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcvB
        .MC_METHODNC(floatValue, floatValue2, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB
        .MC_METHODNC(floatValue3, floatValue4, 0.0F)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue5)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue5)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue5)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue5)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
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
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue3)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue4, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue5, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
    this.mcvB2
        .MC_METHODNC(floatValue, floatValue2, floatValue6)
        .MC_METHODPC(intValue, intValue4, intValue3, intValue2);
  }
}
