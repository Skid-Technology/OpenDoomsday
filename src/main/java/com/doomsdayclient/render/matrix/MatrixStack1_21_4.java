package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSnB;

public class MatrixStack1_21_4 extends MC_CLASSnB implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int id) {
    this.MC_FIELDfB = id;
  }

  @Override
  public int MC_METHODBD() {
    return this.MC_FIELDfB;
  }

  public int getInt() {
    return this.MC_METHODBD();
  }

  public void MC_METHODgD(boolean flag, boolean flag2) {}
}
