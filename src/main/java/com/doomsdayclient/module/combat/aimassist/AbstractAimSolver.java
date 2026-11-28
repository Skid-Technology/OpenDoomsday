package com.doomsdayclient.module.combat.aimassist;

public abstract class AbstractAimSolver extends AimCurveModel {
  public double x = 0.15;
  public double y = 1.0;
  public double z = 180.0;
  public double minX = 1.0;
  public double minY = 2.0;
  public double minZ = 5.0;

  public abstract void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      boolean flag);

  public abstract void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4);

  public abstract boolean isInitialized();
}
