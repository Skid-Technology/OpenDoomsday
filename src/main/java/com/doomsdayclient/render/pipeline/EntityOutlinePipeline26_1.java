package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess26_3;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSNF;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSXF;
import net.minecraft.obf.MC_CLASSYF;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSwB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class EntityOutlinePipeline26_1 {
  public static final boolean ENABLED = false;
  private static final int INDEX = 130;
  private static final int COUNT = 15;
  private final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private MC_CLASSXF mcXF;
  private MC_CLASSWC mcWC;
  private MC_CLASSaC mcaC;
  private boolean enabled;
  private boolean active;
  private MC_CLASSaC mcaC2;
  private MC_CLASSaC mcaC3;
  private OutlineTargetRenderBuffer26_1 outlineTargetRenderBuffer2;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASSJB mcJB;

  public static MC_CLASSJB getMcJB(FramebufferTarget renderTarget) {
    return renderTarget instanceof MC_CLASSJB ? (MC_CLASSJB) renderTarget : null;
  }

  public boolean matchesEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferTarget framebufferTarget,
      FramebufferTarget framebufferTarget2,
      FramebufferTarget framebufferTarget3) {
    ProtectedString framebuffersAreNotRendertarget = null;
    MC_CLASSJB mcJB2 = getMcJB(framebufferTarget);
    MC_CLASSJB mcJB3 = getMcJB(framebufferTarget2);
    MC_CLASSJB mcJB4 = getMcJB(framebufferTarget3);
    if (mcJB2 == null || mcJB3 == null || mcJB4 == null) {
      framebuffersAreNotRendertarget = StringTable.STR_FRAMEBUFFERS_ARE_NOT_RENDERTARGET;
    } else if (mcJB2.MC_METHODtI() == null
        || mcJB3.MC_METHODtI() == null
        || mcJB4.MC_METHODtI() == null) {
      framebuffersAreNotRendertarget = StringTable.STR_FRAMEBUFFERS_ARE_NOT_INITIALIZED;
    } else if (entityOutlineShaderPass.readObject() == null) {
      framebuffersAreNotRendertarget = StringTable.STR_ENTITY_SOBEL_PIPELINE_IS_NOT_LOADE;
    }

    return this.matchesProtectedString(framebuffersAreNotRendertarget);
  }

  public boolean matchesMemberAccessorBase(MemberAccessorBase memberAccessorBase2) {
    return this.matchesProtectedString(
        memberAccessorBase2 == null ? StringTable.STR_MINECRAFT_MAINRENDERTARGET_ACCESSO : null);
  }

  private boolean matchesProtectedString(ProtectedString text) {
    if (text == null) {
      return true;
    } else {
      if (!this.active) {
        this.active = true;
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_ESP_VULKAN).appendProtectedCharSeque(text));
      }

      return false;
    }
  }

  public void setMcJB(MC_CLASSJB mcJB2) {
    this.enabled = true;
    this.applyInt(mcJB2.MC_FIELD0D, mcJB2.MC_FIELD$D);
    this.mcaC2 = Vec3dAccess26_3.mcaC;
    this.mcaC3 = Vec3dAccess26_3.mcaC2;
    Vec3dAccess26_3.mcaC = mcJB2.MC_METHODtI();
    Vec3dAccess26_3.mcaC2 = this.mcaC;
  }

  public void update() {
    Vec3dAccess26_3.mcaC = this.mcaC2;
    Vec3dAccess26_3.mcaC2 = this.mcaC3;
    this.mcaC2 = null;
    this.mcaC3 = null;
  }

  public void applyMcJB(MC_CLASSJB renderTarget, MemberAccessorBase memberAccessorBase2) {
    this.enabled = true;
    this.applyInt(renderTarget.MC_FIELD0D, renderTarget.MC_FIELD$D);
    if (this.outlineTargetRenderBuffer2 == null) {
      this.outlineTargetRenderBuffer2 = new OutlineTargetRenderBuffer26_1();
    }

    MC_CLASSJB mcJB2 = (MC_CLASSJB) Vec3dAccess.getObject12();
    this.outlineTargetRenderBuffer2.applyMcJB(
        renderTarget, this.mcWC, this.mcaC, mcJB2.MC_METHODuL());
    this.mcJB = mcJB2;
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcAA, this.outlineTargetRenderBuffer2);
  }

  public void refresh() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcAA, this.mcJB);
    }

    this.memberAccessorBase = null;
    this.mcJB = null;
    if (this.outlineTargetRenderBuffer2 != null) {
      this.outlineTargetRenderBuffer2.update();
    }
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      int intValue,
      int intValue2,
      float floatValue) {
    this.enabled = true;
    MC_CLASSXC renderPipeline = (MC_CLASSXC) entityOutlineShaderPass.readObject();
    if (this.mcXF == null) {
      this.mcXF =
          new MC_CLASSXF(
              UnsafeMemory.directBufferUtil,
              130,
              new MC_CLASSYF().MC_METHODAJ().MC_METHODAJ().MC_METHODBJ());
    }

    MC_CLASSLF commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI();
    MC_CLASSMF gpuBuffer = this.mcXF.MC_METHODFJ();
    Throwable exception = null;

    {
      MC_CLASSNF mappedView = gpuBuffer.MC_METHODmI(false, true);

      try {
        MC_CLASSOF.MC_METHODoI(mappedView.MC_METHODnI())
            .MC_METHODpI(intValue, intValue2)
            .MC_METHODpI(intValue / floatValue, intValue2 / floatValue);
      } finally {
        if (mappedView != null) {
          mappedView.MC_METHODqI();
        }
      }
    }

    exception = null;

    {
      MC_CLASSRF renderPass =
          commandEncoder.MC_METHODSJ(
              UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

      try {
        renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(renderPipeline));
        MC_CLASSKF.MC_METHODzI(renderPass);
        renderPass.MC_METHOD1I("SamplerInfo", gpuBuffer);
        renderPass.MC_METHODVJ(
            "InSampler",
            gpuTextureView,
            MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDOE));
        renderPass.MC_METHODWJ(3, 1, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD7I();
        }
      }
    }
  }

  public void applyMcaC(
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      ColorSetting colorSetting,
      boolean flag,
      int intValue,
      int intValue2) {
    MC_CLASSXC outlineNoCull = MC_CLASSfF.MC_FIELDPE;
    int count = colorSetting.getCount();
    int size = colorSetting.getSize();
    float quotient = colorSetting.getIndex() / 255.0F;
    int length = colorSetting.getLength();
    this.applyMcXC(
        outlineNoCull,
        gpuTextureView,
        gpuTextureView2,
        count,
        size,
        length,
        255,
        quotient,
        flag,
        intValue,
        intValue2,
        true);
  }

  public void applyMcaC(
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2) {
    float floatValue = 1.0F;
    MC_CLASSXC guiTextured = MC_CLASSfF.MC_FIELDQE;
    this.applyMcXC(
        guiTextured,
        gpuTextureView,
        gpuTextureView2,
        255,
        255,
        255,
        255,
        floatValue,
        flag,
        intValue,
        intValue2,
        flag2);
  }

  public void applyMcaC(
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2,
      int intValue3) {
    float floatValue = 1.0F;
    MC_CLASSXC guiTextured = MC_CLASSfF.MC_FIELDQE;
    this.applyMcXC(
        guiTextured,
        gpuTextureView,
        gpuTextureView2,
        255,
        255,
        255,
        intValue3,
        floatValue,
        flag,
        intValue,
        intValue2,
        flag2);
  }

  private void applyMcXC(
      MC_CLASSXC renderPipeline,
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue,
      boolean flag,
      int intValue5,
      int intValue6,
      boolean flag2) {
    float floatValue2 = flag ? 0.0F : 1.0F;
    float difference = 1.0F - floatValue2;
    MC_CLASSwB mcwB;
    (mcwB = GlFramebufferPool26_1.createMcwB(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE))
        .MC_METHODXJ(0.0F, 0.0F, 0.0F)
        .MC_METHODYJ(0.0F, floatValue2)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    mcwB.MC_METHODXJ(0.0F, intValue6, 0.0F)
        .MC_METHODYJ(0.0F, difference)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    mcwB.MC_METHODXJ(intValue5, intValue6, 0.0F)
        .MC_METHODYJ(1.0F, difference)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    mcwB.MC_METHODXJ(intValue5, 0.0F, 0.0F)
        .MC_METHODYJ(1.0F, floatValue2)
        .MC_METHODZJ(intValue, intValue2, intValue3, intValue4);
    {
      MC_CLASShF orThrow = mcwB.MC_METHODaJ();

      try {
        MC_CLASSMF mcMF =
            GlFramebufferPool26_1.createMcMF(renderPipeline.MC_METHODbJ(0), orThrow.MC_METHODcJ());
        MC_CLASSQF sequentialBuffer = MC_CLASSKF.MC_METHODrI(MC_CLASSPF.MC_FIELD_D);
        int indexCount = orThrow.MC_METHODdJ().MC_METHODeJ();
        MC_CLASSMF buffer = sequentialBuffer.MC_METHODsI(indexCount);
        MC_CLASSTF gpuBufferSlice =
            MC_CLASSKF.MC_METHODfJ()
                .MC_METHODgJ(
                    new Matrix4f().translation(0.0F, 0.0F, -2000.0F),
                    new Vector4f(1.0F, 1.0F, 1.0F, floatValue),
                    new Vector3f(),
                    new Matrix4f());
        MC_CLASSKF.MC_METHODhJ();
        float floatValue3 = intValue5;
        float floatValue4 = intValue6;
        float floatValue5 = 3000.0F;
        float floatValue6 = 1000.0F;
        float floatValue7 = 0.0F;
        float floatValue8 = 0.0F;
        DrawContextHelper.writeFloat(
            floatValue8, floatValue3, floatValue4, floatValue7, floatValue6, floatValue5);

        try {
          {
            MC_CLASSRF renderPass =
                MC_CLASSKF.MC_METHODkI()
                    .MC_METHODlI()
                    .MC_METHODSJ(UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

            try {
              renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(renderPipeline));
              MC_CLASSKF.MC_METHODzI(renderPass);
              renderPass.MC_METHODiJ("DynamicTransforms", gpuBufferSlice);
              renderPass.MC_METHOD3I(0, mcMF.MC_METHOD2I());
              renderPass.MC_METHODVJ(
                  "Sampler0",
                  gpuTextureView,
                  MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDOE));
              if (flag2) {
                renderPass.MC_METHODjJ(1, 1, intValue5 - 2, intValue6 - 2);
              }

              renderPass.MC_METHOD5I(buffer, sequentialBuffer.MC_METHOD4I());
              renderPass.MC_METHOD6I(indexCount, 1, 0, 0, 0);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHOD7I();
              }
            }
          }
        } finally {
          MC_CLASSKF.MC_METHODkJ();
        }
      } finally {
        if (orThrow != null) {
          orThrow.MC_METHODlJ();
        }
      }
    }
  }

  public void clearState() {
    if (this.enabled && this.mcXF != null) {
      this.mcXF.MC_METHODDJ();
    }

    this.enabled = false;
  }

  public void reset2() {
    if (this.mcXF != null) {
      this.mcXF.MC_METHODCJ();
      this.mcXF = null;
    }

    this.reset3();
    if (this.outlineTargetRenderBuffer2 != null) {
      this.outlineTargetRenderBuffer2.update();
    }
  }

  private void applyInt(int intValue, int intValue2) {
    if (this.mcWC == null
        || this.mcWC.MC_METHODmJ()
        || this.mcWC.MC_METHODnJ(0) != intValue
        || this.mcWC.MC_METHODoJ(0) != intValue2) {
      this.reset3();
      this.mcWC =
          MC_CLASSKF.MC_METHODkI()
              .MC_METHODpJ(
                  UnsafeMemory.directBufferUtil,
                  15,
                  MC_CLASSjF.MC_FIELDSE,
                  intValue,
                  intValue2,
                  1,
                  1);
      this.mcaC = MC_CLASSKF.MC_METHODkI().MC_METHODqJ(this.mcWC);
    }

    MC_CLASSKF.MC_METHODkI().MC_METHODlI().MC_METHODRJ(this.mcWC, 0.0);
  }

  private void reset3() {
    if (this.mcaC != null) {
      this.mcaC.MC_METHODrJ();
      this.mcaC = null;
    }

    if (this.mcWC != null) {
      this.mcWC.MC_METHODsJ();
      this.mcWC = null;
    }
  }
}
