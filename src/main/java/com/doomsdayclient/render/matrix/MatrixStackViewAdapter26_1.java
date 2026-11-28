package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSKB;

public class MatrixStackViewAdapter26_1 extends MC_CLASS5B implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    MC_CLASSKB rgba8 = MC_CLASSKB.MC_FIELDnA;
    this.MC_FIELDCB = new MatrixStackView26_1(rgba8, 16, 16, 0, index2);
  }

  public int getIndex() {
    return this.index;
  }
}
