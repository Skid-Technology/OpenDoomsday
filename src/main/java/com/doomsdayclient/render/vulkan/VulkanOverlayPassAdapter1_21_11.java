package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.vulkanmod.render.engine.VkGpuDevice;

public final class VulkanOverlayPassAdapter1_21_11 extends VulkanOverlayPass {
  private static MC_CLASSwA mcwA;
  private static String string;
  private MC_CLASS8A mc8A;
  private MC_CLASSbA mcbA;
  private MC_CLASS8A mc8A2;
  private MC_CLASSbA mcbA2;

  private static String getString() {
    if (string == null) {
      string = StringTable.STR_INSAMPLER.readString();
    }

    return string;
  }

  private static MC_CLASSwA getMcwA() {
    if (mcwA == null) {
      mcwA =
          MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[0])
              .MC_METHODKC(StringTable.STR_PIPELINE_OVERLAY_LAYER_BLIT.readString())
              .MC_METHODLC(StringTable.STR_CORE_SCREENQUAD.readString())
              .MC_METHODMC(StringTable.STR_CORE_BLIT_SCREEN.readString())
              .MC_METHODNC(getString())
              .MC_METHODOC(new MC_CLASSaB(Optional.of(MC_CLASSeB.MC_FIELDdB), 7))
              .MC_METHODPC(false)
              .MC_METHODQC(MC_CLASSDB.MC_FIELDsA, MC_CLASStA.MC_FIELDtA)
              .MC_METHODRC();
    }

    return mcwA;
  }

  @Override
  public final void update() {
    try {
      VkGpuDevice vkGpuDevice =
          (VkGpuDevice)
              ClientSessionStateAdapter.memberAccessorBase69.readObject(MC_CLASSoA.MC_METHODWA());
      this.mc8A =
          (MC_CLASS8A)
              vkGpuDevice.gpuTextureFromVulkanImage(super.framebuffer.getColorAttachment());
      this.mcbA = MC_CLASSoA.MC_METHODWA().MC_METHODWB(this.mc8A);
      this.mc8A2 =
          (MC_CLASS8A)
              vkGpuDevice.gpuTextureFromVulkanImage(super.framebuffer.getDepthAttachment());
      MC_CLASS8A gpuTexture =
          (MC_CLASS8A)
              vkGpuDevice.gpuTextureFromVulkanImage(super.framebuffer2.getColorAttachment());
      this.mcbA2 = MC_CLASSoA.MC_METHODWA().MC_METHODWB(gpuTexture);
    } catch (Throwable exception) {
      ClientLog.onProtectedCharSeque(StringTable.STR_VULKANMODOVERLAY_FAILED_TO_WRAP_AT);
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public final void refresh() {
    this.mc8A = null;
    this.mcbA = null;
    this.mc8A2 = null;
    this.mcbA2 = null;
  }

  @Override
  public final void execute() {
    Throwable exception = null;

    {
      MC_CLASSvA renderPass =
          MC_CLASSoA.MC_METHODWA()
              .MC_METHODXA()
              .MC_METHOD8A(UnsafeMemory.directBufferUtil, this.mcbA, OptionalInt.empty());

      try {
        renderPass.MC_METHODiA(getMcwA());
        MC_CLASSoA.MC_METHODjA(renderPass);
        renderPass.MC_METHOD$A(
            getString(), this.mcbA2, MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDdA));
        renderPass.MC_METHOD_A(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODpA();
        }
      }
    }
  }

  public final MC_CLASS8A getColorAttachment() {
    return this.mc8A;
  }

  public final MC_CLASSbA getColorAttachmentView() {
    return this.mcbA;
  }

  public final MC_CLASS8A getDepthAttachment() {
    return this.mc8A2;
  }
}
