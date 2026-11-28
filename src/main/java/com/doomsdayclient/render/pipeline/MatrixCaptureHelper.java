package com.doomsdayclient.render.pipeline;

public class MatrixCaptureHelper {
  public double x;
  public double y;
  public double z;
  public double minX;

  public final void applyDouble(double x2, double y2, double z2, double minX2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.minX = minX2;
  }

  public final void update() {
    double minX2 = 1.0 / this.minX * 0.5;
    this.x = this.x * minX2 + 0.5;
    this.y = this.y * minX2 + 0.5;
    this.z = this.z * minX2 + 0.5;
    this.minX = minX2;
  }
}
