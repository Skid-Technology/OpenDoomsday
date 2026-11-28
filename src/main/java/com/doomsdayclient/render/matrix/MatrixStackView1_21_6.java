package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSbB;

public class MatrixStackView1_21_6 extends MC_CLASS6A {
  public MC_CLASSOB mcOB;

  public MatrixStackView1_21_6(
      Object textureFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(15, "", (MC_CLASSbB) textureFormat, intValue, intValue2, 1, intValue3, intValue4);
  }

  public Object getObject() {
    if (this.mcOB == null) {
      this.mcOB = MC_CLASSSB.MC_METHOD_B().MC_METHODAC(this);
    }

    return this.mcOB;
  }

  @Override
  public int MC_METHOD2C(int intValue) {
    return super.MC_METHOD2C(intValue);
  }

  @Override
  public int MC_METHOD3C(int intValue) {
    return super.MC_METHOD3C(intValue);
  }

  @Override
  public int MC_METHOD4C() {
    return super.MC_METHOD4C();
  }

  @Override
  public MC_CLASSbB MC_METHOD5C() {
    return super.MC_METHOD5C();
  }

  public String MC_METHOD6C() {
    return "";
  }

  @Override
  public void MC_METHOD0B() {}

  public boolean MC_METHOD7C() {
    return false;
  }
}
