package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSZC;

public final class OutlineTargetRenderBuffer1_21_9 extends MC_CLASSIB {
  public OutlineTargetRenderBuffer1_21_9() {
    super((String) UnsafeMemory.directBufferUtil.get(), true, MC_CLASSOD.MC_FIELD5B);
  }

  public final void applyMcIB(
      MC_CLASSIB renderTarget,
      MC_CLASSVC depthTexture2,
      MC_CLASSZC depthTextureView2,
      MC_CLASSVC gpuTexture) {
    this.MC_FIELDXB = renderTarget.MC_FIELDXB;
    this.MC_FIELDYB = renderTarget.MC_FIELDYB;
    this.MC_FIELD_A = renderTarget.MC_METHOD$C();
    this.MC_FIELDDB = renderTarget.MC_METHODsB();
    this.MC_FIELDAB = depthTexture2;
    this.MC_FIELDEB = depthTextureView2;
  }

  public final void update() {
    this.MC_FIELD_A = null;
    this.MC_FIELDDB = null;
    this.MC_FIELDAB = null;
    this.MC_FIELDEB = null;
  }

  public final void MC_METHODxC(int intValue, int intValue2) {}

  @Override
  public final void MC_METHODtC(int intValue, int intValue2) {}

  @Override
  public final void MC_METHODyC() {
    this.update();
  }
}
