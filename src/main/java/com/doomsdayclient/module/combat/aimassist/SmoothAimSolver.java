package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class SmoothAimSolver extends AimCurveModel {
  private static double x = MathHelper.getDouble7(3.0);
  private static double y = MathHelper.getDouble7(5.0);
  private AimVelocityState aimVelocityState = new AimVelocityState(this, (byte) 0);
  private FastArrayList fastArrayList = new FastArrayList();
  private int[] ints;
  private int index = -1;
  private int count;
  private int size = -1;
  private float z = 1.0F;
  private double minX;
  private double minY;
  private double minZ;
  private double maxX;

  private double createDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double difference = doubleValue - doubleValue3;
    double difference2 = doubleValue2 - doubleValue4;
    return MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public final void applyDouble(
      double minZ2,
      double maxX2,
      double maxY,
      double maxZ,
      double doubleValue,
      double doubleValue2) {
    int intValue;
    AimRotationStep aimRotationStep =
        (intValue = this.getInt()) >= this.fastArrayList.getIndex()
            ? null
            : (AimRotationStep) this.fastArrayList.getObject(intValue);
    AimRotationStep aimRotationStep2 =
        this.size >= 0 && this.size < this.fastArrayList.getIndex()
            ? (AimRotationStep) this.fastArrayList.getObject(this.size)
            : null;
    double difference = maxY - this.aimVelocityState.maxY;
    double positiveInfinity = maxZ - this.aimVelocityState.maxZ;
    double doubleValue3 =
        MathHelper.getDouble7(difference * difference + positiveInfinity * positiveInfinity);
    difference = 0.0;
    if (aimRotationStep != null && aimRotationStep2 != null) {
      difference = AimRotationStep.createDouble(aimRotationStep, aimRotationStep2, minZ2, maxX2);
    }

    if (!(doubleValue3 > 25.0) && !(difference > 2.5)) {
      this.aimVelocityState.minZ = minZ2;
      this.aimVelocityState.maxX = maxX2;
      this.aimVelocityState.maxY = maxY;
      this.aimVelocityState.maxZ = maxZ;
    } else {
      if (aimRotationStep2 != null) {
        aimRotationStep2.aimVelocityState.applyAimVelocityState(this.aimVelocityState);
      }

      positiveInfinity = Double.POSITIVE_INFINITY;
      if (aimRotationStep != null) {
        positiveInfinity =
            this.createDouble(aimRotationStep.index, aimRotationStep.count, maxY, maxZ);
        this.aimVelocityState.minZ = aimRotationStep.index;
        this.aimVelocityState.maxX = aimRotationStep.count;
      }

      if (this.createDouble(minZ2, maxX2, maxY, maxZ) < positiveInfinity) {
        this.aimVelocityState.minZ = minZ2;
        this.aimVelocityState.maxX = maxX2;
      } else {
        this.aimVelocityState.minZ = aimRotationStep.index;
        this.aimVelocityState.maxX = aimRotationStep.count;
      }

      this.aimVelocityState.maxY = maxY;
      this.aimVelocityState.maxZ = maxZ;
      AimVelocityState aimVelocityState2 = new AimVelocityState(this, (byte) 0);
      this.aimVelocityState.applyAimVelocityState(aimVelocityState2);
      if (this.createInt(this.aimVelocityState, null) > this.fastArrayList.getIndex()) {
        this.updateDouble(minZ2, maxX2, maxY, maxZ, doubleValue, doubleValue2);
        this.getAimRotationStep();
      } else {
        this.aimVelocityState.setAimVelocityState(aimVelocityState2);
        this.fastArrayList.update();
        this.refresh();
        this.createInt(this.aimVelocityState, this.fastArrayList);
        this.update();
      }
    }
  }

  public final void updateDouble(
      double minZ2, double maxX2, double maxY, double maxZ, double minZ3, double maxX3) {
    this.count = 0;
    this.minX = 9.0;
    this.minY = 3.0;
    this.minZ = minZ3;
    this.maxX = maxX3;
    this.index = 0;
    this.aimVelocityState.minZ = minZ2;
    this.aimVelocityState.maxX = maxX2;
    this.aimVelocityState.maxY = maxY;
    this.aimVelocityState.maxZ = maxZ;
    this.aimVelocityState.motionX = 9.0;
    this.aimVelocityState.motionY = 3.0;
    this.aimVelocityState.motionZ = minZ3;
    this.aimVelocityState.speed = maxX3;
    this.aimVelocityState.y = 0.0;
    this.aimVelocityState.z = 0.0;
    this.aimVelocityState.minX = 0.0;
    this.aimVelocityState.minY = 0.0;
    this.aimVelocityState.x = 0.0;
    this.fastArrayList.update();
    this.refresh();
    this.createInt(this.aimVelocityState, this.fastArrayList);
    this.update();
  }

  private int createInt(AimVelocityState aimVelocityState2, FastArrayList fastArrayList2) {
    int count2 = 0;

    while ((aimVelocityState2.x =
            MathHelper.buildDouble(
                aimVelocityState2.minZ - aimVelocityState2.maxY,
                aimVelocityState2.maxX - aimVelocityState2.maxZ))
        >= 1.0) {
      aimVelocityState2.motionY =
          MathHelper.readDouble(aimVelocityState2.motionY, aimVelocityState2.x);
      if (aimVelocityState2.x >= aimVelocityState2.speed) {
        aimVelocityState2.minX =
            aimVelocityState2.minX / x
                + (2.0 * MathHelper.getDouble() - 1.0) * aimVelocityState2.motionY / y;
        aimVelocityState2.minY =
            aimVelocityState2.minY / x
                + (2.0 * MathHelper.getDouble() - 1.0) * aimVelocityState2.motionY / y;
      } else {
        aimVelocityState2.minX = aimVelocityState2.minX / x;
        aimVelocityState2.minY = aimVelocityState2.minY / x;
        if (aimVelocityState2.motionZ < 3.0) {
          aimVelocityState2.motionZ = MathHelper.getDouble() * 3.0 + 3.0;
        } else {
          aimVelocityState2.motionZ = aimVelocityState2.motionZ / y;
        }
      }

      aimVelocityState2.y =
          aimVelocityState2.y
              + (aimVelocityState2.minX
                  + aimVelocityState2.motionX
                      * (aimVelocityState2.maxY - aimVelocityState2.minZ)
                      / aimVelocityState2.x);
      aimVelocityState2.z =
          aimVelocityState2.z
              + (aimVelocityState2.minY
                  + aimVelocityState2.motionX
                      * (aimVelocityState2.maxZ - aimVelocityState2.maxX)
                      / aimVelocityState2.x);
      double doubleValue;
      if ((doubleValue = MathHelper.buildDouble(aimVelocityState2.y, aimVelocityState2.z))
          > aimVelocityState2.motionZ) {
        double sum =
            aimVelocityState2.motionZ / 2.0
                + MathHelper.getDouble() * aimVelocityState2.motionZ / 2.0;
        aimVelocityState2.y = aimVelocityState2.y / doubleValue * sum;
        aimVelocityState2.z = aimVelocityState2.z / doubleValue * sum;
      }

      aimVelocityState2.minZ = aimVelocityState2.minZ + aimVelocityState2.y;
      aimVelocityState2.maxX = aimVelocityState2.maxX + aimVelocityState2.z;
      int intValue = (int) MathHelper.getLong(aimVelocityState2.minZ);
      int intValue2 = (int) MathHelper.getLong(aimVelocityState2.maxX);
      if (fastArrayList2 != null) {
        AimVelocityState aimVelocityState3;
        (aimVelocityState3 = new AimVelocityState(this, (byte) 0))
            .setAimVelocityState(aimVelocityState2);
        AimRotationStep aimRotationStep =
            new AimRotationStep(intValue, intValue2, aimVelocityState3);
        fastArrayList2.matchesObject(aimRotationStep);
      }

      if (++count2 > 40) {
        break;
      }
    }

    return count2;
  }

  public final void setFloat(float z2) {
    this.z = z2;
    this.update();
  }

  private void update() {
    if (!(this.z > 1.0F)) {
      this.ints = null;
    } else {
      int count2 = this.fastArrayList.getIndex();
      double z2 = this.z;
      int count3 = (int) MathHelper.getLong(--count2 / z2);
      double quotient = (double) count2 / count3;
      this.ints = new int[count3 + 1];
      double total = 0.0;

      for (int intIndex = 0; intIndex <= count3; intIndex++) {
        this.ints[intIndex] = (int) MathHelper.getLong(total);
        total += quotient;
      }
    }
  }

  @Override
  public final boolean isActive() {
    if (this.fastArrayList.getIndex() == 0) {
      return false;
    } else {
      return (this.getInt() < this.fastArrayList.getIndex());
    }
  }

  @Override
  public final AimRotationStep getAimRotationStep() {
    this.count++;
    this.size = this.getInt();
    this.index++;
    return this.size >= this.fastArrayList.getIndex()
        ? null
        : (AimRotationStep) this.fastArrayList.getObject(this.size);
  }

  private int getInt() {
    if (this.ints != null) {
      return this.index >= this.ints.length - 1
          ? this.fastArrayList.getIndex()
          : this.ints[this.index + 1];
    } else {
      return this.size + 1;
    }
  }

  private void refresh() {
    this.index = -1;
    this.size = -1;
  }
}
