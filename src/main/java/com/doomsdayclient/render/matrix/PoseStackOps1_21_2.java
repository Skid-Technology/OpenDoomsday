package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSdB;

public class PoseStackOps1_21_2 extends PoseStackOps {
  public MC_CLASSdB mcdB;

  public PoseStackOps1_21_2(MC_CLASSdB mcdB2) {
    this.mcdB = mcdB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcdB.MC_METHOD0D(floatValue, floatValue2, floatValue3);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      double floatValue, double floatValue2, double floatValue3) {
    this.mcdB.MC_METHOD0D((float) floatValue, (float) floatValue2, (float) floatValue3);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcdB.MC_METHOD$D(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcdB.MC_METHOD_D(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcdB.MC_METHODAE(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcdB.MC_METHODBE(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {}

  @Override
  public void tick() {}
}
