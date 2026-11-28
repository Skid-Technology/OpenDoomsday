package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASStB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class EntityOutlinePipeline1_21_5 {
  public static final boolean ENABLED = true;
  private static final int INDEX = 130;
  private static final int COUNT = 15;
  private final MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  private MC_CLASSAC mcAC;
  private MC_CLASSkB mckB;
  private MC_CLASSkA mckA;
  private boolean enabled;
  private boolean active;
  private MC_CLASSkA mckA2;
  private MC_CLASSkA mckA3;
  private OutlineTargetRenderBuffer1_21_5 outlineTargetRenderBuffer1;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASSTA mcTA;

  public static MC_CLASSTA getMcTA(FramebufferTarget renderTarget) {
    return renderTarget instanceof MC_CLASSTA ? (MC_CLASSTA) renderTarget : null;
  }

  public boolean matchesEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferTarget framebufferTarget,
      FramebufferTarget framebufferTarget2,
      FramebufferTarget framebufferTarget3) {
    ProtectedString framebuffersAreNotRendertarget = null;
    MC_CLASSTA mcTA2 = getMcTA(framebufferTarget);
    MC_CLASSTA mcTA3 = getMcTA(framebufferTarget2);
    MC_CLASSTA mcTA4 = getMcTA(framebufferTarget3);
    if (mcTA2 == null || mcTA3 == null || mcTA4 == null) {
      framebuffersAreNotRendertarget = StringTable.STR_FRAMEBUFFERS_ARE_NOT_RENDERTARGET;
    } else if (mcTA2.MC_METHODkA() == null
        || mcTA3.MC_METHODkA() == null
        || mcTA4.MC_METHODkA() == null) {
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

  public void setMcTA(MC_CLASSTA mcTA2) {
    this.enabled = true;
    this.applyInt(mcTA2.MC_FIELD8A, mcTA2.MC_FIELD9A);
    this.mckA2 = MC_CLASScA.MC_FIELDNB;
    this.mckA3 = MC_CLASScA.MC_FIELDOB;
    MC_CLASScA.MC_FIELDNB = mcTA2.MC_METHODkA();
    MC_CLASScA.MC_FIELDOB = this.mckA;
  }

  public void update() {
    MC_CLASScA.MC_FIELDNB = this.mckA2;
    MC_CLASScA.MC_FIELDOB = this.mckA3;
    this.mckA2 = null;
    this.mckA3 = null;
  }

  public void applyMcTA(MC_CLASSTA renderTarget, MemberAccessorBase memberAccessorBase2) {
    this.enabled = true;
    this.applyInt(renderTarget.MC_FIELD8A, renderTarget.MC_FIELD9A);
    if (this.outlineTargetRenderBuffer1 == null) {
      this.outlineTargetRenderBuffer1 = new OutlineTargetRenderBuffer1_21_5();
    }

    MC_CLASSTA mcTA2 = this.mcNA.MC_METHODRA();
    this.outlineTargetRenderBuffer1.applyRenderTarget(
        renderTarget, this.mckB, this.mckA, mcTA2.MC_METHODZC());
    this.mcTA = mcTA2;
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcNA, this.outlineTargetRenderBuffer1);
  }

  public void refresh() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcNA, this.mcTA);
    }

    this.memberAccessorBase = null;
    this.mcTA = null;
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
      int intValue,
      int intValue2,
      float floatValue) {
    this.enabled = true;
    MC_CLASSSA renderPipeline = (MC_CLASSSA) entityOutlineShaderPass.readObject();
    if (this.mcAC == null) {
      this.mcAC =
          new MC_CLASSAC(
              UnsafeMemory.directBufferUtil,
              130,
              new MC_CLASSCC().MC_METHODZD().MC_METHODZD().MC_METHODaD());
    }

    MC_CLASSjA commandEncoder = MC_CLASScA.MC_METHODiA().MC_METHODjA();
    MC_CLASSeA gpuBuffer = this.mcAC.MC_METHODbD();
    Throwable exception = null;

    {
      MC_CLASStB mappedView = commandEncoder.MC_METHODlC(gpuBuffer, false, true);

      try {
        MC_CLASSrB.MC_METHODnC(mappedView.MC_METHODmC())
            .MC_METHODoC(intValue, intValue2)
            .MC_METHODoC(intValue / floatValue, intValue2 / floatValue);
      } finally {
        if (mappedView != null) {
          mappedView.MC_METHODpC();
        }
      }
    }

    exception = null;

    {
      MC_CLASSlA renderPass =
          commandEncoder.MC_METHODcD(
              UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

      try {
        renderPass.MC_METHODnA(renderPipeline);
        MC_CLASScA.MC_METHODvA(renderPass);
        renderPass.MC_METHODFC("SamplerInfo", gpuBuffer);
        renderPass.MC_METHODhB(
            "InSampler",
            gpuTextureView,
            MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA));
        renderPass.MC_METHODRD(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD1A();
        }
      }
    }
  }

  public void applyMckA(
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
      ColorSetting colorSetting,
      boolean flag,
      int intValue,
      int intValue2) {
    MC_CLASSSA outlineNoCull = MC_CLASS5B.MC_FIELDVB;
    int count = colorSetting.getCount();
    int size = colorSetting.getSize();
    float quotient = colorSetting.getIndex() / 255.0F;
    int length = colorSetting.getLength();
    this.applyMcSA(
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

  public void applyMckA(
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2) {
    float floatValue = 1.0F;
    MC_CLASSSA guiTextured = MC_CLASS5B.MC_FIELDTB;
    this.applyMcSA(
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

  public void applyMckA(
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2,
      int intValue3) {
    float floatValue = 1.0F;
    MC_CLASSSA guiTextured = MC_CLASS5B.MC_FIELDTB;
    this.applyMcSA(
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

  private void applyMcSA(
      MC_CLASSSA renderPipeline,
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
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
    MC_CLASSQA bufferBuilder;
    (bufferBuilder =
            MC_CLASSPA.MC_METHODSA().MC_METHODTA(MC_CLASSZA.MC_FIELDGA, MC_CLASSYA.MC_FIELDFA))
        .MC_METHODWC(0.0F, 0.0F, 0.0F)
        .MC_METHODXC(0.0F, floatValue2)
        .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODWC(0.0F, intValue6, 0.0F)
        .MC_METHODXC(0.0F, difference)
        .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODWC(intValue5, intValue6, 0.0F)
        .MC_METHODXC(1.0F, difference)
        .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODWC(intValue5, 0.0F, 0.0F)
        .MC_METHODXC(1.0F, floatValue2)
        .MC_METHODYC(intValue, intValue2, intValue3, intValue4);
    {
      MC_CLASSbA orThrow = bufferBuilder.MC_METHODdD();

      try {
        MC_CLASSeA gpuBuffer = renderPipeline.MC_METHODWA().MC_METHODYA(orThrow.MC_METHODXA());
        MC_CLASSgA sequentialBuffer = MC_CLASScA.MC_METHODcA(MC_CLASSZA.MC_FIELDGA);
        int indexCount = orThrow.MC_METHODaA().MC_METHODdA();
        MC_CLASSeA buffer = sequentialBuffer.MC_METHODeA(indexCount);
        MC_CLASSdA gpuBufferSlice =
            MC_CLASScA.MC_METHODdB()
                .MC_METHODeB(
                    new Matrix4f().translation(0.0F, 0.0F, -2000.0F),
                    new Vector4f(1.0F, 1.0F, 1.0F, floatValue),
                    new Vector3f(),
                    new Matrix4f());
        MC_CLASScA.MC_METHODeD();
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
            MC_CLASSlA renderPass =
                MC_CLASScA.MC_METHODiA()
                    .MC_METHODjA()
                    .MC_METHODcD(
                        UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

            try {
              renderPass.MC_METHODnA(renderPipeline);
              MC_CLASScA.MC_METHODvA(renderPass);
              renderPass.MC_METHODwA("DynamicTransforms", gpuBufferSlice);
              renderPass.MC_METHODxA(0, gpuBuffer);
              renderPass.MC_METHODhB(
                  "Sampler0",
                  gpuTextureView,
                  MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA));
              if (flag2) {
                renderPass.MC_METHODuA(1, 1, intValue5 - 2, intValue6 - 2);
              }

              renderPass.MC_METHODyA(buffer, sequentialBuffer.MC_METHODfA());
              renderPass.MC_METHODzA(0, 0, indexCount, 1);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHOD1A();
              }
            }
          }
        } finally {
          MC_CLASScA.MC_METHODfD();
        }
      } finally {
        if (orThrow != null) {
          orThrow.MC_METHOD2A();
        }
      }
    }
  }

  public void clearState() {
    if (this.enabled && this.mcAC != null) {
      this.mcAC.MC_METHODTD();
    }

    this.enabled = false;
  }

  public void reset2() {
    if (this.mcAC != null) {
      this.mcAC.MC_METHODUD();
      this.mcAC = null;
    }

    this.reset3();
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  private void applyInt(int intValue, int intValue2) {
    if (this.mckB == null
        || this.mckB.MC_METHODSD()
        || this.mckB.MC_METHODgD(0) != intValue
        || this.mckB.MC_METHODhD(0) != intValue2) {
      this.reset3();
      this.mckB =
          MC_CLASScA.MC_METHODiA()
              .MC_METHODlD(
                  UnsafeMemory.directBufferUtil,
                  15,
                  MC_CLASSlB.MC_FIELD0A,
                  intValue,
                  intValue2,
                  1,
                  1);
      this.mckA = MC_CLASScA.MC_METHODiA().MC_METHODBC(this.mckB);
    }

    MC_CLASScA.MC_METHODiA().MC_METHODjA().MC_METHODVD(this.mckB, 1.0);
  }

  private void reset3() {
    if (this.mckA != null) {
      this.mckA.MC_METHODiD();
      this.mckA = null;
    }

    if (this.mckB != null) {
      this.mckB.MC_METHODjD();
      this.mckB = null;
    }
  }
}
