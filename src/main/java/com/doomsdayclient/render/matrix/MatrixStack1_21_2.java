package com.doomsdayclient.render.matrix;

import java.util.concurrent.Executor;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;

public class MatrixStack1_21_2 extends MC_CLASSEA implements MatrixStackAccessor {
  public int index;

  @Override
  public void setInt(int id) {
    this.MC_FIELDCA = id;
  }

  @Override
  public int MC_METHODIA() {
    return this.MC_FIELDCA;
  }

  public int getInt() {
    return this.MC_METHODIA();
  }

  public void MC_METHODJA(MC_CLASSFA resourceManager) {}

  public void MC_METHODKA(
      MC_CLASSGA textureManager,
      MC_CLASSFA resourceManager,
      MC_CLASSHA resourceLocation,
      Executor executor) {}

  public void MC_METHODLA(boolean flag, boolean flag2) {}
}
