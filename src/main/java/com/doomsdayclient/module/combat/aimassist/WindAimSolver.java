package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public final class WindAimSolver extends AimCurveModel {
  public static ProbeUtil probeUtil = new ProbeUtil();
  private static WindNoiseState windNoiseState;
  public double x = 0.15;
  public double y = 3.0;
  private float z = 1.0F;
  private double minX = 9.0;
  private double minY = 3.0;
  private double minZ = 40.0;
  private int index = 0;
  private int count;
  private boolean enabled;
  private int size = 1000;
  private double maxX;
  private double maxY;
  private double maxZ;
  private double motionX;
  private double motionY;
  private double motionZ;
  private double speed;
  private double range;
  private double distance;
  private double scale;
  private double factor;
  private double value;
  private double step;
  private double offset;
  private double angle;
  private double x2;
  private boolean active;
  private double x3;
  private double x4;
  private double x5;
  private double x6;
  private double x7;
  private double x8;
  private double x9;
  private boolean visible;
  private double x10;
  private double x11;
  private double x12;
  private double x13;

  public WindAimSolver() {
    if (windNoiseState == null) {
      windNoiseState = new WindNoiseState();
    }
  }

  public final void setZ(float z2) {
    this.z = z2;
  }

  private void applyDouble(double maxZ2, double motionX2, boolean flag) {
    if (!flag
        && !(MathHelper.getDouble2(maxZ2 - this.maxZ) > 20.0)
        && !(MathHelper.getDouble2(motionX2 - this.motionX) > 20.0)) {
      this.maxZ = this.maxZ + (maxZ2 - this.maxZ) * 0.5;
      this.motionX = this.motionX + (motionX2 - this.motionX) * 0.5;
      this.x5 = this.x5 + ((this.maxZ - this.x3) / 0.05 - this.x5) * 0.35;
      this.x6 = this.x6 + ((this.motionX - this.x4) / 0.05 - this.x6) * 0.25;
      this.x3 = this.maxZ;
      this.x4 = this.motionX;
    } else {
      this.maxZ = maxZ2;
      this.motionX = motionX2;
      this.x3 = maxZ2;
      this.x4 = motionX2;
      this.x5 = 0.0;
      this.x6 = 0.0;
    }
  }

  private static double createDouble(double doubleValue, double doubleValue2) {
    double doubleValue3;
    if ((doubleValue3 = MathHelper.getDouble2(doubleValue)) <= doubleValue2) {
      return 0.0;
    } else {
      return doubleValue3 >= doubleValue2 * 2.0
          ? doubleValue
          : doubleValue * (doubleValue3 - doubleValue2) / doubleValue2;
    }
  }

  private void update() {
    ProbeUtil probeUtil2 = probeUtil;
    this.x9 = this.x9 + (-0.1 * this.x9 + probeUtil2.readDouble() * 0.03);
    double product = 0.82 * (1.0 + this.x9);
    double product2 = createDouble(this.x5, 4.0) * product;
    double product3 = createDouble(this.x6, 6.0) * product * 0.3;
    this.x7 = this.x7 + createDouble((product2 - this.x7) * 0.4, -25.0, 25.0);
    this.x8 = this.x8 + createDouble((product3 - this.x8) * 0.4, -25.0, 25.0);
  }

  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double minZ2,
      boolean flag) {
    this.minX = 9.0;
    this.minY = 3.0;
    this.minZ = minZ2;
    this.maxX = doubleValue * this.x;
    this.maxY = doubleValue2 * this.x;
    this.active = true;
    this.applyDouble(doubleValue3 * this.x, doubleValue4 * this.x, flag || !this.visible);
    this.visible = true;
    if (flag) {
      this.x7 = 0.0;
      this.x8 = 0.0;
      this.size = 1000;
    } else {
      this.update();
    }

    if (this.isValid()) {
      this.index = 0;
      this.refresh();
    } else {
      boolean shortDelay = !flag && this.size < 20;
      this.enabled = shortDelay;
      this.index = 1;
      this.count = this.getInt(shortDelay ? 0.6 : 1.0);
      this.refresh();
    }
  }

  private void refresh() {
    double x72;
    this.maxX = this.maxX + ((x72 = this.x7) + this.createDouble(x72, true)) * 0.05;
    double x82;
    this.maxY = this.maxY + ((x82 = this.x8) + this.createDouble(x82, false)) * 0.05;
  }

  private double createDouble(double doubleValue, boolean flag) {
    ProbeUtil probeUtil2 = probeUtil;
    if (flag) {
      this.x10 =
          this.x10
              + (-0.25 * this.x10
                  + probeUtil2.readDouble() * 0.09 * MathHelper.getDouble2(doubleValue));
      return this.x10;
    } else {
      this.x11 =
          this.x11
              + (-0.25 * this.x11
                  + probeUtil2.readDouble() * 0.07 * MathHelper.getDouble2(doubleValue));
      return this.x11;
    }
  }

  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double minZ2) {
    this.minX = 9.0;
    this.minY = 3.0;
    this.minZ = minZ2;
    double maxX2 = doubleValue * this.x;
    double maxY2 = doubleValue2 * this.x;
    if (MathHelper.getDouble2(maxX2 - this.maxX) > this.x * 1.5
        || MathHelper.getDouble2(maxY2 - this.maxY) > this.x * 1.5) {
      if (this.index == 2) {
        this.motionY = this.motionY + (maxX2 - this.maxX);
        this.motionZ = this.motionZ + (maxY2 - this.maxY);
      }

      this.maxX = maxX2;
      this.maxY = maxY2;
    }

    this.applyDouble(doubleValue3 * this.x, doubleValue4 * this.x, false);
    this.update();
    if (this.index == 0) {
      this.size++;
      this.refresh();
      if (!this.isValid()) {
        this.enabled = true;
        this.index = 1;
        this.count = this.getInt(0.6);
      }
    } else {
      this.advanceCurve();
    }
  }

  @Override
  public final boolean isActive() {
    return this.active
        && (this.index != 0
            || MathHelper.getDouble2(this.x7) > 0.5
            || MathHelper.getDouble2(this.x8) > 0.5);
  }

  @Override
  public final AimRotationStep getAimRotationStep() {
    ProbeUtil probeUtil2 = probeUtil;
    this.x12 = this.x12 + (-0.6 * this.x12 + probeUtil2.readDouble() * 0.025);
    this.x13 = this.x13 + (-0.6 * this.x13 + probeUtil2.readDouble() * 0.02);
    return new AimRotationStep(
        (int) MathHelper.getLong((this.maxX + this.x12) / this.x),
        (int) MathHelper.getLong((this.maxY + this.x13) / this.x),
        null);
  }

  private double getDouble() {
    return MathHelper.getDouble(0.8, this.y);
  }

  private boolean isValid() {
    double doubleValue =
        MathHelper.getDouble(0.5, MathHelper.readDouble(3.0, this.getDouble() * 0.35));
    double difference = this.maxZ - this.maxX;
    double difference2 = this.motionX - this.maxY;
    return (difference * difference + difference2 * difference2 <= doubleValue * doubleValue);
  }

  private void clearState() {
    this.index = 0;
    this.size = 0;
  }

  private static double getDouble(double doubleValue) {
    double quotient = MathHelper.getDouble2(doubleValue) / MathHelper.getDouble7(2.0);
    double quotient2 = 1.0 / (1.0 + quotient * 0.3275911);
    double difference =
        1.0
            - ((((quotient2 * 1.061405429 - 1.453152027) * quotient2 + 1.421413741) * quotient2
                            - 0.284496736)
                        * quotient2
                    + 0.254829592)
                * quotient2
                * MathHelper.getDouble11(-quotient * quotient);
    return doubleValue >= 0.0 ? 0.5 * (difference + 1.0) : 0.5 * (1.0 - difference);
  }

  private static double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    if (doubleValue < doubleValue2) {
      return doubleValue2;
    } else {
      return doubleValue > doubleValue3 ? doubleValue3 : doubleValue;
    }
  }

  private int getInt(double doubleValue) {
    double product =
        windNoiseState.x * doubleValue * MathHelper.getDouble11(probeUtil.readDouble() * 0.2);
    return MathHelper.computeInt(1, (int) MathHelper.getLong(product / 50.0));
  }

  private void advanceCurve() {
    if (this.index == 1 || this.index == 3) {
      if (--this.count > 0) {
        this.refresh();
        return;
      }

      if (this.isValid()) {
        this.clearState();
        this.refresh();
        return;
      }

      ProbeUtil probeUtil2 = probeUtil;
      WindNoiseState windNoiseState2 = windNoiseState;
      double difference = this.maxZ - this.maxX;
      double difference2 = this.motionX - this.maxY;
      double doubleValue =
          MathHelper.getDouble7(difference * difference + difference2 * difference2);
      double doubleValue2 = this.getDouble();
      double doubleValue3 =
          this.enabled
              ? probeUtil2.createDouble(0.97, 0.03, 0.88, 1.02)
              : probeUtil2.createDouble(windNoiseState2.minX, 0.04, 0.8, 1.06);
      double product = probeUtil2.readDouble() * (this.enabled ? 0.02 : 0.035) * doubleValue;
      double doubleValue4 = doubleValue > 1.0E-6 ? -difference2 / doubleValue : 0.0;
      double doubleValue5 = doubleValue > 1.0E-6 ? difference / doubleValue : 0.0;
      this.speed = difference * (doubleValue3 - 1.0) + doubleValue4 * product;
      this.range = difference2 * (doubleValue3 - 1.0) + doubleValue5 * product;
      this.motionY = this.maxX;
      this.motionZ = this.maxY;
      double quotient =
          MathHelper.getDouble9(doubleValue / doubleValue2 + 1.0) / MathHelper.getDouble9(2.0);
      double doubleValue6 =
          createDouble(
              MathHelper.createDouble(this.minZ / 40.0, 0.6)
                  * MathHelper.createDouble((double) MathHelper.computeFloat(1.0F, this.z), 0.15),
              0.6,
              1.5);
      double product2 =
          (windNoiseState2.y + windNoiseState2.z * quotient)
              / doubleValue6
              * MathHelper.getDouble11(probeUtil2.readDouble() * 0.12);
      this.value =
          createDouble(
              probeUtil2.createDouble(0.5, 0.05)
                  * MathHelper.createDouble(9.0 / MathHelper.getDouble(1.0, this.minX), 0.2),
              0.18,
              0.5);
      this.step = MathHelper.getDouble(0.05, product2 * 0.75);
      this.distance = this.step * MathHelper.getDouble11(2.6 * this.value);
      this.scale = 0.0;
      this.factor = 0.0;
      this.offset = 0.0;
      this.angle = 0.0;
      double doubleValue7 = difference >= 0.0 ? windNoiseState2.minY : -windNoiseState2.minY;
      this.x2 =
          (windNoiseState2.minZ + probeUtil2.readDouble() * windNoiseState2.minZ * 0.5)
              * doubleValue7
              * (this.enabled ? 0.3 : 1.0);
      this.index = 2;
    }

    ProbeUtil probeUtil3 = probeUtil;
    WindNoiseState windNoiseState3 = windNoiseState;
    this.motionY = this.motionY + this.x7 * 0.05;
    this.motionZ = this.motionZ + this.x8 * 0.05;
    this.factor =
        this.factor + (-0.2 * this.factor + probeUtil3.readDouble() * windNoiseState3.maxX);
    this.scale =
        MathHelper.readDouble(1.0, this.scale + 0.05 / this.distance * (1.0 + this.factor));
    double product3 = 6.0E-4 * createDouble(this.minY, 0.0, 10.0);
    this.angle =
        this.angle + (-0.3 * this.angle - 0.12 * this.offset + probeUtil3.readDouble() * product3);
    this.offset = this.offset + this.angle;
    double sum = this.maxZ + this.speed;
    double sum2 = this.motionX + this.range;
    double difference3 = sum - this.motionY;
    double difference4 = sum2 - this.motionZ;
    double doubleValue8 =
        MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4);
    double doubleValue9;
    double doubleValue10 =
        (doubleValue9 = this.scale * this.distance) <= 0.0
            ? 0.0
            : MathHelper.readDouble(
                1.0,
                getDouble(MathHelper.getDouble9(doubleValue9 / this.step) / this.value)
                    / getDouble(2.6));
    if (this.scale >= 1.0) {
      doubleValue10 = 1.0;
    }

    double doubleValue11 = MathHelper.getDouble13(Math.PI * this.scale);
    double product4 =
        (this.x2 * 4.0 * this.scale * (1.0 - this.scale) + this.offset * doubleValue11)
            * doubleValue8;
    double doubleValue12 = doubleValue8 > 1.0E-6 ? -difference4 / doubleValue8 : 0.0;
    double doubleValue13 = doubleValue8 > 1.0E-6 ? difference3 / doubleValue8 : 0.0;
    this.maxX = this.motionY + difference3 * doubleValue10 + doubleValue12 * product4;
    this.maxY = this.motionZ + difference4 * doubleValue10 + doubleValue13 * product4;
    if (this.scale >= 1.0) {
      if (this.isValid()) {
        this.clearState();
        return;
      }

      this.index = 3;
      this.enabled = true;
      double product5 = 130.0 * MathHelper.getDouble11(probeUtil.readDouble() * 0.3);
      this.count = MathHelper.computeInt(1, (int) MathHelper.getLong(product5 / 50.0));
    }

    return;
  }
}
