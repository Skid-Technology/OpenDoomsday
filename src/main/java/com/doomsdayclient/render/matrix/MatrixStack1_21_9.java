package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;

public class MatrixStack1_21_9 extends MC_CLASS0A implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int index2) {
    this.index = index2;
    MC_CLASSiA rgba8 = MC_CLASSiA.MC_FIELDKA;
    MatrixStackView26_1 texture = new MatrixStackView26_1(rgba8, 16, 16, 0, index2);
    this.MC_FIELDYA = (MC_CLASSjA) texture;
  }

  public int getIndex() {
    return this.index;
  }

  public void MC_METHODfB(boolean flag, boolean flag2) {}
}
