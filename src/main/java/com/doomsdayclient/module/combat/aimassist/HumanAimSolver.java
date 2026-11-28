package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public final class HumanAimSolver extends AbstractAimSolver {
  public static ProbeUtil probeUtil = new ProbeUtil();
  private static AimMotionSample aimMotionSample;
  private int index = 0;
  private int count;
  private int size = -1;
  private int length;
  private boolean enabled;
  private boolean active;
  private double maxX;
  private double maxY;
  private double maxZ;
  private double motionX;
  private final double[] doubles = new double[3];
  private final double[] doubles2 = new double[3];
  private final double[] doubles3 = new double[3];
  private final double[] doubles4 = new double[3];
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
  private double x3;
  private boolean visible;
  private double x4;
  private double x5;
  private double x6;
  private double x7;
  private int capacity;
  private final double[] doubles5 = new double[6];
  private final double[] doubles6 = new double[6];
  private double x8;
  private double x9;
  private double x10;
  private double x11;
  private double x12;
  private double x13;
  private double x14;
  private double x15;
  private double x16;
  private boolean initialized;
  private boolean running;

  public HumanAimSolver() {
    if (aimMotionSample == null) {
      aimMotionSample = new AimMotionSample();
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
    } else if (this.enabled && this.index == 2 && this.x9 > this.x8 * 0.4) {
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
    return (this.enabled && this.initialized);
  }

  @Override
  public final AimRotationStep getAimRotationStep() {
    return new AimRotationStep(
        (int) MathHelper.getLong(this.maxX / super.x),
        (int) MathHelper.getLong(this.maxY / super.x),
        null);
  }

  @Override
  public final boolean isInitialized() {
    return this.running;
  }

  private void applyDouble(
      double maxX2, double maxY2, double doubleValue, double doubleValue2, double doubleValue3) {
    ProbeUtil probeUtil2 = probeUtil;
    this.enabled = true;
    this.active = false;
    this.maxX = maxX2;
    this.maxY = maxY2;
    this.maxZ = 0.0;
    this.motionX = 0.0;
    this.x15 = 0.0;
    this.x16 = 0.0;
    this.distance = 0.0;
    this.scale = 0.0;
    this.speed = 0.0;
    this.range = 0.0;
    this.angle = 0.0;
    this.x2 = 0.0;
    this.x3 = 0.0;
    this.visible = false;
    this.capacity = 0;
    this.size = -1;
    double doubleValue4 = this.getDouble();
    double doubleValue5 = this.readDouble();
    this.factor = probeUtil2.readDouble() * 0.12 * doubleValue4;
    this.value = probeUtil2.readDouble() * 0.06 * doubleValue5 - doubleValue5 * 0.05;
    this.applyDouble(doubleValue, doubleValue2);
    this.index = 1;
    this.count = this.getInt(doubleValue3);
    this.length = 0;
  }

  private void applyDouble(double motionY2, double motionZ2) {
    for (int doubleIndex = 0; doubleIndex <= 2; doubleIndex++) {
      this.doubles[doubleIndex] = motionY2;
      this.doubles2[doubleIndex] = motionZ2;
    }

    for (int doubles3Index = 0; doubles3Index <= 2; doubles3Index++) {
      this.doubles3[doubles3Index] = motionY2;
      this.doubles4[doubles3Index] = motionZ2;
    }

    this.motionY = motionY2;
    this.motionZ = motionZ2;
    this.step = motionY2 + this.factor + this.distance;
    this.offset = motionZ2 + this.value + this.scale;
  }

  private double getDouble() {
    return MathHelper.getDouble(0.5, super.minY);
  }

  private double readDouble() {
    return MathHelper.getDouble(this.getDouble(), super.minZ);
  }

  private void updateDouble(double maxX2, double maxY2, double doubleValue, double doubleValue2) {
    double difference = maxX2 - this.maxX;
    double difference2 = maxY2 - this.maxY;
    if (!this.initialized
        || MathHelper.getDouble2(difference) > super.x * 1.5
        || MathHelper.getDouble2(difference2) > super.x * 1.5) {
      if (this.index == 2) {
        this.doubles5[0] = this.doubles5[0] + difference;
        this.doubles6[0] = this.doubles6[0] + difference2;
      }

      this.maxX = maxX2;
      this.maxY = maxY2;
    }

    this.updateDouble(doubleValue, doubleValue2);
    double doubleValue3 = this.getDouble();
    double doubleValue4 = this.readDouble();
    double difference3 = this.step - this.maxX;
    double difference4 = this.offset - this.maxY;
    double doubleValue5 =
        MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4);
    double doubleValue6 = MathHelper.getDouble(4.0, doubleValue3 * 2.5);
    if (this.index == 1) {
      this.update();
      if (--this.count <= 0) {
        if (doubleValue5 > doubleValue6 * 0.6) {
          double motionX2 = this.motionX;
          double maxZ2 = this.maxZ;
          double maxY3 = this.maxY;
          double maxX3 = this.maxX;
          this.updateDouble(maxX3, maxY3, maxZ2, motionX2, true);
          this.index = 2;
        } else {
          this.refresh();
        }
      }
    } else if (this.index == 3) {
      this.update();
      if (--this.count <= 0) {
        if (this.active) {
          double doubleValue7 = 0.8;
          double maxY4 = this.maxY;
          double maxX4 = this.maxX;
          this.applyDouble(maxX4, maxY4, doubleValue, doubleValue2, doubleValue7);
        } else if (!matchesDouble(
            difference3, difference4, doubleValue3 * 0.6, doubleValue4 * 0.5)) {
          double motionX3 = this.motionX;
          double maxZ3 = this.maxZ;
          double maxY5 = this.maxY;
          double maxX5 = this.maxX;
          this.updateDouble(maxX5, maxY5, maxZ3, motionX3, false);
          this.index = 2;
        } else {
          this.refresh();
        }
      }
    } else if (this.index == 0) {
      if (this.active) {
        double doubleValue8 = 1.0;
        double maxY6 = this.maxY;
        double maxX6 = this.maxX;
        this.applyDouble(maxX6, maxY6, doubleValue, doubleValue2, doubleValue8);
        this.update();
      } else {
        this.writeDouble(difference3, difference4, doubleValue3, doubleValue4);
        if (doubleValue5 > doubleValue6) {
          if (this.size < 0) {
            this.size = this.getInt(0.5);
          } else if (--this.size <= 0) {
            this.size = -1;
            double motionX4 = this.motionX;
            double maxZ4 = this.maxZ;
            double maxY7 = this.maxY;
            double maxX7 = this.maxX;
            this.updateDouble(maxX7, maxY7, maxZ4, motionX4, false);
            this.index = 2;
          }
        } else {
          this.size = -1;
        }
      }
    } else if (this.index == 2) {
      double difference5 = this.findDouble(this.x8 - this.x9) - this.x12;
      double difference6 = this.fromDouble(this.x8 - this.x9) - this.x13;
      if (!this.active
          && this.x9 >= 0.1
          && (MathHelper.getDouble2(difference5)
                  > MathHelper.getDouble(doubleValue3, this.x14 * 0.3)
              || MathHelper.getDouble2(difference6)
                  > MathHelper.getDouble(doubleValue4, this.x14 * 0.3))) {
        double motionX5 = this.motionX;
        double maxZ5 = this.maxZ;
        double maxY8 = this.maxY;
        double maxX8 = this.maxX;
        this.updateDouble(maxX8, maxY8, maxZ5, motionX5, false);
      }

      this.x9 += 0.05;
      if (this.x9 >= this.x8) {
        this.x9 = this.x8;
      }

      double x92 = this.x9;
      double[] doubles52 = this.doubles5;
      this.maxX = createDouble(doubles52, x92) + this.x10 * this.parseDouble(this.x9);
      double x93 = this.x9;
      double[] doubles62 = this.doubles6;
      this.maxY = createDouble(doubles62, x93) + this.x11 * this.parseDouble(this.x9);
      double x94 = this.x9;
      double[] doubles53 = this.doubles5;
      this.maxZ = computeDouble(doubles53, x94) + this.x10 * this.createDouble(this.x9);
      double x95 = this.x9;
      double[] doubles63 = this.doubles6;
      this.motionX = computeDouble(doubles63, x95) + this.x11 * this.createDouble(this.x9);
      if (this.x9 >= this.x8) {
        double difference7 = this.step - this.maxX;
        double difference8 = this.offset - this.maxY;
        double doubleValue9 = MathHelper.getDouble2(this.speed);
        if (!this.active
            && (matchesDouble(difference7, difference8, doubleValue3 * 0.6, doubleValue4 * 0.5)
                || !(doubleValue9 < 8.0))) {
          this.refresh();
        } else {
          this.index = 3;
          this.count = this.getInt();
        }
      }
    }

    if (this.index == 0
        && !this.visible
        && MathHelper.getDouble2(this.angle) < 1.0
        && MathHelper.getDouble2(this.x2) < 1.0) {
      this.length++;
      this.clearState();
    } else {
      this.length = 0;
    }

    this.running =
        (!(!(MathHelper.getDouble2(this.maxX - maxX2) >= super.x * 0.5)
            && !(MathHelper.getDouble2(this.maxY - maxY2) >= super.x * 0.5)));
    this.initialized = true;
  }

  private void update() {
    this.maxZ *= 0.35;
    this.motionX *= 0.35;
    if (MathHelper.getDouble2(this.maxZ) < 0.5) {
      this.maxZ = 0.0;
    }

    if (MathHelper.getDouble2(this.motionX) < 0.5) {
      this.motionX = 0.0;
    }

    this.maxX = this.maxX + this.maxZ * 0.05;
    this.maxY = this.maxY + this.motionX * 0.05;
  }

  private void refresh() {
    this.index = 0;
    this.angle = this.maxZ;
    this.x2 = this.motionX;
    this.visible = false;
    this.capacity = this.getInt();
  }

  private void writeDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    AimMotionSample aimMotionSample2 = aimMotionSample;
    ProbeUtil probeUtil2 = probeUtil;
    double doubleValue5 = MathHelper.getDouble(0.3, super.y * aimMotionSample2.y);
    this.x3 = this.x3 + (-0.1 * this.x3 + probeUtil2.readDouble() * 0.035);
    double product = aimMotionSample2.maxZ * (1.0 + this.x3);
    double doubleValue6 = createDouble(this.speed, 4.0);
    double doubleValue7 = createDouble(this.range, 6.0);
    double product2 = doubleValue6 * product;
    double product3 = doubleValue7 * product * 0.3;
    double product4 = doubleValue5 * 900.0 * 0.05;
    this.angle = this.angle + computeDouble((product2 - this.angle) * 0.65, -product4, product4);
    this.x2 = this.x2 + computeDouble((product3 - this.x2) * 0.5, -product4 * 0.7, product4 * 0.7);
    double total = this.angle * 0.05;
    double total2 = this.x2 * 0.05;
    if (this.visible
        && (this.x4 * doubleValue < 0.0 && MathHelper.getDouble2(doubleValue) > doubleValue3 * 0.1
            || this.x5 * doubleValue2 < 0.0
                && MathHelper.getDouble2(doubleValue2) > doubleValue4 * 0.15)) {
      this.visible = false;
      this.capacity = 1 + probeUtil2.findInt(2);
    }

    if (this.visible) {
      double quotient = this.x7 / this.x6;
      this.x7 += 0.05;
      double doubleValue8;
      double difference =
          getDouble(doubleValue8 = MathHelper.readDouble(1.0, this.x7 / this.x6))
              - getDouble(quotient);
      total += this.x4 * difference;
      total2 += this.x5 * difference;
      if (doubleValue8 >= 1.0) {
        this.visible = false;
        this.capacity =
            MathHelper.computeInt(
                1,
                (int)
                    MathHelper.getLong(
                        aimMotionSample2.motionY
                            * MathHelper.getDouble11(probeUtil2.readDouble() * 0.3)));
      }
    } else if (--this.capacity <= 0) {
      int intValue = doubleValue6 == 0.0 && doubleValue7 == 0.0 ? 0 : 1;
      double product5 = doubleValue3 * (intValue != 0 ? 0.1 : 0.3);
      double product6 = doubleValue4 * (intValue != 0 ? 0.15 : 0.35);
      double doubleValue9 =
          MathHelper.getDouble2(doubleValue) > product5
              ? doubleValue + (doubleValue6 - product2) * 0.1
              : 0.0;
      double doubleValue10 =
          MathHelper.getDouble2(doubleValue2) > product6
              ? doubleValue2 + (doubleValue7 - product3) * 0.1
              : 0.0;
      if (doubleValue9 == 0.0 && doubleValue10 == 0.0) {
        this.capacity = 2 + probeUtil2.findInt(3);
      } else {
        double doubleValue11 =
            computeDouble(aimMotionSample2.motionX + probeUtil2.readDouble() * 0.1, 0.5, 1.0);
        this.x4 = doubleValue9 * doubleValue11;
        this.x5 = doubleValue10 * doubleValue11;
        double doubleValue12 = MathHelper.getDouble7(this.x4 * this.x4 + this.x5 * this.x5);
        this.x6 =
            computeDouble(
                (0.14 + doubleValue12 * 0.025)
                    / doubleValue5
                    * MathHelper.getDouble11(probeUtil2.readDouble() * 0.15),
                0.1,
                0.45);
        this.visible = true;
        double doubleValue13 = getDouble(MathHelper.readDouble(1.0, 0.05 / this.x6));
        this.x7 = 0.05;
        total += this.x4 * doubleValue13;
        total2 += this.x5 * doubleValue13;
      }
    }

    double maxY2 = aimMotionSample2.maxY;
    this.x15 =
        this.x15
            + (-0.5 * this.x15
                + probeUtil2.readDouble() * 0.12 * MathHelper.getDouble2(total / 0.05) * maxY2);
    this.x16 =
        this.x16
            + (-0.5 * this.x16
                + probeUtil2.readDouble() * 0.09 * MathHelper.getDouble2(total2 / 0.05) * maxY2);
    total += this.x15 * 0.05;
    total2 += this.x16 * 0.05;
    this.maxX += total;
    this.maxY += total2;
    this.maxZ = total / 0.05;
    this.motionX = total2 / 0.05;
  }

  private static double getDouble(double doubleValue) {
    return doubleValue
        * doubleValue
        * doubleValue
        * (10.0 - doubleValue * 15.0 + doubleValue * 6.0 * doubleValue);
  }

  private void clearState() {
    ProbeUtil probeUtil2 = probeUtil;
    if (probeUtil.getDouble() < 0.03 * aimMotionSample.speed) {
      if (probeUtil2.getDouble() < 0.75) {
        this.maxX = this.maxX + (probeUtil2.isActive() ? super.x : -super.x);
        return;
      }

      this.maxY = this.maxY + (probeUtil2.isActive() ? super.x : -super.x);
    }
  }

  private void updateDouble(double doubleValue, double doubleValue2) {
    ProbeUtil probeUtil2 = probeUtil;

    for (int doubleIndex = 2; doubleIndex > 0; doubleIndex--) {
      this.doubles[doubleIndex] = this.doubles[doubleIndex - 1];
      this.doubles2[doubleIndex] = this.doubles2[doubleIndex - 1];
    }

    this.doubles[0] = doubleValue;
    this.doubles2[0] = doubleValue2;
    double motionY2 = this.doubles[2];
    double motionZ2 = this.doubles2[2];
    int intValue;
    if ((intValue =
            !(MathHelper.getDouble2(motionY2 - this.motionY) > 20.0)
                    && !(MathHelper.getDouble2(motionZ2 - this.motionZ) > 20.0)
                ? 0
                : 1)
        != 0) {
      for (int doubles3Index = 0; doubles3Index <= 2; doubles3Index++) {
        this.doubles3[doubles3Index] = motionY2;
        this.doubles4[doubles3Index] = motionZ2;
      }

      this.motionY = motionY2;
      this.motionZ = motionZ2;
      this.speed = 0.0;
      this.range = 0.0;
    } else {
      this.motionY = this.motionY + (motionY2 - this.motionY) * 0.7;
      this.motionZ = this.motionZ + (motionZ2 - this.motionZ) * 0.2;
    }

    double motionY3 = this.motionY;
    double motionZ3 = this.motionZ;

    for (int doubles3Index2 = 2; doubles3Index2 > 0; doubles3Index2--) {
      this.doubles3[doubles3Index2] = this.doubles3[doubles3Index2 - 1];
      this.doubles4[doubles3Index2] = this.doubles4[doubles3Index2 - 1];
    }

    this.doubles3[0] = motionY3;
    this.doubles4[0] = motionZ3;
    if (intValue == 0) {
      this.speed = this.speed + ((motionY3 - this.doubles3[2]) / 0.1 - this.speed) * 0.5;
      this.range = this.range + ((motionZ3 - this.doubles4[2]) / 0.1 - this.range) * 0.2;
    }

    double doubleValue3 = this.getDouble();
    double doubleValue4 = this.readDouble();
    double maxY2 = aimMotionSample.maxY;
    this.distance =
        this.distance
            + (-0.04 * this.distance + probeUtil2.readDouble() * 0.012 * doubleValue3 * maxY2);
    this.scale =
        this.scale + (-0.04 * this.scale + probeUtil2.readDouble() * 0.008 * doubleValue3 * maxY2);
    this.factor =
        this.factor + (-0.02 * this.factor + probeUtil2.readDouble() * 0.006 * doubleValue3);
    this.value =
        this.value
            + (-0.02 * (this.value + doubleValue4 * 0.05)
                + probeUtil2.readDouble() * 0.004 * doubleValue4);
    this.step =
        motionY3
            + createDouble(this.speed, 4.0) * 0.10499999999999998
            + this.distance
            + this.factor;
    this.offset =
        motionZ3
            + createDouble(this.range, 6.0) * 0.10499999999999998 * 0.3
            + this.scale
            + this.value;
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

  private double findDouble(double doubleValue) {
    return this.step + createDouble(this.speed, 4.0) * doubleValue * aimMotionSample.maxZ;
  }

  private double fromDouble(double doubleValue) {
    return this.offset + createDouble(this.range, 6.0) * doubleValue * aimMotionSample.maxZ * 0.3;
  }

  private void updateDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      boolean flag) {
    ProbeUtil probeUtil2 = probeUtil;
    AimMotionSample aimMotionSample2 = aimMotionSample;
    double doubleValue5 = this.getDouble();
    double doubleValue6 = this.readDouble();
    double difference = this.step - doubleValue;
    double difference2 = this.offset - doubleValue2;
    double doubleValue7 =
        this.createDouble(
            MathHelper.getDouble7(difference * difference + difference2 * difference2),
            doubleValue5,
            difference2);
    difference = this.findDouble(doubleValue7) - doubleValue;
    if (MathHelper.getDouble2(difference2 = this.fromDouble(doubleValue7) - doubleValue2)
        <= doubleValue6 * 0.4) {
      difference2 *= 0.25;
    }

    double x142 = MathHelper.getDouble7(difference * difference + difference2 * difference2);
    double x82 =
        this.createDouble(x142, doubleValue5, difference2)
            * MathHelper.getDouble11(probeUtil2.readDouble() * 0.1);
    x82 = MathHelper.getDouble(0.1, x82);
    double doubleValue8;
    if (flag && x142 > doubleValue5 * 3.0) {
      if (probeUtil2.getDouble() < aimMotionSample2.minX) {
        doubleValue8 =
            1.0 + (0.03 + MathHelper.getDouble2(probeUtil2.readDouble()) * 0.015) * super.minX;
      } else {
        doubleValue8 = aimMotionSample2.z + probeUtil2.readDouble() * 0.025;
      }
    } else {
      doubleValue8 = MathHelper.readDouble(1.0, 0.97 + probeUtil2.readDouble() * 0.02);
    }

    doubleValue8 =
        MathHelper.getDouble(0.8, MathHelper.readDouble(1.0 + 0.08 * super.minX, doubleValue8));
    double doubleValue9 = 0.0;
    double doubleValue10 = 0.0;
    if (x142 > 1.0E-6) {
      doubleValue9 = -difference2 / x142;
      doubleValue10 = difference / x142;
    }

    double doubleValue11 = MathHelper.readDouble(2.0, x142 / x82 / 60.0);
    double product =
        probeUtil2.readDouble() * (0.01 + doubleValue11 * 0.008) * x142 * aimMotionSample2.maxX;
    double sum = doubleValue + difference * doubleValue8 + doubleValue9 * product;
    double sum2 = doubleValue2 + difference2 * doubleValue8 + doubleValue10 * product * 0.7;
    double product2 = createDouble(this.speed, 4.0) * aimMotionSample2.maxZ;
    double product3 = createDouble(this.range, 6.0) * aimMotionSample2.maxZ * 0.3;
    double[] doubles52 = this.doubles5;
    applyDoubleArray(doubles52, doubleValue, doubleValue3, sum, product2, x82);
    double[] doubles62 = this.doubles6;
    applyDoubleArray(doubles62, doubleValue2, doubleValue4, sum2, product3, x82);
    double doubleValue12 = difference >= 0.0 ? aimMotionSample2.minY : -aimMotionSample2.minY;
    double product4 =
        (aimMotionSample2.minZ + probeUtil2.readDouble() * aimMotionSample2.minZ * 0.4)
            * x142
            * doubleValue12
            * (flag ? 1.0 : 0.3);
    this.x10 = doubleValue9 * product4;
    this.x11 = doubleValue10 * product4;
    this.x8 = x82;
    this.x9 = 0.0;
    this.x12 = this.findDouble(x82);
    this.x13 = this.fromDouble(x82);
    this.x14 = x142;
  }

  private double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double quotient =
        MathHelper.getDouble9(doubleValue / doubleValue2 + 1.0) / MathHelper.getDouble9(2.0);
    double quotient2 =
        (0.05 + quotient * 0.09) / MathHelper.getDouble(0.1, super.y * aimMotionSample.y);
    if (doubleValue > 1.0E-6) {
      quotient2 *=
          1.0 + aimMotionSample.motionZ * MathHelper.getDouble2(doubleValue3) / doubleValue;
    }

    return quotient2;
  }

  private static void applyDoubleArray(
      double[] doubles7,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5) {
    double difference = doubleValue3 - doubleValue;
    double doubleValue6;
    double product = (doubleValue6 = doubleValue5 * doubleValue5) * doubleValue5;
    doubles7[0] = doubleValue;
    doubles7[1] = doubleValue2;
    doubles7[2] = 0.0;
    doubles7[3] =
        (difference * 20.0 - (doubleValue4 * 8.0 + doubleValue2 * 12.0) * doubleValue5)
            / (product * 2.0);
    doubles7[4] =
        (difference * -30.0 + (doubleValue4 * 14.0 + doubleValue2 * 16.0) * doubleValue5)
            / (product * 2.0 * doubleValue5);
    doubles7[5] =
        (difference * 12.0 - 6.0 * (doubleValue4 + doubleValue2) * doubleValue5)
            / (product * 2.0 * doubleValue6);
  }

  private static double createDouble(double[] doubles7, double doubleValue) {
    return doubles7[0]
        + doubleValue
            * (doubles7[1]
                + doubleValue
                    * (doubles7[2]
                        + doubleValue
                            * (doubles7[3]
                                + doubleValue * (doubles7[4] + doubleValue * doubles7[5]))));
  }

  private static double computeDouble(double[] doubles7, double doubleValue) {
    return doubles7[1]
        + doubleValue
            * (2.0 * doubles7[2]
                + doubleValue
                    * (3.0 * doubles7[3]
                        + doubleValue * (4.0 * doubles7[4] + doubleValue * 5.0 * doubles7[5])));
  }

  private double parseDouble(double doubleValue) {
    double doubleValue2;
    double doubleValue3;
    return (doubleValue3 = (doubleValue2 = doubleValue / this.x8) * (1.0 - doubleValue2))
        * 16.0
        * doubleValue3;
  }

  private double createDouble(double doubleValue) {
    double doubleValue2;
    return (doubleValue2 = doubleValue / this.x8)
        * 32.0
        * (1.0 - doubleValue2)
        * (1.0 - doubleValue2 * 2.0)
        / this.x8;
  }

  private static boolean matchesDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    return (MathHelper.getDouble2(doubleValue) <= MathHelper.getDouble(0.3, doubleValue3)
        && MathHelper.getDouble2(doubleValue2) <= MathHelper.getDouble(0.3, doubleValue4));
  }

  private static double computeDouble(
      double doubleValue, double doubleValue2, double doubleValue3) {
    if (doubleValue < doubleValue2) {
      return doubleValue2;
    } else {
      return doubleValue > doubleValue3 ? doubleValue3 : doubleValue;
    }
  }

  private int getInt(double doubleValue) {
    double product =
        super.z
            * doubleValue
            * aimMotionSample.x
            * MathHelper.getDouble11(probeUtil.readDouble() * 0.25);
    return MathHelper.computeInt(1, (int) MathHelper.getLong(product / 50.0));
  }

  private int getInt() {
    double product = 100.0 * MathHelper.getDouble11(probeUtil.readDouble() * 0.3);
    return MathHelper.computeInt(1, (int) MathHelper.getLong(product / 50.0));
  }
}
