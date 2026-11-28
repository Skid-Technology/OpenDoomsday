package com.doomsdayclient.render.matrix;

import java.util.concurrent.Executor;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;

public class MatrixStack1_17 extends MC_CLASSdB implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int id) {
    this.MC_FIELDCB = id;
  }

  @Override
  public int MC_METHODJC() {
    return this.MC_FIELDCB;
  }

  public int getInt() {
    return this.MC_METHODJC();
  }

  public void MC_METHODKC(MC_CLASSeB resourceManager) {}

  public void MC_METHODLC(
      MC_CLASSfB textureManager,
      MC_CLASSeB resourceManager,
      MC_CLASSOA resourceLocation,
      Executor executor) {}

  public void MC_METHODMC(boolean flag, boolean flag2) {}
}
