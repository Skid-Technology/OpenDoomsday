package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSIC;

public class PoseStackOps1_21 extends PoseStackOps {
  public MC_CLASSIC mcIC;

  public PoseStackOps1_21(MC_CLASSIC mcIC2) {
    this.mcIC = mcIC2;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcIC.MC_METHODtE(floatValue, floatValue2, floatValue3);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      double floatValue, double floatValue2, double floatValue3) {
    this.mcIC.MC_METHODtE((float) floatValue, (float) floatValue2, (float) floatValue3);
    return this;
  }

  @Override
  public PoseStackOps computePoseStackOps(float floatValue, float floatValue2, float floatValue3) {
    this.mcIC.MC_METHODuE(floatValue, floatValue2, floatValue3);
    return null;
  }

  @Override
  public PoseStackOps createPoseStackOps(float floatValue, float floatValue2) {
    this.mcIC.MC_METHODvE(floatValue, floatValue2);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcIC.MC_METHODwE(floatValue, floatValue2, floatValue3, floatValue4);
    return this;
  }

  @Override
  public PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.mcIC.MC_METHODxE(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  @Override
  public void execute() {}

  @Override
  public void tick() {}
}
