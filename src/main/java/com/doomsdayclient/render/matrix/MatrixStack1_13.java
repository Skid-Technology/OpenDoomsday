package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS3E;
import net.minecraft.obf.MC_CLASS4E;

public class MatrixStack1_13 implements MC_CLASS3E, MatrixStackAccessor {
  public int index;

  public void MC_METHOD8L(boolean flag, boolean flag2) {}

  public void MC_METHOD9L() {}

  @Override
  public int MC_METHODsL() {
    return this.index;
  }

  public void setIndex(int index2) {
    this.index = index2;
  }

  public void MC_METHOD0L(MC_CLASS4E iResourceManager) {}

  @Override
  public void setInt(int intValue) {
    this.setIndex(intValue);
  }

  public int getInt() {
    return this.MC_METHODsL();
  }
}
