package com.doomsdayclient.module.combat.triggerbot;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public class ClickIntervalTimer {
  private int index;
  private float x;
  private float y;
  private float z;
  private double minX;
  private double minY;
  private double[] doubles;
  private int count;
  private static ProbeUtil probeUtil = new ProbeUtil();
  private float width;
  private boolean enabled;
  private boolean active;

  public ClickIntervalTimer() {
    this.applyFloat(1.0F, 1.0F, 0.0F);
    this.doubles = getDoubleArray();
    this.count = 0;
  }

  public final void applyFloat(float y2, float z2, float width2) {
    if (this.y != y2 || this.z != z2 || this.width != width2) {
      this.y = y2;
      this.z = z2;
      this.width = width2;
      this.update();
    }
  }

  private void update() {
    if (this.y == this.z) {
      this.x = this.y;
      this.minY = 20.0 / this.x;
    } else {
      float difference = this.z - this.y;
      double difference2 = probeUtil.getDouble() - 0.5;
      this.x = (float) (this.y + difference / 2.0F + difference2 * difference);
      this.minY = 20.0 / this.x;
    }
  }

  public final void refresh() {
    this.index++;
    if (this.index % 40 == 0) {
      this.doubles = getDoubleArray();
      this.count = 0;
    }

    if (this.index % 30 == 0) {
      this.update();
    }

    if (this.index > 300000) {
      this.index = 0;
      this.minX = 0.0;
    }
  }

  private static double[] getDoubleArray() {
    double[] doubleArray = null;
    double doubleValue = 10.0;

    for (int index2 = 0; index2 < 1024; index2++) {
      double[] doubleValues = new double[20];
      double total = 0.0;

      for (int doubleValueIndex = 0; doubleValueIndex < doubleValues.length; doubleValueIndex++) {
        doubleValues[doubleValueIndex] = probeUtil.getDouble() * 1.1 - 0.5;
        total += doubleValues[doubleValueIndex];
      }

      if (MathHelper.getDouble2(total) < doubleValue) {
        doubleValue = MathHelper.getDouble2(total);
        doubleArray = doubleValues;
        if (doubleValue < 0.05) {
          break;
        }
      }
    }

    return doubleArray;
  }

  public final boolean isActive() {
    byte byteValue = 0;
    if (this.index - MathHelper.getLong(this.minX)
        > MathHelper.getDouble(2.0, MathHelper.getDouble4(this.minY) * 2.0)) {
      this.minX = this.index;
    }

    if (MathHelper.getLong(this.minX) - this.index
        > MathHelper.getDouble(2.0, MathHelper.getDouble4(this.minY) * 2.0)) {
      this.minX = this.index;
    }

    if (MathHelper.getLong(this.minX) <= this.index) {
      if (this.doubles == null) {
        this.doubles = getDoubleArray();
        this.count = 0;
      }

      this.minX = this.minX + (this.minY + this.doubles[this.count++ % this.doubles.length]);
      byteValue = 1;
    }

    if (this.width > 0.0F) {
      if (this.active) {
        if (byteValue != 0) {
          byteValue = 0;
          this.active = false;
        }
      } else if (probeUtil.getFloat() < this.width && this.enabled && byteValue == 0) {
        byteValue = 1;
        this.active = true;
      }
    }

    this.enabled = ((byteValue != 0));
    return ((byteValue != 0));
  }
}
