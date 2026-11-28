package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpB;

public class WorldProjectionHelper1_8 extends WorldProjectionHelper {
  public MC_CLASSVC mcVC;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void tick() {}

  @Override
  public void execute() {
    MC_CLASSpB renderManager = this.mcAA.MC_METHOD4C();
    this.applyDouble(renderManager.MC_FIELDRC, renderManager.MC_FIELDSC, renderManager.MC_FIELDTC);
  }

  @Override
  public void update() {}

  @Override
  public void applyDouble(double x, double y, double z) {
    if (this.mcVC == null) {
      this.mcVC = new MC_CLASSVC();
    }

    this.mcVC.MC_METHODOE(x, y, z);
  }

  public boolean matchesMcoA(MC_CLASSoA blockPos) {
    return (!(this.mcVC == null)
        && (this.mcVC.MC_METHODVF(
            blockPos.MC_METHOD6A(),
            blockPos.MC_METHOD7A(),
            blockPos.MC_METHOD8A(),
            blockPos.MC_METHOD6A() + 1,
            blockPos.MC_METHOD7A() + 1,
            blockPos.MC_METHOD8A() + 1)));
  }

  @Override
  public boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return (!(this.mcVC == null)
        && (this.mcVC.MC_METHODVF(
            doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)));
  }

  public boolean matchesMcWA(MC_CLASSWA axisAlignedBB) {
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
    return this.matchesMcWA((MC_CLASSWA) axisAlignedBB);
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMcoA((MC_CLASSoA) blockPos);
  }
}
