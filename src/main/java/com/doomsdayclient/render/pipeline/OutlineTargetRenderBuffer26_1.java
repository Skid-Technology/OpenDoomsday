package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSjF;

public final class OutlineTargetRenderBuffer26_1 extends MC_CLASSJB {
  public OutlineTargetRenderBuffer26_1() {
    super(
        (String) UnsafeMemory.directBufferUtil.get(), MC_CLASSjF.MC_FIELDyF, MC_CLASSjF.MC_FIELDSE);
  }

  public final void applyMcJB(
      MC_CLASSJB renderTarget,
      MC_CLASSWC depthTexture2,
      MC_CLASSaC depthTextureView2,
      MC_CLASSWC gpuTexture) {
    this.MC_FIELD0D = renderTarget.MC_FIELD0D;
    this.MC_FIELD$D = renderTarget.MC_FIELD$D;
    this.MC_FIELD_A = renderTarget.MC_METHODuL();
    this.MC_FIELDDB = renderTarget.MC_METHODtI();
    this.MC_FIELDAB = depthTexture2;
    this.MC_FIELDEB = depthTextureView2;
  }

  public final void update() {
    this.MC_FIELD_A = null;
    this.MC_FIELDDB = null;
    this.MC_FIELDAB = null;
    this.MC_FIELDEB = null;
  }

  public final void MC_METHODhL(int intValue, int intValue2) {}

  @Override
  public final void MC_METHODdL(int intValue, int intValue2) {}

  @Override
  public final void MC_METHODiL() {
    this.update();
  }
}
