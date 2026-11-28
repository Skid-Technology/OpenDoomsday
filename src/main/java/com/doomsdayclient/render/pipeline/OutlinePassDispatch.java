package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.util.math.MathHelper;

public final class OutlinePassDispatch {
  private final double[] doubles = new double[2];
  private ViewportMatrixCapture viewportMatrixCapture;
  private double x;
  private double y;
  private double z;
  private double minX;
  private boolean enabled;
  private boolean active;

  public final void setViewportMatrixCapt(ViewportMatrixCapture viewportMatrixCapture2) {
    this.viewportMatrixCapture = viewportMatrixCapture2;
    viewportMatrixCapture2.execute();
    this.enabled = true;
    this.active = false;
  }

  public final void update() {
    this.active = true;
  }

  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (!this.active) {
      this.applyDouble(doubleValue, doubleValue2, doubleValue3);
      this.applyDouble(doubleValue4, doubleValue2, doubleValue3);
      this.applyDouble(doubleValue, doubleValue5, doubleValue3);
      this.applyDouble(doubleValue4, doubleValue5, doubleValue3);
      this.applyDouble(doubleValue, doubleValue2, doubleValue6);
      this.applyDouble(doubleValue4, doubleValue2, doubleValue6);
      this.applyDouble(doubleValue, doubleValue5, doubleValue6);
      this.applyDouble(doubleValue4, doubleValue5, doubleValue6);
    }
  }

  private void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    if (!this.active) {
      double[] doubles2 = this.doubles;
      this.viewportMatrixCapture.applyDouble(doubleValue, doubleValue2, doubleValue3, doubles2);
      if (!this.viewportMatrixCapture.isActive()) {
        this.active = true;
      } else if (this.enabled) {
        this.x = this.z = this.doubles[0];
        this.y = this.minX = this.doubles[1];
        this.enabled = false;
      } else {
        this.x = MathHelper.readDouble(this.x, this.doubles[0]);
        this.z = MathHelper.getDouble(this.z, this.doubles[0]);
        this.y = MathHelper.readDouble(this.y, this.doubles[1]);
        this.minX = MathHelper.getDouble(this.minX, this.doubles[1]);
      }
    }
  }

  public final boolean matchesInt(
      int intValue,
      int intValue2,
      int doubleValue,
      int doubleValue2,
      int intValue3,
      int[] integers) {
    if (this.active || intValue <= 0 || intValue2 <= 0) {
      return false;
    } else if (this.enabled) {
      integers[0] = 0;
      integers[1] = 0;
      integers[2] = 0;
      integers[3] = 0;
      return true;
    } else {
      double quotient = (double) doubleValue / intValue;
      double quotient2 = (double) doubleValue2 / intValue2;
      intValue = createInt((int) MathHelper.getDouble4(this.x * quotient) - intValue3, doubleValue);
      intValue2 =
          createInt((int) MathHelper.getDouble5(this.z * quotient) + intValue3, doubleValue);
      doubleValue =
          createInt(
              doubleValue2 - (int) MathHelper.getDouble5(this.minX * quotient2) - intValue3,
              doubleValue2);
      doubleValue2 =
          createInt(
              doubleValue2 - (int) MathHelper.getDouble4(this.y * quotient2) + intValue3,
              doubleValue2);
      integers[0] = intValue;
      integers[1] = doubleValue;
      integers[2] = MathHelper.computeInt(0, intValue2 - intValue);
      integers[3] = MathHelper.computeInt(0, doubleValue2 - doubleValue);
      return true;
    }
  }

  private static int createInt(int intValue, int intValue2) {
    if (intValue < 0) {
      return 0;
    } else {
      return intValue > intValue2 ? intValue2 : intValue;
    }
  }
}
