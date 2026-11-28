package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSZA;

public class MatrixStackViewAdapter1_21_5 extends MC_CLASSZA implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    this.MC_FIELDKA = new MatrixStackView1_21_5(MC_CLASSWA.MC_FIELDJA, 16, 16, 0, index2);
  }

  public int getIndex() {
    return this.index;
  }

  public void MC_METHODwA(boolean flag, boolean flag2) {}
}
