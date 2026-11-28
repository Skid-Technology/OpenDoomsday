package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSEA;

public class PoseStackOps1_20_5 extends PoseStackOps {
  private final MC_CLASSEA mcEA;

  public PoseStackOps1_20_5(MC_CLASSEA mcEA2) {
    this.mcEA = mcEA2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float x, float y, float z) {
    this.mcEA.MC_METHODCB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(double x, double y, double z) {
    this.mcEA.MC_METHODCB(x, y, z);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcEA.MC_METHODDB(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcEA.MC_METHODEB(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcEA.MC_METHODFB(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcEA.MC_METHODGB(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {
    this.mcEA.MC_METHODHB();
  }

  @Override
  public void tick() {
    this.mcEA.MC_METHODIB();
  }
}
