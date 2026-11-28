package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.matrix.PoseStack26_3;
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
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSGJ;
import net.minecraft.obf.MC_CLASSIJ;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSUF;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSfG;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSwB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderPipelinePass26_3 extends RenderPipelinePass {
  private MC_CLASSGJ mcGJ = (MC_CLASSGJ) this.getObject();
  private MC_CLASSGJ mcGJ2 = (MC_CLASSGJ) this.readObject();
  private MC_CLASSwB mcwB;
  private MC_CLASSwB mcwB2;
  private final boolean initialized;
  private float yaw = 1.0F;
  private MC_CLASScC mccC;
  public MC_CLASShF mchF;
  public MC_CLASShF mchF2;
  private MC_CLASSXC mcXC = (MC_CLASSXC) PoseStackProvider.getObject6();
  private MC_CLASSXC mcXC2 = (MC_CLASSXC) PoseStackProvider.getObject7();
  private boolean running;

  @Override
  public Object getObject() {
    if (this.mcGJ == null) {
      this.mcGJ = new MC_CLASSGJ(32768);
    }

    return this.mcGJ;
  }

  @Override
  public Object readObject() {
    if (this.mcGJ2 == null) {
      this.mcGJ2 = new MC_CLASSGJ(32768);
    }

    return this.mcGJ2;
  }

  private void execute26() {
    if (this.mcXC2 == PoseStack26_3.MC_XC15) {
      this.mcwB.MC_METHODKT(this.yaw);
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

  public RenderPipelinePass26_3(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
    this.initialized = RenderBackend.isActive();
  }

  @Override
  public void execute() {
    super.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
    this.reset4();
    this.mcGJ.MC_METHODLT();
    this.mcGJ2.MC_METHODLT();
    if (super.vertexAttributeModes == VertexAttributeMode.VALUES4) {
      this.mcwB = new MC_CLASSwB(this.mcGJ, MC_CLASSPF.MC_FIELDQH, MC_CLASSgF.MC_FIELDIH);
      this.mcwB2 = new MC_CLASSwB(this.mcGJ2, MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDIH);
      this.mcXC = (MC_CLASSXC) PoseStackProvider.getObject5();
      this.mcXC2 = (MC_CLASSXC) PoseStackProvider.getObject9();
    } else if (super.vertexAttributeModes == VertexAttributeMode.VALUES6
        || super.vertexAttributeModes == VertexAttributeMode.VALUES5) {
      this.mcwB = new MC_CLASSwB(this.mcGJ, MC_CLASSPF.MC_FIELDQH, MC_CLASSgF.MC_FIELDRE);
      this.mcwB2 = new MC_CLASSwB(this.mcGJ2, MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE);
      this.mcXC = (MC_CLASSXC) PoseStackProvider.getObject8();
      this.mcXC2 = (MC_CLASSXC) PoseStackProvider.getObject7();
    } else {
      this.mcXC = (MC_CLASSXC) PoseStackProvider.getObject6();
      this.mcXC2 = (MC_CLASSXC) PoseStackProvider.getObject7();
      if (this.initialized) {
        super.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
        this.mcXC2 = PoseStack26_3.MC_XC15;
        this.mcwB = new MC_CLASSwB(this.mcGJ, MC_CLASSPF.MC_FIELDQH, MC_CLASSgF.MC_FIELDPH);
      } else if (super.packetReadBuffer.enabled) {
        this.mcwB = new MC_CLASSwB(this.mcGJ, MC_CLASSPF.MC_FIELDKH, MC_CLASSgF.MC_FIELDHH);
      } else {
        this.mcwB = new MC_CLASSwB(this.mcGJ, MC_CLASSPF.MC_FIELDQH, MC_CLASSgF.MC_FIELDLK);
      }

      this.mcwB2 = new MC_CLASSwB(this.mcGJ2, MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDHH);
    }

    this.running = true;
  }

  @Override
  public void tick() {
    this.running = false;
    this.reset4();
    if (this.mccC != null) {
      this.mccC.MC_METHODMT();
      this.mccC = null;
    }

    this.mcwB = null;
    this.mcwB2 = null;
    this.mcGJ2.MC_METHODLT();
    this.mcGJ.MC_METHODLT();
    this.mcGJ2.MC_METHODIT();
    this.mcGJ.MC_METHODIT();
  }

  private void reset4() {
    if (this.mchF != null) {
      this.mchF.MC_METHODlJ();
      this.mchF = null;
    }

    if (this.mchF2 != null) {
      this.mchF2.MC_METHODlJ();
      this.mchF2 = null;
    }
  }

  @Override
  public void update() {
    if (this.running) {
      this.running = false;
      this.mchF = this.mcwB.MC_METHODkL();
      this.mchF2 = this.mcwB2.MC_METHODkL();
    }
  }

  @Override
  public void refresh() {
    if (this.running) {
      this.update();
    }

    if (this.mchF != null) {
      MC_CLASShF mchF3 = this.mchF;
      this.mchF = null;
      this.applyMchF(mchF3, this.mcXC2);
    }

    if (this.mchF2 != null) {
      MC_CLASShF mchF22 = this.mchF2;
      this.mchF2 = null;
      this.applyMchF(mchF22, this.mcXC);
    }
  }

  public void applyMchF(MC_CLASShF meshData, MC_CLASSXC renderPipeline) {
    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSTF gpuBufferSlice =
          (MC_CLASSTF)
              DrawContextHelper.computeObject(
                  Vec3dAccess.getObject18(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSMF mcMF =
          GlFramebufferPool26_1.createMcMF(renderPipeline.MC_METHODbJ(0), meshData.MC_METHODcJ());
      MC_CLASSMF buffer;
      MC_CLASSUF indexType;
      if (meshData.MC_METHODlL() == null) {
        MC_CLASSQF sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKF.MC_METHODrI(meshData.MC_METHODdJ().MC_METHODmL()))
                .MC_METHODsI(meshData.MC_METHODdJ().MC_METHODeJ());
        indexType = sequentialBuffer.MC_METHOD4I();
      } else {
        buffer =
            GlFramebufferPool26_1.computeMcMF(
                renderPipeline.MC_METHODbJ(0), meshData.MC_METHODlL());
        indexType = meshData.MC_METHODdJ().MC_METHODnL();
      }

      MC_CLASSJB renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12();
      if (this.initialized) {
        DynamicTexture.getDynamicTexture().execute();
        if (this.mccC == null && renderPipeline == PoseStack26_3.MC_XC15) {
          MC_CLASSTF shaderFog = MC_CLASSKF.MC_METHODNT();
          this.mccC = new MC_CLASScC();
          MC_CLASSKF.MC_METHODOT(shaderFog);
        }
      }

      Throwable exception = null;

      {
        MC_CLASSRF renderPass =
            MC_CLASSKF.MC_METHODkI()
                .MC_METHODlI()
                .MC_METHODwI(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODtI(),
                    Optional.empty(),
                    renderTarget.MC_METHODuI() ? renderTarget.MC_METHODvI() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(renderPipeline));
          MC_CLASSfG scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSKF.MC_METHODoL()).MC_METHODpL()) {
            renderPass.MC_METHODjJ(
                scissorStateForRenderTypeDraws.MC_METHODqL(),
                scissorStateForRenderTypeDraws.MC_METHODrL(),
                scissorStateForRenderTypeDraws.MC_METHODsL(),
                scissorStateForRenderTypeDraws.MC_METHODtL());
          }

          MC_CLASSKF.MC_METHODzI(renderPass);
          renderPass.MC_METHODiJ("DynamicTransforms", gpuBufferSlice);
          if (renderPipeline == PoseStack26_3.MC_XC15) {
            renderPass.MC_METHODiJ(
                StringTable.STR_FOG.readString(), this.mccC.MC_METHODPT(MC_CLASSIJ.MC_FIELDMK));
          }

          renderPass.MC_METHOD3I(0, mcMF.MC_METHOD2I());
          MC_CLASSOB vertexFormatBinding;
          if (this.initialized
              && ((vertexFormatBinding = renderPipeline.MC_METHODbJ(0)) == MC_CLASSgF.MC_FIELDIH
                  || vertexFormatBinding == MC_CLASSgF.MC_FIELDRE)) {
            DrawContextHelper.updateObject(renderPass);
          }

          renderPass.MC_METHOD5I(buffer, indexType);
          renderPass.MC_METHOD6I(meshData.MC_METHODdJ().MC_METHODeJ(), 1, 0, 0, 0);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD7I();
          }
        }
      }
    } catch (Throwable exception2) {
      if (meshData != null) {
        try {
          meshData.MC_METHODlJ();
        } catch (Throwable exception3) {
          exception2.addSuppressed(exception3);
        }
      }

      throw exception2;
    }

    if (meshData != null) {
      meshData.MC_METHODlJ();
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
          MC_CLASSBD.MC_METHODQT(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(
              packedColorUtil.kind,
              packedColorUtil.tag,
              packedColorUtil.opcode,
              packedColorUtil.flags)
          .MC_METHODRT(difference, difference2, difference3);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(
              packedColorUtil2.kind,
              packedColorUtil2.tag,
              packedColorUtil2.opcode,
              packedColorUtil2.flags)
          .MC_METHODRT(difference, difference2, difference3);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(
            packedColorUtil.kind,
            packedColorUtil.tag,
            packedColorUtil.opcode,
            packedColorUtil.flags);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(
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
          MC_CLASSBD.MC_METHODQT(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(difference, difference2, difference3);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(difference, difference2, difference3);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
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
          MC_CLASSBD.MC_METHODQT(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(difference, difference2, difference3);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(count3, size3, length3, index3)
          .MC_METHODRT(difference, difference2, difference3);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count3, size3, length3, index3);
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
          MC_CLASSBD.MC_METHODQT(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(difference, difference2, difference3);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(difference, difference2, difference3);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue5, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue5, (float) floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue5)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ((float) floatValue4, (float) floatValue2, (float) floatValue5)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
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
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue2, intValue3, intValue4)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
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
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(count2, size2, length2, index2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(count2, size2, length2, index2);
  }

  @Override
  public boolean isActive() {
    return this.running;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcwB2.MC_METHODXJ(floatValue, floatValue2, 0.0F).MC_METHODYJ(floatValue3, floatValue4);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue3, floatValue4)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcwB2.MC_METHODXJ(floatValue, floatValue2, 0.0F);
    this.mcwB2.MC_METHODXJ(floatValue, floatValue4, 0.0F);
    this.mcwB2.MC_METHODXJ(floatValue3, floatValue4, 0.0F);
    this.mcwB2.MC_METHODXJ(floatValue3, floatValue2, 0.0F);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue8)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue8)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2.MC_METHODXJ(floatValue, floatValue2, 0.0F).MC_METHODYJ(floatValue5, floatValue6);
    this.mcwB2.MC_METHODXJ(floatValue, floatValue4, 0.0F).MC_METHODYJ(floatValue5, floatValue8);
    this.mcwB2.MC_METHODXJ(floatValue3, floatValue4, 0.0F).MC_METHODYJ(floatValue7, floatValue8);
    this.mcwB2.MC_METHODXJ(floatValue3, floatValue2, 0.0F).MC_METHODYJ(floatValue7, floatValue6);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue8)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue8)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue6)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue8)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue8)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue5, intValue4, intValue3);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue8)
        .MC_METHODZJ(intValue, intValue5, intValue4, intValue3);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue8)
        .MC_METHODZJ(intValue2, intValue8, intValue7, intValue6);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue6)
        .MC_METHODZJ(intValue2, intValue8, intValue7, intValue6);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue5, intValue4, intValue3);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue5, floatValue8)
        .MC_METHODZJ(intValue2, intValue8, intValue7, intValue6);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue8)
        .MC_METHODZJ(intValue2, intValue8, intValue7, intValue6);
    this.mcwB2
        .MC_METHODXJ(floatValue3, floatValue2, 0.0F)
        .MC_METHODYJ(floatValue7, floatValue6)
        .MC_METHODZJ(intValue, intValue5, intValue4, intValue3);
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
          MC_CLASSBD.MC_METHODQT(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      difference /= floatValue7;
      difference2 /= floatValue7;
      difference3 /= floatValue7;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(difference, difference2, difference3);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(difference, difference2, difference3);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 0.0F, 1.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(1.0F, 0.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(0.0F, 1.0F, 0.0F);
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
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
          MC_CLASSBD.MC_METHODQT(difference * difference + difference2 * difference2);
      difference /= floatValue5;
      difference2 /= floatValue5;
      this.mcwB
          .MC_METHODXJ(floatValue, floatValue2, 0.0F)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(difference, difference2, 0.0F);
      this.execute26();
      this.mcwB
          .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
          .MC_METHODZJ(intValue, intValue4, intValue3, intValue2)
          .MC_METHODRT(difference, difference2, 0.0F);
      this.execute26();
    }
  }

  public void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    this.mcwB
        .MC_METHODXJ(floatValue, floatValue2, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB
        .MC_METHODXJ(floatValue3, floatValue4, 0.0F)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue5)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue5)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue5)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue5)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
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
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue3)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue4, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue5, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
    this.mcwB2
        .MC_METHODXJ(floatValue, floatValue2, floatValue6)
        .MC_METHODZJ(intValue, intValue4, intValue3, intValue2);
  }
}
