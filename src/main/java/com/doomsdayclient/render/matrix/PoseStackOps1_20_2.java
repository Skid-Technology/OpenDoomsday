package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS_A;

public class PoseStackOps1_20_2 extends PoseStackOps {
  private final MC_CLASS_A mc_A;

  public PoseStackOps1_20_2(MC_CLASS_A mc_A2) {
    this.mc_A = mc_A2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mc_A.MC_METHODMB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mc_A.MC_METHODMB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mc_A.MC_METHODhB(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mc_A.MC_METHODNB(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mc_A.MC_METHODiB(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mc_A.MC_METHODOB(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mc_A.MC_METHODPB();
  }

  @Override
  public void tick() {
    this.mc_A.MC_METHODbB();
  }
}
