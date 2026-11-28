package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSdC;
import org.joml.Matrix4f;

public class GuiRenderMatrixAdapter extends MC_CLASSdC implements MatrixStackRenderHook {
  private Matrix4f matrix4f;

  public GuiRenderMatrixAdapter() {
    super("level");
  }

  @Override
  public MC_CLASSTF MC_METHODwT(Matrix4f matrix4f2) {
    this.matrix4f = matrix4f2;
    return super.MC_METHODwT(matrix4f2);
  }

  @Override
  public Matrix4f getMatrix4f() {
    return this.matrix4f;
  }
}
