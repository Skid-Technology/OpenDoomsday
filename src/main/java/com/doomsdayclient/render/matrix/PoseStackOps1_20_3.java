package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSBB;

public class PoseStackOps1_20_3 extends PoseStackOps {
  private final MC_CLASSBB mcBB;

  public PoseStackOps1_20_3(MC_CLASSBB mcBB2) {
    this.mcBB = mcBB2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcBB.MC_METHODIB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcBB.MC_METHODIB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcBB.MC_METHODdB(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcBB.MC_METHODJB(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcBB.MC_METHODeB(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcBB.MC_METHODKB(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcBB.MC_METHODLB();
  }

  @Override
  public void tick() {
    this.mcBB.MC_METHODXB();
  }
}
