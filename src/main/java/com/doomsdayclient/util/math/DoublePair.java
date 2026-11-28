package com.doomsdayclient.util.math;

public final class DoublePair {
  private static DoublePair doublePair = new DoublePair(Double.NaN, 0.0);
  private static DoublePair doublePair2 = new DoublePair(Double.POSITIVE_INFINITY, 0.0);
  private static DoublePair doublePair3 = new DoublePair(Double.NEGATIVE_INFINITY, 0.0);
  private final double x;
  private final double y;
  private final double z;

  public DoublePair(double x2) {
    this.x = x2;
    this.y = Double.longBitsToDouble(Double.doubleToRawLongBits(x2) & -134217728L);
    this.z = x2 - this.y;
  }

  private DoublePair(double doubleValue, double doubleValue2) {
    this(
        doubleValue == 0.0
            ? (doubleValue2 == 0.0 && Double.doubleToRawLongBits(doubleValue) == Long.MIN_VALUE
                ? -0.0
                : doubleValue2)
            : doubleValue + doubleValue2,
        doubleValue,
        doubleValue2);
  }

  private DoublePair(double x2, double y2, double z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public static double getDouble(DoublePair value) {
    return value.x;
  }

  private DoublePair appendDoublePair(DoublePair doublePair4) {
    DoublePair doublePair5 = new DoublePair(this.x * doublePair4.x);
    double difference =
        this.z * doublePair4.z
            - (doublePair5.x
                - this.y * doublePair4.y
                - this.z * doublePair4.y
                - this.y * doublePair4.z);
    return new DoublePair(doublePair5.y, doublePair5.z + difference);
  }

  public final DoublePair append() {
    double quotient = 1.0 / this.x;
    DoublePair doublePair4 = new DoublePair(quotient);
    DoublePair doublePair5;
    double doubleValue;
    return Double.isNaN(
            doubleValue =
                (doublePair5 = this.appendDoublePair(doublePair4)).y - 1.0 + doublePair5.z)
        ? doublePair4
        : new DoublePair(doublePair4.y, doublePair4.z - doubleValue / this.x);
  }

  public static DoublePair createDoublePair(DoublePair doublePair4, long longValue) {
    DoublePair doublePair5 = new DoublePair(1.0);
    DoublePair doublePair6 = new DoublePair(doublePair4.x, doublePair4.y, doublePair4.z);

    for (long index = longValue; index != 0L; index >>>= 1) {
      if ((index & 1L) != 0L) {
        doublePair5 = doublePair5.appendDoublePair(doublePair6);
      }

      doublePair6 = doublePair6.appendDoublePair(doublePair6);
    }

    if (!Double.isNaN(doublePair5.x)) {
      return doublePair5;
    } else if (Double.isNaN(doublePair4.x)) {
      return doublePair;
    } else if (MathHelper.getDouble2(doublePair4.x) < 1.0) {
      return new DoublePair(MathHelper.createDouble3(0.0, doublePair4.x), 0.0);
    } else {
      return doublePair4.x < 0.0 && (longValue & 1L) == 1L ? doublePair3 : doublePair2;
    }
  }
}
