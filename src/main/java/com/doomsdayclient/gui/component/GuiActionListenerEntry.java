package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.math.MathHelper;

public final class GuiActionListenerEntry {
  private double x = 1.0;
  private static double y = 10000.0;
  private double z = 3.0;
  private double minX = 1.0;

  public final void setDouble(double x2) {
    this.x = x2;
    this.x = MathHelper.getLong(this.x * y) / y;
    if (this.x > this.z) {
      this.x = this.z;
    } else {
      if (this.x < this.minX) {
        this.x = this.minX;
      }
    }
  }

  public final void applyDouble(double doubleValue) {
    this.x += doubleValue;
    this.x = MathHelper.getLong(this.x * y) / y;
    if (this.x > this.z) {
      this.x = this.z;
    } else {
      if (this.x < this.minX) {
        this.x = this.minX;
      }
    }
  }

  public final double getX() {
    return this.x;
  }

  @Override
  public final String toString() {
    return Double.toString(MathHelper.getLong(this.x * 10000.0) / 100.0);
  }
}
