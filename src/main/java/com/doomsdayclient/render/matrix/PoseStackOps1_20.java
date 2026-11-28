package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSHB;

public class PoseStackOps1_20 extends PoseStackOps {
  private final MC_CLASSHB mcHB;

  public PoseStackOps1_20(MC_CLASSHB mcHB2) {
    this.mcHB = mcHB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcHB.MC_METHODfB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcHB.MC_METHODfB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcHB.MC_METHODgB(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcHB.MC_METHOD1B(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcHB.MC_METHODhB(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcHB.MC_METHOD2B(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcHB.MC_METHODiB();
  }

  @Override
  public void tick() {
    this.mcHB.MC_METHODuB();
  }
}
