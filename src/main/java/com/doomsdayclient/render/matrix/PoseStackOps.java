package com.doomsdayclient.render.matrix;

public abstract class PoseStackOps {
  public abstract PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3);

  public abstract PoseStackOps createPoseStackOps(
      double doubleValue, double doubleValue2, double doubleValue3);

  public abstract PoseStackOps createPoseStackOps(float floatValue, float floatValue2);

  public abstract PoseStackOps createPoseStackOps(
      int intValue, int intValue2, int intValue3, int intValue4);

  public abstract PoseStackOps createPoseStackOps(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract PoseStackOps computePoseStackOps(
      float floatValue, float floatValue2, float floatValue3);

  public abstract void execute();

  public abstract void tick();
}
