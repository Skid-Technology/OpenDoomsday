package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSwB;

public class PoseStackOps1_21_5 extends PoseStackOps {
  public MC_CLASSwB mcwB;

  public PoseStackOps1_21_5(Object value) {
    this.setObject(value);
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcwB.MC_METHODXJ(floatValue, floatValue2, floatValue3);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      double floatValue, double floatValue2, double floatValue3) {
    this.mcwB.MC_METHODXJ((float) floatValue, (float) floatValue2, (float) floatValue3);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcwB.MC_METHODGP(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcwB.MC_METHODHP(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcwB.MC_METHODIP(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcwB.MC_METHODJP(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  public void setObject(Object mcwB2) {
    this.mcwB = (MC_CLASSwB) mcwB2;
  }

  @Override
  public void execute() {}

  @Override
  public void tick() {}
}
