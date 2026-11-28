package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS6F;
import net.minecraft.obf.MC_CLASS9F;

public class MatrixStack1_15 extends MC_CLASS6F implements MatrixStackAccessor {
  public int index;

  public void MC_METHODkO(MC_CLASS9F iResourceManager) {}

  public void MC_METHODlO(boolean flag, boolean flag2) {}

  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public int MC_METHODcO() {
    return this.index;
  }

  @Override
  public void setInt(int intValue) {
    this.setIndex(intValue);
  }

  public int getInt() {
    return this.MC_METHODcO();
  }
}
