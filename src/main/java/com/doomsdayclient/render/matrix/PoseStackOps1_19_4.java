package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSUB;

public class PoseStackOps1_19_4 extends PoseStackOps {
  private final MC_CLASSUB mcUB;

  public PoseStackOps1_19_4(MC_CLASSUB mcUB2) {
    this.mcUB = mcUB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcUB.MC_METHODFC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcUB.MC_METHODFC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcUB.MC_METHODZC(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcUB.MC_METHODGC(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcUB.MC_METHODHC(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcUB.MC_METHODaC(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcUB.MC_METHODIC();
  }

  @Override
  public void tick() {
    this.mcUB.MC_METHODTC();
  }
}
