package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSYA;

public class PoseStackOps1_17 extends PoseStackOps {
  private final MC_CLASSYA mcYA;

  public PoseStackOps1_17(MC_CLASSYA mcYA2) {
    this.mcYA = mcYA2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcYA.MC_METHODsC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcYA.MC_METHODsC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcYA.MC_METHOD7C(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcYA.MC_METHODtC(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcYA.MC_METHODuC(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcYA.MC_METHOD8C(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcYA.MC_METHODvC();
  }

  @Override
  public void tick() {
    this.mcYA.MC_METHOD1C();
  }
}
