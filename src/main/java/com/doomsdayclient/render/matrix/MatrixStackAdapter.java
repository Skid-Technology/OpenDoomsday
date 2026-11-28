package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASSjC;

public class MatrixStackAdapter implements MC_CLASSZE, MatrixStackAccessor {
  public int index;

  public void MC_METHODHL(boolean flag, boolean flag2) {}

  public void MC_METHODIL() {}

  public void MC_METHODJL(MC_CLASSjC iResourceManager) {}

  @Override
  public int MC_METHOD8K() {
    return this.index;
  }

  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void setInt(int intValue) {
    this.setIndex(intValue);
  }

  public int getInt() {
    return this.MC_METHOD8K();
  }
}
