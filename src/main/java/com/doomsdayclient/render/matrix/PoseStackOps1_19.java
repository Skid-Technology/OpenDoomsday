package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASShA;

public class PoseStackOps1_19 extends PoseStackOps {
  private final MC_CLASShA mchA;

  public PoseStackOps1_19(MC_CLASShA mchA2) {
    this.mchA = mchA2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mchA.MC_METHODlA(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mchA.MC_METHODlA(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mchA.MC_METHOD6F(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mchA.MC_METHODzF(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mchA.MC_METHOD1F(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mchA.MC_METHOD7F(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mchA.MC_METHODoA();
  }

  @Override
  public void tick() {
    this.mchA.MC_METHOD3F();
  }
}
