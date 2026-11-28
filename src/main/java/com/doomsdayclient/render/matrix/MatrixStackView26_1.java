package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSbA;

public class MatrixStackView26_1 extends MC_CLASSQB {
  public MC_CLASSbA mcbA;

  public MatrixStackView26_1(
      Object textureFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(15, "", (MC_CLASSKB) textureFormat, intValue, intValue2, 1, intValue3, intValue4);
  }

  public Object getObject() {
    if (this.mcbA == null) {
      this.mcbA = (MC_CLASSbA) DrawContextHelper.findObject(this);
    }

    return this.mcbA;
  }

  @Override
  public int MC_METHODID(int intValue) {
    return super.MC_METHODID(intValue);
  }

  @Override
  public int MC_METHODJD(int intValue) {
    return super.MC_METHODJD(intValue);
  }

  @Override
  public int MC_METHODKD() {
    return super.MC_METHODKD();
  }

  @Override
  public MC_CLASSKB MC_METHODLD() {
    return super.MC_METHODLD();
  }

  public String MC_METHODMD() {
    return "";
  }

  @Override
  public void MC_METHODiB() {}

  public boolean MC_METHODND() {
    return false;
  }
}
