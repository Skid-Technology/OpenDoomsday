package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;

public class WorldProjectionHelper1_14 extends WorldProjectionHelper {
  public MC_CLASSxA mcxA;
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public void tick() {}

  @Override
  public void update() {}

  @Override
  public void execute() {
    MC_CLASSwA projectedView = this.mcCA.MC_METHOD7A().MC_FIELDZA.MC_METHOD8A();
    this.applyDouble(projectedView.MC_FIELDaA, projectedView.MC_FIELDbA, projectedView.MC_FIELDcA);
  }

  @Override
  public void applyDouble(double x, double y, double z) {
    if (this.mcxA == null) {
      this.mcxA = new MC_CLASSxA();
    }

    this.mcxA.MC_METHODlC(x, y, z);
  }

  @Override
  public boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return (!(this.mcxA == null)
        && (this.mcxA.MC_METHODmC(
            doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)));
  }

  public boolean matchesMcbA(MC_CLASSbA axisAlignedBB) {
    return this.matchesDouble(
        axisAlignedBB.MC_FIELDQB,
        axisAlignedBB.MC_FIELDRB,
        axisAlignedBB.MC_FIELDSB,
        axisAlignedBB.MC_FIELDTB,
        axisAlignedBB.MC_FIELDUB,
        axisAlignedBB.MC_FIELDVB);
  }

  @Override
  public boolean matchesObject(Object axisAlignedBB) {
    return this.matchesMcbA((MC_CLASSbA) axisAlignedBB);
  }

  public boolean matchesMclA(MC_CLASSlA blockPos) {
    return (!(this.mcxA == null)
        && (this.mcxA.MC_METHODmC(
            blockPos.MC_METHODMD(),
            blockPos.MC_METHODND(),
            blockPos.MC_METHODOD(),
            blockPos.MC_METHODMD() + 1,
            blockPos.MC_METHODND() + 1,
            blockPos.MC_METHODOD() + 1)));
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMclA((MC_CLASSlA) blockPos);
  }
}
