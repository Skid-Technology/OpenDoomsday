package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSWA;

public class PoseStackOps1_18 extends PoseStackOps {
  private final MC_CLASSWA mcWA;

  public PoseStackOps1_18(MC_CLASSWA mcWA2) {
    this.mcWA = mcWA2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcWA.MC_METHODZC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcWA.MC_METHODZC(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcWA.MC_METHODnC(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcWA.MC_METHODaC(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcWA.MC_METHODbC(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcWA.MC_METHODoC(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcWA.MC_METHODcC();
  }

  @Override
  public void tick() {
    this.mcWA.MC_METHODhC();
  }
}
