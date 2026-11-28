package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZC;

public class MatrixStackView26_2 extends MC_CLASSYD {
  public MC_CLASSZC mcZC;

  public MatrixStackView26_2(
      Object gpuFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(
        15,
        "",
        (MC_CLASSOD) gpuFormat,
        intValue,
        intValue2,
        1,
        intValue3,
        intValue4,
        GlFramebufferPool1_21_5.getMcbD());
  }

  public Object getObject() {
    if (this.mcZC == null) {
      this.mcZC = (MC_CLASSZC) DrawContextHelper.findObject(this);
    }

    return this.mcZC;
  }

  @Override
  public int MC_METHODXF(int intValue) {
    return super.MC_METHODXF(intValue);
  }

  @Override
  public int MC_METHODYF(int intValue) {
    return super.MC_METHODYF(intValue);
  }

  @Override
  public int MC_METHODZF() {
    return super.MC_METHODZF();
  }

  @Override
  public MC_CLASSOD MC_METHODaF() {
    return super.MC_METHODaF();
  }

  public String MC_METHODbF() {
    return "";
  }

  @Override
  public void MC_METHODuC() {}

  public boolean MC_METHODcF() {
    return false;
  }
}
