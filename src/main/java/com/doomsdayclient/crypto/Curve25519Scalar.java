package com.doomsdayclient.crypto;

import com.doomsdayclient.platform.probe.ProbeUtil;

public final class Curve25519Scalar {
  private long[] longs;
  private int index;
  private static Curve25519Scalar curve25519Scalar = new Curve25519Scalar();

  private Curve25519Scalar() {
    this.index = 9600;
    this.longs = new long[(this.index - 1 >>> 6) + 1];
    this.setInt(0);
    int intValue = 1;
    int intValue2 = 3;

    do {
      this.applyInt(this.index, intValue + intValue2, intValue2);
      intValue = this.createInt(this.index, intValue + 1);
      intValue2 = 2 * intValue + 1;
    } while (intValue > 0 && intValue2 < this.index);
  }

  public Curve25519Scalar(Curve25519Field curve25519Field, int index2) {
    this.longs = new long[(index2 - 1 >>> 6) + 1];
    this.index = index2;
    int intValue;
    int sum = ((intValue = curve25519Scalar.createInt(curve25519Scalar.index, 0)) << 1) + 1;
    Curve25519Point curve25519Point = new Curve25519Point(curve25519Field);
    Curve25519Point curve25519Point2 = new Curve25519Point();

    do {
      int intValue2 = curve25519Point.createInt(sum, curve25519Point2);
      int total;
      if ((total = sum - intValue2) % 2 == 0) {
        total += sum;
      }

      this.applyInt(index2, (total - 1) / 2, sum);
      sum =
          ((intValue = curve25519Scalar.createInt(curve25519Scalar.index, intValue + 1)) << 1) + 1;
    } while (intValue > 0);
  }

  private boolean matchesInt(int intValue) {
    int longIndex = intValue >>> 6;
    return ((this.longs[longIndex] & 1L << (intValue & 63)) != 0L);
  }

  private void setInt(int intValue) {
    int longIndex = intValue >>> 6;
    this.longs[longIndex] = this.longs[longIndex] | 1L << (intValue & 63);
  }

  private int createInt(int intValue, int count) {
    if (count >= intValue) {
      return -1;
    } else {
      while (this.matchesInt(count)) {
        if (++count >= intValue - 1) {
          return -1;
        }
      }

      return count;
    }
  }

  private void applyInt(int intValue, int total, int intValue2) {
    while (total < intValue) {
      this.setInt(total);
      total += intValue2;
    }
  }

  public final Curve25519Field createCurve25519Field(
      Curve25519Field curve25519Field, int intValue, ProbeUtil probeUtil) {
    byte total = 1;

    for (int longIndex = 0; longIndex < this.longs.length; longIndex++) {
      long longValue = ~this.longs[longIndex];

      for (int index2 = 0; index2 < 64; index2++) {
        Curve25519Field curve25519Field2;
        if ((longValue & 1L) == 1L
            && (curve25519Field2 =
                    curve25519Field.appendCurve25519Field(
                        Curve25519Field.getCurve25519Field(total)))
                .matchesInt(intValue, probeUtil)) {
          return curve25519Field2;
        }

        longValue >>>= 1;
        total += 2;
      }
    }

    return null;
  }
}
