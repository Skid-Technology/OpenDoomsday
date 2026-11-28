package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSbA;

public final class OutlineTargetRenderBuffer1_21_6 extends MC_CLASSRA {
  private MC_CLASS8A gpuTexture;

  public OutlineTargetRenderBuffer1_21_6() {
    super((String) UnsafeMemory.directBufferUtil.get(), true);
  }

  public final void applyRenderTarget(
      MC_CLASSRA renderTarget,
      MC_CLASS8A depthTexture2,
      MC_CLASSbA depthTextureView2,
      MC_CLASS8A gpuTexture2) {
    this.MC_FIELDIA = renderTarget.MC_FIELDIA;
    this.MC_FIELDJA = renderTarget.MC_FIELDJA;
    this.MC_FIELDlA = renderTarget.MC_METHOD1B();
    this.MC_FIELDmA = renderTarget.MC_METHODIA();
    this.MC_FIELDoA = depthTexture2;
    this.MC_FIELDpA = depthTextureView2;
    this.gpuTexture = gpuTexture2;
  }

  public final void update() {
    this.MC_FIELDlA = null;
    this.MC_FIELDmA = null;
    this.MC_FIELDoA = null;
    this.MC_FIELDpA = null;
    this.gpuTexture = null;
  }

  public final MC_CLASS8A getGpuTexture() {
    return this.gpuTexture;
  }

  public final void applyInt(int intValue, int intValue2) {}

  public final void updateInt(int intValue, int intValue2) {}

  public final void execute() {
    this.update();
  }
}
