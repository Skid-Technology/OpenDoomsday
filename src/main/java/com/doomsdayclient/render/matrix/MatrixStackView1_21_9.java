package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;

public class MatrixStackView1_21_9 extends MC_CLASSmA {
  public MC_CLASSnA mcnA;

  public MatrixStackView1_21_9(
      Object textureFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(15, "", (MC_CLASSiA) textureFormat, intValue, intValue2, 1, intValue3, intValue4);
  }

  public Object getObject() {
    if (this.mcnA == null) {
      this.mcnA = MC_CLASSJA.MC_METHODeA().MC_METHODfA(this);
    }

    return this.mcnA;
  }

  @Override
  public int MC_METHODZB(int intValue) {
    return super.MC_METHODZB(intValue);
  }

  @Override
  public int MC_METHODaB(int intValue) {
    return super.MC_METHODaB(intValue);
  }

  @Override
  public int MC_METHODbB() {
    return super.MC_METHODbB();
  }

  @Override
  public MC_CLASSiA MC_METHODcB() {
    return super.MC_METHODcB();
  }

  public String MC_METHODdB() {
    return "";
  }

  @Override
  public void MC_METHODcA() {}

  public boolean MC_METHODeB() {
    return false;
  }
}
