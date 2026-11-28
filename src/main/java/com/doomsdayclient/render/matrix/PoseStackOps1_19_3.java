package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSVB;

public class PoseStackOps1_19_3 extends PoseStackOps {
  private final MC_CLASSVB mcVB;

  public PoseStackOps1_19_3(MC_CLASSVB mcVB2) {
    this.mcVB = mcVB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcVB.MC_METHODEC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcVB.MC_METHODEC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcVB.MC_METHODYC(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcVB.MC_METHODFC(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcVB.MC_METHODGC(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcVB.MC_METHODZC(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcVB.MC_METHODHC();
  }

  @Override
  public void tick() {
    this.mcVB.MC_METHODSC();
  }
}
