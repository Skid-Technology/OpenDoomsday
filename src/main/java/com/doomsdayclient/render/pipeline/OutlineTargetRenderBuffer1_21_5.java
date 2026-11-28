package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;

public final class OutlineTargetRenderBuffer1_21_5 extends MC_CLASSTA {
  private MC_CLASSkB gpuTexture;

  public OutlineTargetRenderBuffer1_21_5() {
    super((String) UnsafeMemory.directBufferUtil.get(), true);
  }

  public final void applyRenderTarget(
      MC_CLASSTA renderTarget,
      MC_CLASSkB depthTexture,
      MC_CLASSkA depthTextureView,
      MC_CLASSkB gpuTexture2) {
    this.MC_FIELD8A = renderTarget.MC_FIELD8A;
    this.MC_FIELD9A = renderTarget.MC_FIELD9A;
    this.MC_FIELD5A = renderTarget.MC_METHODZC();
    this.MC_FIELD6A = renderTarget.MC_METHODkA();
    this.MC_FIELD$A = depthTexture;
    this.MC_FIELD_A = depthTextureView;
    this.gpuTexture = gpuTexture2;
  }

  public final void update() {
    this.MC_FIELD5A = null;
    this.MC_FIELD6A = null;
    this.MC_FIELD$A = null;
    this.MC_FIELD_A = null;
    this.gpuTexture = null;
  }

  public final MC_CLASSkB getGpuTexture() {
    return this.gpuTexture;
  }

  public final void applyInt(int intValue, int intValue2) {}

  public final void updateInt(int intValue, int intValue2) {}

  public final void execute() {
    this.update();
  }
}
