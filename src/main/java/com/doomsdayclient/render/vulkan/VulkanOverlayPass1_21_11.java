package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.vulkanmod.render.engine.VkGpuDevice;

public final class VulkanOverlayPass1_21_11 extends VulkanOverlayPass {
  private static MC_CLASSSA mcSA;
  private static String string;
  private MC_CLASSkB mckB;
  private MC_CLASSkA mckA;
  private MC_CLASSkB mckB2;
  private MC_CLASSkA mckA2;

  private static String getString() {
    if (string == null) {
      string = StringTable.STR_INSAMPLER.readString();
    }

    return string;
  }

  private static MC_CLASSSA getMcSA() {
    if (mcSA == null) {
      mcSA =
          MC_CLASSSA
              .MC_METHODFA(new MC_CLASSRA[0])
              .MC_METHODPA(StringTable.STR_PIPELINE_OVERLAY_LAYER_BLIT.readString())
              .MC_METHODIA(StringTable.STR_CORE_SCREENQUAD.readString())
              .MC_METHODJA(StringTable.STR_CORE_BLIT_SCREEN.readString())
              .MC_METHODKA(getString())
              .MC_METHODLA(MC_CLASSWA.MC_FIELDfB)
              .MC_METHOD4D(true, false)
              .MC_METHOD3D(false)
              .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
              .MC_METHODNA(false)
              .MC_METHODMA(MC_CLASSYA.MC_FIELDeB, MC_CLASSZA.MC_FIELDMA)
              .MC_METHODQA();
    }

    return mcSA;
  }

  @Override
  public final void update() {
    try {
      VkGpuDevice device = (VkGpuDevice) MC_CLASScA.MC_METHODiA();
      this.mckB =
          (MC_CLASSkB) device.gpuTextureFromVulkanImage(super.framebuffer.getColorAttachment());
      this.mckA = MC_CLASScA.MC_METHODiA().MC_METHODBC(this.mckB);
      this.mckB2 =
          (MC_CLASSkB) device.gpuTextureFromVulkanImage(super.framebuffer.getDepthAttachment());
      MC_CLASSkB gpuTexture =
          (MC_CLASSkB) device.gpuTextureFromVulkanImage(super.framebuffer2.getColorAttachment());
      this.mckA2 = MC_CLASScA.MC_METHODiA().MC_METHODBC(gpuTexture);
    } catch (Throwable exception) {
      ClientLog.onProtectedCharSeque(StringTable.STR_VULKANMODOVERLAY_FAILED_TO_WRAP_AT);
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public final void refresh() {
    this.mckB = null;
    this.mckA = null;
    this.mckB2 = null;
    this.mckA2 = null;
  }

  @Override
  public final void execute() {
    Throwable exception = null;

    {
      MC_CLASSlA renderPass =
          MC_CLASScA.MC_METHODiA()
              .MC_METHODjA()
              .MC_METHODcD(UnsafeMemory.directBufferUtil, this.mckA, OptionalInt.empty());

      try {
        renderPass.MC_METHODnA(getMcSA());
        MC_CLASScA.MC_METHODvA(renderPass);
        renderPass.MC_METHODhB(
            getString(), this.mckA2, MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA));
        renderPass.MC_METHODRD(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD1A();
        }
      }
    }
  }

  public final MC_CLASSkB getColorAttachment() {
    return this.mckB;
  }

  public final MC_CLASSkA getColorAttachmentView() {
    return this.mckA;
  }

  public final MC_CLASSkB getDepthAttachment() {
    return this.mckB2;
  }
}
