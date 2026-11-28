package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASSbB;

public class MatrixStack1_21_6 extends MC_CLASS4A implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    MC_CLASSbB rgba8 = MC_CLASSbB.MC_FIELDrB;
    MatrixStackView26_1 texture = new MatrixStackView26_1(rgba8, 16, 16, 0, index2);
    this.MC_FIELD6B = (MC_CLASS5A) texture;
  }

  public int getIndex() {
    return this.index;
  }

  public void MC_METHOD8C(boolean flag, boolean flag2) {}
}
