package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSLB;

public class PoseStackOps1_21_4 extends PoseStackOps {
  public MC_CLASSLB mcLB;

  public PoseStackOps1_21_4(MC_CLASSLB mcLB2) {
    this.mcLB = mcLB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcLB.MC_METHODbC(floatValue, floatValue2, floatValue3);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      double floatValue, double floatValue2, double floatValue3) {
    this.mcLB.MC_METHODbC((float) floatValue, (float) floatValue2, (float) floatValue3);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcLB.MC_METHODcC(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcLB.MC_METHODdC(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcLB.MC_METHODeC(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcLB.MC_METHODfC(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {}

  @Override
  public void tick() {}
}
