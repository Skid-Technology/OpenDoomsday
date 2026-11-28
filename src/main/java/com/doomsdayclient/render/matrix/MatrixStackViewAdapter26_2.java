package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSLE;
import net.minecraft.obf.MC_CLASSOD;

public class MatrixStackViewAdapter26_2 extends MC_CLASSLE implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    MC_CLASSOD rgba8Unorm = MC_CLASSOD.MC_FIELD5B;
    this.MC_FIELDmC = new MatrixStackView26_2(rgba8Unorm, 16, 16, 0, index2);
  }

  public int getIndex() {
    return this.index;
  }
}
