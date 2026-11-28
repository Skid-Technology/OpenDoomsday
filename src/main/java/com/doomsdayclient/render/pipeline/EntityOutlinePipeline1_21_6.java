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
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class EntityOutlinePipeline1_21_6 {
  public static final boolean ENABLED = true;
  private static final int INDEX = 130;
  private static final int COUNT = 15;
  private final MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  private MC_CLASS7A mc7A;
  private MC_CLASS8A mc8A;
  private MC_CLASSbA mcbA;
  private boolean enabled;
  private boolean active;
  private MC_CLASSbA mcbA2;
  private MC_CLASSbA mcbA3;
  private OutlineTargetRenderBuffer1_21_6 outlineTargetRenderBuffer1;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASSRA mcRA;

  public static MC_CLASSRA getMcRA(FramebufferTarget renderTarget) {
    return renderTarget instanceof MC_CLASSRA ? (MC_CLASSRA) renderTarget : null;
  }

  public boolean matchesEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferTarget framebufferTarget,
      FramebufferTarget framebufferTarget2,
      FramebufferTarget framebufferTarget3) {
    ProtectedString framebuffersAreNotRendertarget = null;
    MC_CLASSRA mcRA2 = getMcRA(framebufferTarget);
    MC_CLASSRA mcRA3 = getMcRA(framebufferTarget2);
    MC_CLASSRA mcRA4 = getMcRA(framebufferTarget3);
    if (mcRA2 == null || mcRA3 == null || mcRA4 == null) {
      framebuffersAreNotRendertarget = StringTable.STR_FRAMEBUFFERS_ARE_NOT_RENDERTARGET;
    } else if (mcRA2.MC_METHODIA() == null
        || mcRA3.MC_METHODIA() == null
        || mcRA4.MC_METHODIA() == null) {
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

  public void setMcRA(MC_CLASSRA mcRA2) {
    this.enabled = true;
    this.applyInt(mcRA2.MC_FIELDIA, mcRA2.MC_FIELDJA);
    this.mcbA2 = MC_CLASSoA.MC_FIELDbA;
    this.mcbA3 = MC_CLASSoA.MC_FIELDcA;
    MC_CLASSoA.MC_FIELDbA = mcRA2.MC_METHODIA();
    MC_CLASSoA.MC_FIELDcA = this.mcbA;
  }

  public void update() {
    MC_CLASSoA.MC_FIELDbA = this.mcbA2;
    MC_CLASSoA.MC_FIELDcA = this.mcbA3;
    this.mcbA2 = null;
    this.mcbA3 = null;
  }

  public void applyMcRA(MC_CLASSRA renderTarget, MemberAccessorBase memberAccessorBase2) {
    this.enabled = true;
    this.applyInt(renderTarget.MC_FIELDIA, renderTarget.MC_FIELDJA);
    if (this.outlineTargetRenderBuffer1 == null) {
      this.outlineTargetRenderBuffer1 = new OutlineTargetRenderBuffer1_21_6();
    }

    MC_CLASSRA mcRA2 = this.mcMA.MC_METHODJA();
    this.outlineTargetRenderBuffer1.applyRenderTarget(
        renderTarget, this.mc8A, this.mcbA, mcRA2.MC_METHOD1B());
    this.mcRA = mcRA2;
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcMA, this.outlineTargetRenderBuffer1);
  }

  public void refresh() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcMA, this.mcRA);
    }

    this.memberAccessorBase = null;
    this.mcRA = null;
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
      int intValue,
      int intValue2,
      float floatValue) {
    this.enabled = true;
    MC_CLASSwA renderPipeline = (MC_CLASSwA) entityOutlineShaderPass.readObject();
    if (this.mc7A == null) {
      this.mc7A =
          new MC_CLASS7A(
              UnsafeMemory.directBufferUtil,
              130,
              new MC_CLASS9A().MC_METHOD5A().MC_METHOD5A().MC_METHOD6A());
    }

    MC_CLASSpA commandEncoder = MC_CLASSoA.MC_METHODWA().MC_METHODXA();
    MC_CLASSqA gpuBuffer = this.mc7A.MC_METHOD7A();
    Throwable exception = null;

    {
      MC_CLASSrA mappedView = commandEncoder.MC_METHODYA(gpuBuffer, false, true);

      try {
        MC_CLASSsA.MC_METHODaA(mappedView.MC_METHODZA())
            .MC_METHODbA(intValue, intValue2)
            .MC_METHODbA(intValue / floatValue, intValue2 / floatValue);
      } finally {
        if (mappedView != null) {
          mappedView.MC_METHODcA();
        }
      }
    }

    exception = null;

    {
      MC_CLASSvA renderPass =
          commandEncoder.MC_METHOD8A(
              UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

      try {
        renderPass.MC_METHODiA(renderPipeline);
        MC_CLASSoA.MC_METHODjA(renderPass);
        renderPass.MC_METHODkA("SamplerInfo", gpuBuffer);
        renderPass.MC_METHOD$A(
            "InSampler", gpuTextureView, MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDdA));
        renderPass.MC_METHOD_A(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODpA();
        }
      }
    }
  }

  public void applyMcbA(
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
      ColorSetting colorSetting,
      boolean flag,
      int intValue,
      int intValue2) {
    MC_CLASSwA outlineNoCull = MC_CLASSAB.MC_FIELDeA;
    int count = colorSetting.getCount();
    int size = colorSetting.getSize();
    float quotient = colorSetting.getIndex() / 255.0F;
    int length = colorSetting.getLength();
    this.applyMcwA(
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

  public void applyMcbA(
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2) {
    float floatValue = 1.0F;
    MC_CLASSwA guiTextured = MC_CLASSAB.MC_FIELDfA;
    this.applyMcwA(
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

  public void applyMcbA(
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
      boolean flag,
      int intValue,
      int intValue2,
      boolean flag2,
      int intValue3) {
    float floatValue = 1.0F;
    MC_CLASSwA guiTextured = MC_CLASSAB.MC_FIELDfA;
    this.applyMcwA(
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

  private void applyMcwA(
      MC_CLASSwA renderPipeline,
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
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
    MC_CLASSEB bufferBuilder;
    (bufferBuilder =
            MC_CLASSBB.MC_METHODAB().MC_METHODBB(MC_CLASStA.MC_FIELDKA, MC_CLASSDB.MC_FIELDgA))
        .MC_METHODCB(0.0F, 0.0F, 0.0F)
        .MC_METHODDB(0.0F, floatValue2)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODCB(0.0F, intValue6, 0.0F)
        .MC_METHODDB(0.0F, difference)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODCB(intValue5, intValue6, 0.0F)
        .MC_METHODDB(1.0F, difference)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    bufferBuilder
        .MC_METHODCB(intValue5, 0.0F, 0.0F)
        .MC_METHODDB(1.0F, floatValue2)
        .MC_METHODEB(intValue, intValue2, intValue3, intValue4);
    {
      MC_CLASSGB orThrow = bufferBuilder.MC_METHODFB();

      try {
        MC_CLASSqA gpuBuffer = renderPipeline.MC_METHODGB().MC_METHODIB(orThrow.MC_METHODHB());
        MC_CLASSuA sequentialBuffer = MC_CLASSoA.MC_METHODeA(MC_CLASStA.MC_FIELDKA);
        int indexCount = orThrow.MC_METHODJB().MC_METHODKB();
        MC_CLASSqA buffer = sequentialBuffer.MC_METHODfA(indexCount);
        MC_CLASSJB gpuBufferSlice =
            MC_CLASSoA.MC_METHODLB()
                .MC_METHODMB(
                    new Matrix4f().translation(0.0F, 0.0F, -2000.0F),
                    new Vector4f(1.0F, 1.0F, 1.0F, floatValue),
                    new Vector3f(),
                    new Matrix4f());
        MC_CLASSoA.MC_METHODNB();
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
            MC_CLASSvA renderPass =
                MC_CLASSoA.MC_METHODWA()
                    .MC_METHODXA()
                    .MC_METHOD8A(
                        UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

            try {
              renderPass.MC_METHODiA(renderPipeline);
              MC_CLASSoA.MC_METHODjA(renderPass);
              renderPass.MC_METHODOB("DynamicTransforms", gpuBufferSlice);
              renderPass.MC_METHODlA(0, gpuBuffer);
              renderPass.MC_METHOD$A(
                  "Sampler0", gpuTextureView, MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDdA));
              if (flag2) {
                renderPass.MC_METHODPB(1, 1, intValue5 - 2, intValue6 - 2);
              }

              renderPass.MC_METHODnA(buffer, sequentialBuffer.MC_METHODmA());
              renderPass.MC_METHODoA(0, 0, indexCount, 1);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHODpA();
              }
            }
          }
        } finally {
          MC_CLASSoA.MC_METHODQB();
        }
      } finally {
        if (orThrow != null) {
          orThrow.MC_METHODRB();
        }
      }
    }
  }

  public void clearState() {
    if (this.enabled && this.mc7A != null) {
      this.mc7A.MC_METHOD2A();
    }

    this.enabled = false;
  }

  public void reset2() {
    if (this.mc7A != null) {
      this.mc7A.MC_METHOD3A();
      this.mc7A = null;
    }

    this.reset3();
    if (this.outlineTargetRenderBuffer1 != null) {
      this.outlineTargetRenderBuffer1.update();
    }
  }

  private void applyInt(int intValue, int intValue2) {
    if (this.mc8A == null
        || this.mc8A.MC_METHODSB()
        || this.mc8A.MC_METHODTB(0) != intValue
        || this.mc8A.MC_METHODUB(0) != intValue2) {
      this.reset3();
      this.mc8A =
          MC_CLASSoA.MC_METHODWA()
              .MC_METHODVB(
                  UnsafeMemory.directBufferUtil,
                  15,
                  MC_CLASSKB.MC_FIELDhA,
                  intValue,
                  intValue2,
                  1,
                  1);
      this.mcbA = MC_CLASSoA.MC_METHODWA().MC_METHODWB(this.mc8A);
    }

    MC_CLASSoA.MC_METHODWA().MC_METHODXA().MC_METHOD4A(this.mc8A, 1.0);
  }

  private void reset3() {
    if (this.mcbA != null) {
      this.mcbA.MC_METHODXB();
      this.mcbA = null;
    }

    if (this.mc8A != null) {
      this.mc8A.MC_METHODYB();
      this.mc8A = null;
    }
  }
}
