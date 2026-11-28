package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSlC;
import net.minecraft.obf.MC_CLASSzB;

public class WorldProjectionHelper1_13 extends WorldProjectionHelper {
  public MC_CLASSlC mclC;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void tick() {}

  @Override
  public void update() {}

  @Override
  public void execute() {
    MC_CLASSzB renderManager = this.mcAA.MC_METHODED();
    this.applyDouble(renderManager.MC_FIELDWC, renderManager.MC_FIELDXC, renderManager.MC_FIELDYC);
  }

  @Override
  public void applyDouble(double x, double y, double z) {
    if (this.mclC == null) {
      this.mclC = new MC_CLASSlC();
    }

    this.mclC.MC_METHODvF(x, y, z);
  }

  @Override
  public boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return (!(this.mclC == null)
        && (this.mclC.MC_METHODwF(
            doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)));
  }

  public boolean matchesMcXB(MC_CLASSXB axisAlignedBB) {
    return this.matchesDouble(
        axisAlignedBB.MC_FIELDhB,
        axisAlignedBB.MC_FIELDlB,
        axisAlignedBB.MC_FIELDjB,
        axisAlignedBB.MC_FIELDgB,
        axisAlignedBB.MC_FIELDkB,
        axisAlignedBB.MC_FIELDiB);
  }

  @Override
  public boolean matchesObject(Object axisAlignedBB) {
    return this.matchesMcXB((MC_CLASSXB) axisAlignedBB);
  }

  public boolean matchesMcgA(MC_CLASSgA blockPos) {
    return (!(this.mclC == null)
        && (this.mclC.MC_METHODwF(
            blockPos.MC_METHOD1A(),
            blockPos.MC_METHOD2A(),
            blockPos.MC_METHOD3A(),
            blockPos.MC_METHOD1A() + 1,
            blockPos.MC_METHOD2A() + 1,
            blockPos.MC_METHOD3A() + 1)));
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMcgA((MC_CLASSgA) blockPos);
  }
}
