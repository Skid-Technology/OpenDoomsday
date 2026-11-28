package com.doomsdayclient.mc.render;

import com.doomsdayclient.util.math.MathHelper;

public class Vec3d {
  public double x;
  public double y;
  public double z;

  public Vec3d() {}

  public Vec3d(double doubleValue, double doubleValue2, double doubleValue3) {
    this.append(doubleValue, doubleValue2, doubleValue3);
  }

  public final Vec3d append(double x2, double y2, double z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    return this;
  }

  public final Vec3d append() {
    this.x = Double.NaN;
    this.y = Double.NaN;
    this.z = Double.NaN;
    return this;
  }

  public final void setFloat(float floatValue) {
    float floatValue2 = (float) MathHelper.getDouble14(floatValue);
    floatValue = (float) MathHelper.getDouble13(floatValue);
    double x2 = this.x;
    double y2 = this.y * floatValue2 + this.z * floatValue;
    double z2 = this.z * floatValue2 - this.y * floatValue;
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public final void applyFloat(float floatValue) {
    float floatValue2 = (float) MathHelper.getDouble14(floatValue);
    floatValue = (float) MathHelper.getDouble13(floatValue);
    double x2 = this.x * floatValue2 + this.z * floatValue;
    double y2 = this.y;
    double z2 = this.z * floatValue2 - this.x * floatValue;
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public final double getDouble(Vec3d vec3d) {
    double difference = this.x - vec3d.x;
    double difference2 = this.y - vec3d.y;
    double difference3 = this.z - vec3d.z;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public final double getDouble() {
    return MathHelper.getDouble7(this.x * this.x + this.z * this.z);
  }

  public final double findDouble(Vec3d vec3d) {
    double difference = this.x - vec3d.x;
    double difference2 = this.z - vec3d.z;
    return MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public final double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    float floatValue = (float) (this.x - doubleValue);
    float floatValue2 = (float) (this.y - doubleValue2);
    float floatValue3 = (float) (this.z - doubleValue3);
    return MathHelper.getDouble7(
        floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3);
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      Vec3d other = (Vec3d) other2;
      if (this.x != other.x) {
        return false;
      } else if (this.y != other.y) {
        return false;
      } else {
        return (!(this.z != other.z));
      }
    }
  }

  public final Vec3d appendDouble(double doubleValue) {
    this.x *= doubleValue;
    this.y *= doubleValue;
    this.z *= doubleValue;
    return this;
  }

  public final Vec3d configure() {
    double product = this.z * this.z;
    product = this.y * this.y + product;
    double sum = this.x * this.x + product;
    double quotient = 1.0 / MathHelper.getDouble7(sum);
    this.x *= quotient;
    this.y *= quotient;
    this.z *= quotient;
    return this;
  }

  public final Vec3d configure(double doubleValue, double doubleValue2, double doubleValue3) {
    this.x += doubleValue;
    this.y += doubleValue2;
    this.z += doubleValue3;
    return this;
  }

  public final Vec3d build(double doubleValue, double doubleValue2, double doubleValue3) {
    this.x -= doubleValue;
    this.y -= doubleValue2;
    this.z -= doubleValue3;
    return this;
  }

  public final double readDouble() {
    double product = this.z * this.z;
    product = this.y * this.y + product;
    return MathHelper.getDouble7(this.x * this.x + product);
  }

  public final double createDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (doubleValue == doubleValue4
        && doubleValue2 == doubleValue5
        && doubleValue3 == doubleValue6) {
      return 0.0;
    } else {
      double difference = doubleValue4 - doubleValue;
      double difference2 = doubleValue5 - doubleValue2;
      double difference3 = doubleValue6 - doubleValue3;
      double difference4 = this.x - doubleValue;
      double difference5 = this.y - doubleValue2;
      double difference6 = this.z - doubleValue3;
      double sum = difference * difference4 + difference2 * difference5 + difference3 * difference6;
      double doubleValue7 =
          MathHelper.getDouble7(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      double doubleValue8 =
          MathHelper.getDouble7(
              difference4 * difference4 + difference5 * difference5 + difference6 * difference6);
      double doubleValue9;
      if ((doubleValue9 = sum / (doubleValue7 * doubleValue8)) < 0.0) {
        return doubleValue8;
      } else if (Double.isNaN(doubleValue9)) {
        return 0.0;
      } else if (doubleValue8 * doubleValue9 >= doubleValue7) {
        difference4 -= difference;
        difference5 -= difference2;
        difference6 -= difference3;
        return MathHelper.getDouble7(
            difference4 * difference4 + difference5 * difference5 + difference6 * difference6);
      } else {
        double doubleValue10 = MathHelper.getDouble7(1.0 - doubleValue9 * doubleValue9);
        return doubleValue8 * doubleValue10;
      }
    }
  }

  public final double createDouble(Vec3d vec3d, Vec3d vec3d2) {
    if (vec3d.equals(vec3d2)) {
      return 0.0;
    } else {
      double difference = vec3d2.x - vec3d.x;
      double difference2 = vec3d2.y - vec3d.y;
      double difference3 = vec3d2.z - vec3d.z;
      double difference4 = this.x - vec3d.x;
      double difference5 = this.y - vec3d.y;
      double difference6 = this.z - vec3d.z;
      double sum = difference * difference4 + difference2 * difference5 + difference3 * difference6;
      double doubleValue =
          MathHelper.getDouble7(
              difference * difference + difference2 * difference2 + difference3 * difference3);
      double doubleValue2 =
          MathHelper.getDouble7(
              difference4 * difference4 + difference5 * difference5 + difference6 * difference6);
      double doubleValue3;
      if ((doubleValue3 = sum / (doubleValue * doubleValue2)) < 0.0) {
        return doubleValue2;
      } else if (Double.isNaN(doubleValue3)) {
        return 0.0;
      } else if (doubleValue2 * doubleValue3 >= doubleValue) {
        difference4 -= difference;
        difference5 -= difference2;
        difference6 -= difference3;
        return MathHelper.getDouble7(
            difference4 * difference4 + difference5 * difference5 + difference6 * difference6);
      } else {
        double doubleValue4 = MathHelper.getDouble7(1.0 - doubleValue3 * doubleValue3);
        return doubleValue2 * doubleValue4;
      }
    }
  }

  public final Vec3d append2(double doubleValue, double doubleValue2, double doubleValue3) {
    this.x *= doubleValue;
    this.y *= doubleValue2;
    this.z *= doubleValue3;
    return this;
  }
}
