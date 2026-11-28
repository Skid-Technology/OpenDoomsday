package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfC;

public class MatrixStack1_14 implements MC_CLASSeC, MatrixStackAccessor {
  public int index;

  public void MC_METHODKG(boolean flag, boolean flag2) {}

  public void MC_METHODLG() {}

  @Override
  public int MC_METHODEG() {
    return this.index;
  }

  public void setIndex(int index2) {
    this.index = index2;
  }

  public void MC_METHODMG(MC_CLASSfC iResourceManager) {}

  @Override
  public void setInt(int intValue) {
    this.setIndex(intValue);
  }

  public int getInt() {
    return this.MC_METHODEG();
  }
}
