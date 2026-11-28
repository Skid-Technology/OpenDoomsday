package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public final class ExperimentAimSolver extends AbstractAimSolver {
  public static ProbeUtil probeUtil = new ProbeUtil();
  private static AimTargetPoint aimTargetPoint;
  private int index = 0;
  private int count;
  private int size;
  private int length;
  private boolean enabled;
  private boolean active;
  private double maxX;
  private double maxY;
  private final double[] doubles = new double[3];
  private final double[] doubles2 = new double[3];
  private int capacity;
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
  private final double[] doubles3 = new double[6];
  private final double[] doubles4 = new double[6];
  private double step;
  private double offset;
  private double angle;
  private double x2;
  private double x3;
  private double x4;
  private double x5;
  private double x6;
  private double x7;
  private int delay;
  private double x8;
  private double x9;
  private double x10;
  private double x11;
  private boolean visible;
  private boolean initialized;

  public ExperimentAimSolver() {
    if (aimTargetPoint == null) {
      aimTargetPoint = new AimTargetPoint();
    }
  }

  @Override
  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      boolean flag) {
    double product = doubleValue * super.x;
    double product2 = doubleValue2 * super.x;
    double product3 = doubleValue3 * super.x;
    double product4 = doubleValue4 * super.x;
    if (!flag && this.enabled) {
      this.applyDouble(product3, product4);
      this.updateDouble(product, product2, product3, product4);
    } else if (this.enabled && this.index == 2 && this.offset > this.step * 0.4) {
      this.active = true;
      this.applyDouble(product3, product4);
      this.updateDouble(product, product2, product3, product4);
    } else {
      double doubleValue5 = 1.0;
      this.applyDouble(product, product2, product3, product4, doubleValue5);
      this.updateDouble(product, product2, product3, product4);
    }
  }

  @Override
  public final void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    if (!this.enabled) {
      this.applyDouble(doubleValue, doubleValue2, doubleValue3, doubleValue4, true);
    } else {
      this.updateDouble(
          doubleValue * super.x,
          doubleValue2 * super.x,
          doubleValue3 * super.x,
          doubleValue4 * super.x);
    }
  }

  @Override
  public final boolean isActive() {
    return (this.enabled && this.visible);
  }

  @Override
  public final AimRotationStep getAimRotationStep() {
    return new AimRotationStep(
        (int) MathHelper.getLong(this.x10 / super.x),
        (int) MathHelper.getLong(this.x11 / super.x),
        null);
  }

  @Override
  public final boolean isInitialized() {
    return this.initialized;
  }

  private void applyDouble(
      double maxX2, double maxY2, double doubleValue, double doubleValue2, double doubleValue3) {
    ProbeUtil probeUtil2 = probeUtil;
    this.enabled = true;
    this.active = false;
    this.maxX = maxX2;
    this.maxY = maxY2;
    this.motionY = 0.0;
    this.motionZ = 0.0;
    this.speed = 0.0;
    this.range = 0.0;
    this.x6 = 0.0;
    this.x7 = 0.0;
    this.delay = 0;
    double doubleValue4;
    double doubleValue5 =
        MathHelper.getDouble(doubleValue4 = MathHelper.getDouble(0.5, super.minY), super.minZ);
    this.distance = probeUtil2.readDouble() * 0.18 * doubleValue4;
    this.scale = probeUtil2.readDouble() * 0.08 * doubleValue5 - doubleValue5 * 0.05;
    this.applyDouble(doubleValue, doubleValue2);
    this.index = 1;
    this.count = this.getInt(doubleValue3);
    this.size = 0;
  }

  private void applyDouble(double doubleValue, double factor2) {
    for (int doubleIndex = 0; doubleIndex <= 2; doubleIndex++) {
      this.doubles[doubleIndex] = doubleValue;
      this.doubles2[doubleIndex] = factor2;
    }

    this.capacity = 0;
    this.factor = factor2;
    this.value = factor2;
    this.maxZ = doubleValue + this.distance;
    this.motionX = factor2 + this.scale;
  }

  private void updateDouble(double maxX2, double maxY2, double doubleValue, double doubleValue2) {
    aimTargetPoint.update();
    if (this.index == 2 && this.visible) {
      double difference = maxX2 - this.x10;
      double difference2 = maxY2 - this.x11;
      if (MathHelper.getDouble2(difference) > super.x * 1.5
          || MathHelper.getDouble2(difference2) > super.x * 1.5) {
        this.doubles3[0] = this.doubles3[0] + difference;
        this.doubles4[0] = this.doubles4[0] + difference2;
      }
    }

    this.maxX = maxX2;
    this.maxY = maxY2;
    this.writeDouble(doubleValue, doubleValue2);
    double difference3 = this.maxZ - maxX2;
    double difference4 = this.motionX - maxY2;
    double doubleValue3;
    double doubleValue4 =
        MathHelper.getDouble(doubleValue3 = MathHelper.getDouble(0.5, super.minY), super.minZ);
    this.length++;
    if (this.index == 1) {
      if (--this.count <= 0) {
        double doubleValue5 = 0.0;
        double doubleValue6 = 0.0;
        this.updateDouble(maxX2, maxY2, doubleValue6, doubleValue5, true);
        this.index = 2;
      }
    } else if (this.index == 3) {
      if (--this.count <= 0) {
        if (this.active) {
          double doubleValue7 = 0.8;
          this.applyDouble(maxX2, maxY2, doubleValue, doubleValue2, doubleValue7);
        } else if (!matchesDouble(
            difference3, difference4, doubleValue3 * 0.4, doubleValue4 * 0.4)) {
          double doubleValue8 = 0.0;
          double doubleValue9 = 0.0;
          this.updateDouble(maxX2, maxY2, doubleValue9, doubleValue8, false);
          this.index = 2;
        } else {
          this.index = 0;
          this.size = 0;
          this.length = 0;
        }
      }
    } else if (this.index == 0) {
      double doubleValue10 = MathHelper.readDouble(1.5, 1.0 + this.size * 0.02);
      if (this.active) {
        double doubleValue11 = 1.0;
        this.applyDouble(maxX2, maxY2, doubleValue, doubleValue2, doubleValue11);
      } else if (!matchesDouble(
          difference3,
          difference4,
          doubleValue3 * 0.6 * doubleValue10,
          doubleValue4 * 0.6 * doubleValue10)) {
        double doubleValue12 =
            matchesDouble(difference3, difference4, doubleValue3 * 2.0, doubleValue4 * 2.0)
                ? 0.5
                : 0.35;
        this.index = 1;
        this.count = this.getInt(doubleValue12);
        this.delay = 0;
      } else {
        this.size++;
      }
    } else if (this.index == 2) {
      double difference5 = this.getDouble(this.step - this.offset) - this.x3;
      double difference6 = this.findDouble(this.step - this.offset) - this.x4;
      double doubleValue13 = MathHelper.getDouble(doubleValue3 * 0.5, this.x5 * 0.2);
      double doubleValue14 = MathHelper.getDouble(doubleValue4 * 0.5, this.x5 * 0.2);
      if (!this.active
          && this.offset >= 0.1
          && !matchesDouble(difference5, difference6, doubleValue13, doubleValue14)) {
        double doubleValue15 = this.createDouble(this.offset);
        double doubleValue16 = this.lookupDouble(this.offset);
        double doubleValue17 = this.getDouble3(this.offset);
        double doubleValue18 = this.getDouble2(this.offset);
        this.updateDouble(doubleValue15, doubleValue16, doubleValue18, doubleValue17, false);
      }
    }

    if (this.index == 2) {
      this.offset += 0.05;
      if (this.offset >= this.step) {
        this.offset = this.step;
      }

      double doubleValue19 = this.createDouble(this.offset);
      double doubleValue20 = this.lookupDouble(this.offset);
      double doubleValue21 = this.getDouble2(this.offset);
      double doubleValue22 = this.getDouble3(this.offset);
      double product =
          MathHelper.getDouble7(doubleValue21 * doubleValue21 + doubleValue22 * doubleValue22)
              * 0.05;
      ProbeUtil probeUtil2 = probeUtil;
      double maxY3 = aimTargetPoint.maxY;
      this.x6 = this.x6 + (-0.5 * this.x6 + probeUtil2.readDouble() * product * 0.05 * maxY3);
      this.x7 = this.x7 + (-0.5 * this.x7 + probeUtil2.readDouble() * product * 0.035 * maxY3);
      this.x10 = doubleValue19 + this.x6;
      this.x11 = doubleValue20 + this.x7;
      this.initialized = true;
      if (this.offset >= this.step) {
        double difference7 = this.getDouble(0.0) - doubleValue19;
        double difference8 = this.findDouble(0.0) - doubleValue20;
        if (!this.active
            && MathHelper.getDouble2(this.motionY) > 3.0
            && !matchesDouble(difference7, difference8, doubleValue3 * 0.3, doubleValue4 * 0.3)) {
          double doubleValue23 = this.getDouble3(this.offset);
          double doubleValue24 = this.getDouble2(this.offset);
          this.updateDouble(doubleValue19, doubleValue20, doubleValue24, doubleValue23, false);
        } else {
          this.index = 3;
          this.count = this.getInt();
          this.x6 = 0.0;
          this.x7 = 0.0;
        }
      }
    } else if (this.index != 0 && this.index != 3) {
      this.x10 = maxX2;
      this.x11 = maxY2;
      this.initialized = false;
    } else {
      this.updateDouble(maxX2, maxY2);
    }

    this.visible = true;
  }

  private void updateDouble(double x102, double x112) {
    ProbeUtil probeUtil2 = probeUtil;
    this.x10 = x102;
    this.x11 = x112;
    this.initialized = false;
    if (this.delay > 0) {
      this.delay--;
      this.x10 = x102 + this.x8;
      this.x11 = x112 + this.x9;
      this.initialized = true;
    } else {
      double product = aimTargetPoint.motionX * (this.index == 3 ? 0.3 : 1.0);
      if (probeUtil2.getDouble() < product * 0.05) {
        if (probeUtil2.getDouble() < 0.75) {
          if (probeUtil2.getDouble() < 0.7) {
            this.x10 = x102 + (probeUtil2.isActive() ? super.x : -super.x);
          } else {
            this.x11 = x112 + (probeUtil2.isActive() ? super.x : -super.x);
          }

          this.initialized = true;
          return;
        }

        this.delay = 2 + probeUtil2.findInt(3);
        this.x8 = probeUtil2.getDouble() < 0.7 ? (probeUtil2.isActive() ? super.x : -super.x) : 0.0;
        this.x9 =
            this.x8 != 0.0 && !(probeUtil2.getDouble() < 0.3)
                ? 0.0
                : (probeUtil2.isActive() ? super.x : -super.x);
        this.x10 = x102 + this.x8;
        this.x11 = x112 + this.x9;
        this.initialized = true;
      }
    }
  }

  private static boolean matchesDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    return (MathHelper.getDouble2(doubleValue) <= MathHelper.getDouble(0.3, doubleValue3)
        && MathHelper.getDouble2(doubleValue2) <= MathHelper.getDouble(0.3, doubleValue4));
  }

  private void writeDouble(double doubleValue, double doubleValue2) {
    ProbeUtil probeUtil2 = probeUtil;
    double doubleValue3 = this.doubles[2];
    double value2 = this.value;

    for (int doubleIndex = 2; doubleIndex > 0; doubleIndex--) {
      this.doubles[doubleIndex] = this.doubles[doubleIndex - 1];
      this.doubles2[doubleIndex] = this.doubles2[doubleIndex - 1];
    }

    this.doubles[0] = doubleValue;
    this.doubles2[0] = doubleValue2;
    double doubleValue4 = this.doubles[2];
    double factor2 = this.doubles2[2];
    if (this.capacity < 3) {
      this.capacity++;
    }

    if (MathHelper.getDouble2(factor2 - this.factor) > 20.0) {
      this.factor = factor2;
    } else {
      this.factor = this.factor + (factor2 - this.factor) * 0.22;
    }

    double value3 = this.factor;
    double quotient = (doubleValue4 - doubleValue3) / 0.05;
    double quotient2 = (value3 - value2) / 0.05;
    if (!(MathHelper.getDouble2(doubleValue4 - doubleValue3) > 20.0)
        && !(MathHelper.getDouble2(value3 - value2) > 20.0)) {
      this.motionY = this.motionY + (quotient - this.motionY) * 0.35;
      this.motionZ = this.motionZ + (quotient2 - this.motionZ) * 0.2;
    } else {
      this.motionY = 0.0;
      this.motionZ = 0.0;
    }

    double doubleValue5 =
        MathHelper.getDouble7(this.motionY * this.motionY + this.motionZ * this.motionZ);
    double doubleValue6;
    double doubleValue7 =
        MathHelper.getDouble(doubleValue6 = MathHelper.getDouble(0.5, super.minY), super.minZ);
    double product = (doubleValue6 * 0.04 + doubleValue5 * 0.003) * aimTargetPoint.maxY;
    this.speed = this.speed + (-0.3 * this.speed + probeUtil2.readDouble() * product);
    this.range = this.range + (-0.3 * this.range + probeUtil2.readDouble() * product * 0.7);
    this.distance =
        this.distance + (-0.05 * this.distance + probeUtil2.readDouble() * 0.02 * doubleValue6);
    this.scale =
        this.scale
            + (-0.05 * (this.scale + doubleValue7 * 0.05)
                + probeUtil2.readDouble() * 0.01 * doubleValue7);
    this.maxZ = doubleValue4 + this.motionY * 0.06999999999999999 + this.speed + this.distance;
    this.motionX = value3 + this.motionZ * 0.06999999999999999 * 0.5 + this.range + this.scale;
    this.value = value3;
  }

  private double getDouble(double doubleValue) {
    return this.maxZ + this.motionY * doubleValue * aimTargetPoint.maxZ;
  }

  private double findDouble(double doubleValue) {
    return this.motionX + this.motionZ * doubleValue * aimTargetPoint.maxZ * 0.4;
  }

  private void updateDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      boolean flag) {
    ProbeUtil probeUtil2 = probeUtil;
    AimTargetPoint aimTargetPoint2 = aimTargetPoint;
    double doubleValue5;
    double doubleValue6 =
        MathHelper.getDouble(doubleValue5 = MathHelper.getDouble(0.5, super.minY), super.minZ);
    double difference = this.maxZ - doubleValue;
    double difference2 = this.motionX - doubleValue2;
    double doubleValue7 =
        this.createDouble(
            MathHelper.getDouble7(difference * difference + difference2 * difference2),
            doubleValue5,
            difference2);
    difference = this.getDouble(doubleValue7) - doubleValue;
    if (MathHelper.getDouble2(difference2 = this.findDouble(doubleValue7) - doubleValue2)
        <= doubleValue6 * 0.4) {
      difference2 *= 0.25;
    }

    double x52 = MathHelper.getDouble7(difference * difference + difference2 * difference2);
    double step2 =
        this.createDouble(x52, doubleValue5, difference2)
            * MathHelper.getDouble11(probeUtil2.readDouble() * 0.12);
    step2 = MathHelper.getDouble(0.1, step2);
    double doubleValue8;
    if (x52 > doubleValue5 * 3.0) {
      if (probeUtil2.getDouble() < aimTargetPoint2.minX) {
        doubleValue8 = 1.05 + probeUtil2.readDouble() * 0.04;
      } else {
        doubleValue8 = aimTargetPoint2.z + probeUtil2.readDouble() * 0.04;
      }
    } else {
      doubleValue8 = 0.98 + probeUtil2.readDouble() * 0.05;
    }

    if (doubleValue8 > 1.0) {
      doubleValue8 = 1.0 + (doubleValue8 - 1.0) * super.minX;
    }

    doubleValue8 =
        MathHelper.getDouble(0.75, MathHelper.readDouble(1.0 + 0.12 * super.minX, doubleValue8));
    double doubleValue9 = 0.0;
    double doubleValue10 = 0.0;
    if (x52 > 1.0E-6) {
      doubleValue9 = -difference2 / x52;
      doubleValue10 = difference / x52;
    }

    double doubleValue11 = MathHelper.readDouble(2.0, x52 / step2 / 60.0);
    double product =
        probeUtil2.readDouble() * (0.02 + doubleValue11 * 0.015) * x52 * aimTargetPoint2.maxX;
    double sum =
        doubleValue
            + difference * doubleValue8
            + doubleValue9 * product
            + probeUtil2.readDouble() * 0.06;
    double sum2 =
        doubleValue2
            + difference2 * doubleValue8
            + doubleValue10 * product * 0.7
            + probeUtil2.readDouble() * 0.04;
    double product2 = this.motionY * 0.5;
    double product3 = this.motionZ * 0.5;
    double[] doubles32 = this.doubles3;
    applyDoubleArray(doubles32, doubleValue, doubleValue3, sum, product2, step2);
    double[] doubles42 = this.doubles4;
    applyDoubleArray(doubles42, doubleValue2, doubleValue4, sum2, product3, step2);
    double doubleValue12 = difference >= 0.0 ? aimTargetPoint2.minY : -aimTargetPoint2.minY;
    double product4 =
        (aimTargetPoint2.minZ + probeUtil2.readDouble() * aimTargetPoint2.minZ * 0.6)
            * x52
            * doubleValue12
            * (flag ? 1.0 : 0.5);
    this.angle = doubleValue9 * product4;
    this.x2 = doubleValue10 * product4;
    this.step = step2;
    this.offset = 0.0;
    this.x3 = this.getDouble(step2);
    this.x4 = this.findDouble(step2);
    this.x5 = x52;
  }

  private double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double quotient =
        MathHelper.getDouble9(doubleValue / doubleValue2 + 1.0) / MathHelper.getDouble9(2.0);
    double quotient2 =
        (0.05 + quotient * 0.09) / MathHelper.getDouble(0.1, super.y * aimTargetPoint.y);
    if (doubleValue > 1.0E-6) {
      quotient2 *= 1.0 + aimTargetPoint.motionY * MathHelper.getDouble2(doubleValue3) / doubleValue;
    }

    return quotient2;
  }

  private static void applyDoubleArray(
      double[] doubles5,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5) {
    double difference = doubleValue3 - doubleValue;
    double doubleValue6;
    double product = (doubleValue6 = doubleValue5 * doubleValue5) * doubleValue5;
    doubles5[0] = doubleValue;
    doubles5[1] = doubleValue2;
    doubles5[2] = 0.0;
    doubles5[3] =
        (difference * 20.0 - (doubleValue4 * 8.0 + doubleValue2 * 12.0) * doubleValue5)
            / (product * 2.0);
    doubles5[4] =
        (difference * -30.0 + (doubleValue4 * 14.0 + doubleValue2 * 16.0) * doubleValue5)
            / (product * 2.0 * doubleValue5);
    doubles5[5] =
        (difference * 12.0 - 6.0 * (doubleValue4 + doubleValue2) * doubleValue5)
            / (product * 2.0 * doubleValue6);
  }

  private static double createDouble(double[] doubles5, double doubleValue) {
    return doubles5[0]
        + doubleValue
            * (doubles5[1]
                + doubleValue
                    * (doubles5[2]
                        + doubleValue
                            * (doubles5[3]
                                + doubleValue * (doubles5[4] + doubleValue * doubles5[5]))));
  }

  private static double computeDouble(double[] doubles5, double doubleValue) {
    return doubles5[1]
        + doubleValue
            * (2.0 * doubles5[2]
                + doubleValue
                    * (3.0 * doubles5[3]
                        + doubleValue * (4.0 * doubles5[4] + doubleValue * 5.0 * doubles5[5])));
  }

  private double fromDouble(double doubleValue) {
    double doubleValue2;
    double doubleValue3;
    return (doubleValue3 = (doubleValue2 = doubleValue / this.step) * (1.0 - doubleValue2))
        * 16.0
        * doubleValue3;
  }

  private double parseDouble(double doubleValue) {
    double doubleValue2;
    return (doubleValue2 = doubleValue / this.step)
        * 32.0
        * (1.0 - doubleValue2)
        * (1.0 - doubleValue2 * 2.0)
        / this.step;
  }

  private double createDouble(double doubleValue) {
    double[] doubles32 = this.doubles3;
    return createDouble(doubles32, doubleValue) + this.angle * this.fromDouble(doubleValue);
  }

  private double lookupDouble(double doubleValue) {
    double[] doubles42 = this.doubles4;
    return createDouble(doubles42, doubleValue) + this.x2 * this.fromDouble(doubleValue);
  }

  private double getDouble2(double doubleValue) {
    double[] doubles32 = this.doubles3;
    return computeDouble(doubles32, doubleValue) + this.angle * this.parseDouble(doubleValue);
  }

  private double getDouble3(double doubleValue) {
    double[] doubles42 = this.doubles4;
    return computeDouble(doubles42, doubleValue) + this.x2 * this.parseDouble(doubleValue);
  }

  private int getInt(double doubleValue) {
    double product =
        super.z
            * doubleValue
            * aimTargetPoint.x
            * MathHelper.getDouble11(probeUtil.readDouble() * 0.25);
    return MathHelper.computeInt(1, (int) MathHelper.getLong(product / 50.0));
  }

  private int getInt() {
    double product = 100.0 * MathHelper.getDouble11(probeUtil.readDouble() * 0.3);
    return MathHelper.computeInt(1, (int) MathHelper.getLong(product / 50.0));
  }
}
