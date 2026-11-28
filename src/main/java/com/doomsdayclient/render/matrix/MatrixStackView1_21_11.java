package com.doomsdayclient.render.matrix;

import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSoB;

public class MatrixStackView1_21_11 extends MC_CLASSoB {
  public MC_CLASSkA mckA;

  public MatrixStackView1_21_11(
      Object textureFormat, int intValue, int intValue2, int intValue3, int intValue4) {
    super(
        15,
        "",
        (MC_CLASSlB) textureFormat,
        intValue,
        intValue2,
        1,
        MathHelper.computeInt(1, intValue3),
        intValue4);
  }

  public Object getObject() {
    if (this.mckA == null) {
      this.mckA = MC_CLASScA.MC_METHODiA().MC_METHODBC(this);
    }

    return this.mckA;
  }

  public String MC_METHODmD() {
    return "";
  }

  @Override
  public void MC_METHODPC() {}

  public boolean MC_METHODnD() {
    return false;
  }
}
