package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSXI;
import net.minecraft.obf.MC_CLASSjF;

public class MatrixStackViewAdapter26_3 extends MC_CLASSXI implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    MC_CLASSjF rgba8Unorm = MC_CLASSjF.MC_FIELDyF;
    this.MC_FIELDTK = new MatrixStackView26_3(rgba8Unorm, 16, 16, 0, index2);
  }

  public int getIndex() {
    return this.index;
  }
}
