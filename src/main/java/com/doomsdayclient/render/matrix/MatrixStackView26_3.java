package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASSjF;

public class MatrixStackView26_3 extends MC_CLASSdG {
  public MC_CLASSaC mcaC;

  public MatrixStackView26_3(
      Object gpuFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(
        15,
        "",
        (MC_CLASSjF) gpuFormat,
        intValue,
        intValue2,
        1,
        intValue3,
        intValue4,
        GlFramebufferPool26_1.getMcgG());
  }

  public Object getObject() {
    if (this.mcaC == null) {
      this.mcaC = (MC_CLASSaC) DrawContextHelper.findObject(this);
    }

    return this.mcaC;
  }

  @Override
  public int MC_METHODpT(int intValue) {
    return super.MC_METHODpT(intValue);
  }

  @Override
  public int MC_METHODqT(int intValue) {
    return super.MC_METHODqT(intValue);
  }

  @Override
  public int MC_METHODrT() {
    return super.MC_METHODrT();
  }

  @Override
  public MC_CLASSjF MC_METHODsT() {
    return super.MC_METHODsT();
  }

  public String MC_METHODtT() {
    return "";
  }

  @Override
  public void MC_METHODeL() {}

  public boolean MC_METHODuT() {
    return false;
  }
}
