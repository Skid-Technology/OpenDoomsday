package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJD;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class EntityOutlinePipeline1_21_9 {
  public static final boolean ENABLED = false;
  private static final int INDEX = 130;
  private static final int COUNT = 15;
  private final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private MC_CLASSBD mcBD;
  private MC_CLASSVC mcVC;
  private MC_CLASSZC mcZC;
  private boolean enabled;
  private boolean active;
  private MC_CLASSZC mcZC2;
  private MC_CLASSZC mcZC3;
  private OutlineTargetRenderBuffer1_21_9 outlineTargetRenderBuffer1;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASSIB mcIB;

  public static MC_CLASSIB getMcIB(FramebufferTarget renderTarget) {
    return renderTarget instanceof MC_CLASSIB ? (MC_CLASSIB) renderTarget : null;
  }

  public boolean matchesEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferTarget framebufferTarget,
      FramebufferTarget framebufferTarget2,
      FramebufferTarget framebufferTarget3) {
    ProtectedString framebuffersAreNotRendertarget = null;
    MC_CLASSIB mcIB2 = getMcIB(framebufferTarget);
    MC_CLASSIB mcIB3 = getMcIB(framebufferTarget2);
    MC_CLASSIB mcIB4 = getMcIB(framebufferTarget3);
    if (mcIB2 == null || mcIB3 == null || mcIB4 == null) {
      framebuffersAreNotRendertarget = StringTable.STR_FRAMEBUFFERS_ARE_NOT_RENDERTARGET;
    } else if (mcIB2.MC_METHODsB() == null
        || mcIB3.MC_METHODsB() == null
        || mcIB4.MC_METHODsB() == null) {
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

  public void setMcIB(MC_CLASSIB mcIB2) {
    this.enabled = true;
    this.applyInt(mcIB2.MC_FIELDXB, mcIB2.MC_FIELDYB);
    this.mcZC2 = MC_CLASS2C.MC_FIELDqB;
    this.mcZC3 = MC_CLASS2C.MC_FIELDrB;
    MC_CLASS2C.MC_FIELDqB = mcIB2.MC_METHODsB();
    MC_CLASS2C.MC_FIELDrB = this.mcZC;
  }

  public void update() {
    MC_CLASS2C.MC_FIELDqB = this.mcZC2;
    MC_CLASS2C.MC_FIELDrB = this.mcZC3;
    this.mcZC2 = null;
    this.mcZC3 = null;
  }

  public void applyMcIB(MC_CLASSIB renderTarget, MemberAccessorBase memberAccessorBase2) {
    this.enabled = true;
    this.applyInt(renderTarget.MC_FIELDXB, renderTarget.MC_FIELDYB);
    if (this.outlineTargetRenderBuffer1 == null) {
      this.outlineTargetRenderBuffer1 = new OutlineTargetRenderBuffer1_21_9();
    }

    MC_CLASSIB mcIB2 = (MC_CLASSIB) Vec3dAccess.getObject12();
    this.outlineTargetRenderBuffer1.applyMcIB(
        renderTarget, this.mcVC, this.mcZC, mcIB2.MC_METHOD$C());
    this.mcIB = mcIB2;
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcAA, this.outlineTargetRenderBuffer1);
  }

  public void refresh() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcAA, this.mcIB);
    }

    this.memberAccessorBase = null;
    this.mcIB = null;
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
      int intValue,
      int intValue2,
      float floatValue) {
    this.enabled = true;
    MC_CLASSWC renderPipeline = (MC_CLASSWC) entityOutlineShaderPass.readObject();
    if (this.mcBD == null) {
      this.mcBD =
          new MC_CLASSBD(
              UnsafeMemory.directBufferUtil,
              130,
              new MC_CLASSFD().MC_METHODFC().MC_METHODFC().MC_METHODGC());
    }

    MC_CLASS3C commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB();
    MC_CLASS4C gpuBuffer = this.mcBD.MC_METHODHC();
    Throwable exception = null;

    {
      MC_CLASS5C mappedView = gpuBuffer.MC_METHODlB(false, true);

      try {
        MC_CLASS6C.MC_METHODnB(mappedView.MC_METHODmB())
            .MC_METHODoB(intValue, intValue2)
            .MC_METHODoB(intValue / floatValue, intValue2 / floatValue);
      } finally {
        if (mappedView != null) {
          mappedView.MC_METHODpB();
        }
      }
    }

    exception = null;

    {
      MC_CLASS9C renderPass =
          commandEncoder.MC_METHODIC(
              UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

      try {
        renderPass.MC_METHODvB(renderPipeline);
        MC_CLASS2C.MC_METHODwB(renderPass);
        renderPass.MC_METHODxB("SamplerInfo", gpuBuffer);
        renderPass.MC_METHODLC(
            "InSampler",
            gpuTextureView,
            MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELDtB));
        renderPass.MC_METHODMC(3, 1, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD4B();
        }
      }
    }
  }

  public void applyMcZC(
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
      ColorSetting colorSetting,
      boolean flag,
      int intValue,
      int intValue2) {
    MC_CLASSWC outlineNoCull = MC_CLASSJD.MC_FIELDuB;
    int count = colorSetting.getCount();
    int size = colorSetting.getSize();
    float quotient = colorSetting.getIndex() / 255.0F;
    int length = colorSetting.getLength();
    this.applyMcWC(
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

  public void applyMcZC(
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2) {
    float floatValue = 1.0F;
    MC_CLASSWC guiTextured = MC_CLASSJD.MC_FIELDvB;
    this.applyMcWC(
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

  public void applyMcZC(
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2,
      int intValue3) {
    float floatValue = 1.0F;
    MC_CLASSWC guiTextured = MC_CLASSJD.MC_FIELDvB;
    this.applyMcWC(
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

  private void applyMcWC(
      MC_CLASSWC renderPipeline,
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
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
    MC_CLASSvB mcvB;
    (mcvB = GlFramebufferPool1_21_5.createMcvB(MC_CLASS7C.MC_FIELDZB, MC_CLASSKD.MC_FIELDwB))
        .MC_METHODNC(0.0F, 0.0F, 0.0F)
        .MC_METHODOC(0.0F, floatValue2)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    mcvB.MC_METHODNC(0.0F, intValue6, 0.0F)
        .MC_METHODOC(0.0F, difference)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    mcvB.MC_METHODNC(intValue5, intValue6, 0.0F)
        .MC_METHODOC(1.0F, difference)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    mcvB.MC_METHODNC(intValue5, 0.0F, 0.0F)
        .MC_METHODOC(1.0F, floatValue2)
        .MC_METHODPC(intValue, intValue2, intValue3, intValue4);
    {
      MC_CLASSLD orThrow = mcvB.MC_METHODQC();

      try {
        MC_CLASS4C mc4C =
            GlFramebufferPool1_21_5.createMc4C(
                renderPipeline.MC_METHODRC(0), orThrow.MC_METHODSC());
        MC_CLASS8C sequentialBuffer = MC_CLASS2C.MC_METHODqB(MC_CLASS7C.MC_FIELDZB);
        int indexCount = orThrow.MC_METHODTC().MC_METHODUC();
        MC_CLASS4C buffer = sequentialBuffer.MC_METHODrB(indexCount);
        MC_CLASS0C gpuBufferSlice =
            MC_CLASS2C
                .MC_METHODVC()
                .MC_METHODWC(
                    new Matrix4f().translation(0.0F, 0.0F, -2000.0F),
                    new Vector4f(1.0F, 1.0F, 1.0F, floatValue),
                    new Vector3f(),
                    new Matrix4f());
        MC_CLASS2C.MC_METHODXC();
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
            MC_CLASS9C renderPass =
                MC_CLASS2C.MC_METHODjB()
                    .MC_METHODkB()
                    .MC_METHODIC(UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

            try {
              renderPass.MC_METHODvB(renderPipeline);
              MC_CLASS2C.MC_METHODwB(renderPass);
              renderPass.MC_METHODYC("DynamicTransforms", gpuBufferSlice);
              renderPass.MC_METHODzB(0, mc4C.MC_METHODyB());
              renderPass.MC_METHODLC(
                  "Sampler0",
                  gpuTextureView,
                  MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELDtB));
              if (flag2) {
                renderPass.MC_METHODZC(1, 1, intValue5 - 2, intValue6 - 2);
              }

              renderPass.MC_METHOD2B(buffer, sequentialBuffer.MC_METHOD1B());
              renderPass.MC_METHOD3B(indexCount, 1, 0, 0, 0);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHOD4B();
              }
            }
          }
        } finally {
          MC_CLASS2C.MC_METHODaC();
        }
      } finally {
        if (orThrow != null) {
          orThrow.MC_METHODbC();
        }
      }
    }
  }

  public void clearState() {
    if (this.enabled && this.mcBD != null) {
      this.mcBD.MC_METHODBC();
    }

    this.enabled = false;
  }

  public void reset2() {
    if (this.mcBD != null) {
      this.mcBD.MC_METHODCC();
      this.mcBD = null;
    }

    this.reset3();
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  private void applyInt(int intValue, int intValue2) {
    if (this.mcVC == null
        || this.mcVC.MC_METHODcC()
        || this.mcVC.MC_METHODdC(0) != intValue
        || this.mcVC.MC_METHODeC(0) != intValue2) {
      this.reset3();
      this.mcVC =
          MC_CLASS2C.MC_METHODjB()
              .MC_METHODfC(
                  UnsafeMemory.directBufferUtil,
                  15,
                  MC_CLASSOD.MC_FIELDxB,
                  intValue,
                  intValue2,
                  1,
                  1);
      this.mcZC = MC_CLASS2C.MC_METHODjB().MC_METHODgC(this.mcVC);
    }

    MC_CLASS2C.MC_METHODjB().MC_METHODkB().MC_METHODDC(this.mcVC, 0.0);
  }

  private void reset3() {
    if (this.mcZC != null) {
      this.mcZC.MC_METHODhC();
      this.mcZC = null;
    }

    if (this.mcVC != null) {
      this.mcVC.MC_METHODiC();
      this.mcVC = null;
    }
  }
}
