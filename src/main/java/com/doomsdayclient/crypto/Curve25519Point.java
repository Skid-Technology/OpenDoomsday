package com.doomsdayclient.crypto;

import com.doomsdayclient.platform.WindowsEnvironmentKeys;

public class Curve25519Point {
  private int[] ints;
  private int index;
  private int count = 0;
  private static Curve25519Point curve25519Point = new Curve25519Point(1);

  static {
    Curve25519Point.class.desiredAssertionStatus();
  }

  public Curve25519Point() {
    this.ints = new int[1];
    this.index = 0;
  }

  public Curve25519Point(int intValue) {
    this.ints = new int[1];
    this.index = 1;
    this.ints[0] = intValue;
  }

  public Curve25519Point(int[] ints2) {
    this.ints = ints2;
    this.index = ints2.length;
  }

  public Curve25519Point(Curve25519Field curve25519Field) {
    this.index = curve25519Field.ints.length;
    this.ints = WindowsEnvironmentKeys.createIntArray(curve25519Field.ints, this.index);
  }

  private Curve25519Point(Curve25519Point curve25519Point2) {
    this.index = curve25519Point2.index;
    this.ints =
        WindowsEnvironmentKeys.createIntArray(
            curve25519Point2.ints, curve25519Point2.count, curve25519Point2.count + this.index);
  }

  private void setInt(int index2) {
    if (index2 > this.ints.length) {
      this.ints = new int[index2];
    }

    WindowsEnvironmentKeys.setIntArray(this.ints);
    this.count = 0;
    this.index = index2;
  }

  public final Curve25519Field getCurve25519Field(int intValue) {
    return this.index != 0 && intValue != 0
        ? new Curve25519Field(
            this.count <= 0 && this.ints.length == this.index
                ? this.ints
                : WindowsEnvironmentKeys.createIntArray(
                    this.ints, this.count, this.count + this.index),
            intValue)
        : Curve25519Field.CURVE25519FIELD2;
  }

  public final Curve25519Field getCurve25519Field() {
    this.clearState();
    return this.getCurve25519Field(this.isValid() ? 0 : 1);
  }

  private void update() {
    this.count = this.index = 0;
    int intIndex = 0;

    for (int index2 = this.ints.length; intIndex < index2; intIndex++) {
      this.ints[intIndex] = 0;
    }
  }

  private void refresh() {
    this.count = this.index = 0;
  }

  private int getInt(Curve25519Point curve25519Point2) {
    int index2 = curve25519Point2.index;
    if (this.index < index2) {
      return -1;
    } else if (this.index > index2) {
      return 1;
    } else {
      int[] ints2 = curve25519Point2.ints;
      int intIndex = this.count;

      for (int intIndex2 = curve25519Point2.count;
          intIndex < this.index + this.count;
          intIndex2++) {
        int sum = this.ints[intIndex] + Integer.MIN_VALUE;
        int sum2 = ints2[intIndex2] + Integer.MIN_VALUE;
        if (sum < sum2) {
          return -1;
        }

        if (sum > sum2) {
          return 1;
        }

        intIndex++;
      }

      return 0;
    }
  }

  private int createInt(Curve25519Point curve25519Point2, int intValue) {
    int index2 = curve25519Point2.index;
    if ((intValue = this.index - intValue) < index2) {
      return -1;
    } else if (intValue > index2) {
      return 1;
    } else {
      int[] ints2 = curve25519Point2.ints;
      int intIndex = this.count;

      for (int intIndex2 = curve25519Point2.count; intIndex < intValue + this.count; intIndex2++) {
        int sum = this.ints[intIndex] + Integer.MIN_VALUE;
        int sum2 = ints2[intIndex2] + Integer.MIN_VALUE;
        if (sum < sum2) {
          return -1;
        }

        if (sum > sum2) {
          return 1;
        }

        intIndex++;
      }

      return 0;
    }
  }

  private final int getInt() {
    if (this.index == 0) {
      return -1;
    } else {
      int count2 = this.index - 1;

      while (count2 > 0 && this.ints[count2 + this.count] == 0) {
        count2--;
      }

      int intValue;
      return (intValue = this.ints[count2 + this.count]) == 0
          ? -1
          : (this.index - 1 - count2 << 5) + Curve25519Field.findInt(intValue);
    }
  }

  private void clearState() {
    if (this.index == 0) {
      this.count = 0;
    } else {
      int intIndex = this.count;
      if (this.ints[intIndex] == 0) {
        int sum = intIndex + this.index;

        do {
          intIndex++;
        } while (intIndex < sum && this.ints[intIndex] == 0);

        intIndex -= this.count;
        this.index -= intIndex;
        this.count = this.index == 0 ? 0 : this.count + intIndex;
      }
    }
  }

  public final int[] getIntArray() {
    int[] intArray = new int[this.index];

    for (int index2 = 0; index2 < this.index; index2++) {
      intArray[index2] = this.ints[this.count + index2];
    }

    return intArray;
  }

  private void applyIntArray(int[] ints2, int index2) {
    this.ints = ints2;
    this.index = index2;
    this.count = 0;
  }

  private boolean isActive() {
    return (this.index == 1 && this.ints[this.count] == 1);
  }

  public final boolean isValid() {
    return (this.index == 0);
  }

  private boolean isReady() {
    return (!(this.index != 0 && (this.ints[this.count + this.index - 1] & 1) != 0));
  }

  @Override
  public String toString() {
    return this.getCurve25519Field(1).toString();
  }

  private void applyInt(int intValue) {
    if (intValue / 32 >= this.index) {
      this.refresh();
    } else {
      this.onInt(intValue);
    }
  }

  private void onInt(int intValue) {
    if (this.index != 0) {
      int intValue2 = intValue >>> 5;
      intValue &= 31;
      this.index -= intValue2;
      if (intValue != 0) {
        intValue2 = Curve25519Field.parseInt(this.ints[this.count]);
        if (intValue >= intValue2) {
          this.setInt3(32 - intValue);
          this.index--;
        } else {
          this.setInt2(intValue);
        }
      }
    }
  }

  private void writeInt(int intValue) {
    if (intValue > 0) {
      this.updateInt(intValue);
    }
  }

  public final void updateInt(int index2) {
    if (this.index != 0) {
      int intValue = index2 >>> 5;
      int intValue2 = index2 & 31;
      int intValue3 = Curve25519Field.parseInt(this.ints[this.count]);
      if (index2 <= 32 - intValue3) {
        this.setInt3(intValue2);
      } else {
        index2 = this.index + intValue + 1;
        if (intValue2 <= 32 - intValue3) {
          index2--;
        }

        if (this.ints.length < index2) {
          int[] intValues = new int[index2];

          for (int index3 = 0; index3 < this.index; index3++) {
            intValues[index3] = this.ints[this.count + index3];
          }

          this.applyIntArray(intValues, index2);
        } else if (this.ints.length - this.count >= index2) {
          for (int index4 = 0; index4 < index2 - this.index; index4++) {
            this.ints[this.count + this.index + index4] = 0;
          }
        } else {
          for (int intIndex = 0; intIndex < this.index; intIndex++) {
            this.ints[intIndex] = this.ints[this.count + intIndex];
          }

          for (int intIndex2 = this.index; intIndex2 < index2; intIndex2++) {
            this.ints[intIndex2] = 0;
          }

          this.count = 0;
        }

        this.index = index2;
        if (intValue2 != 0) {
          if (intValue2 <= 32 - intValue3) {
            this.setInt3(intValue2);
          } else {
            this.setInt2(32 - intValue2);
          }
        }
      }
    }
  }

  private int createInt(int[] integers, int[] integers2, int intValue) {
    long intValue2 = 0L;

    for (int integerIndex = integers.length - 1; integerIndex >= 0; integerIndex--) {
      long sum =
          (integers[integerIndex] & 4294967295L)
              + (integers2[integerIndex + intValue] & 4294967295L)
              + intValue2;
      integers2[integerIndex + intValue] = (int) sum;
      intValue2 = sum >>> 32;
    }

    return (int) intValue2;
  }

  private int createInt(
      int[] integers, int[] integers2, int intValue, int intValue2, int integerIndex) {
    long longValue = intValue & 4294967295L;
    long intValue3 = 0L;
    integerIndex += intValue2;

    for (int integerIndex2 = intValue2 - 1; integerIndex2 >= 0; integerIndex2--) {
      long sum = (integers2[integerIndex2] & 4294967295L) * longValue + intValue3;
      long difference = integers[integerIndex] - sum;
      int integerIndex3 = integerIndex;
      integerIndex--;
      integers[integerIndex3] = (int) difference;
      intValue3 =
          (sum >>> 32) + ((difference & 4294967295L) > (~((int) sum) & 4294967295L) ? 1 : 0);
    }

    return (int) intValue3;
  }

  private final void setInt2(int shift) {
    int[] ints2 = this.ints;
    int shift2 = 32 - shift;
    int intIndex = this.count + this.index - 1;

    for (int index2 = ints2[intIndex]; intIndex > this.count; intIndex--) {
      int intValue = index2;
      index2 = ints2[intIndex - 1];
      ints2[intIndex] = index2 << shift2 | intValue >>> shift;
    }

    ints2[this.count] = ints2[this.count] >>> shift;
  }

  private final void setInt3(int shift) {
    int[] ints2 = this.ints;
    int shift2 = 32 - shift;
    int intIndex = this.count;
    int intValue = ints2[intIndex];

    for (int index2 = intIndex + this.index - 1; intIndex < index2; intIndex++) {
      int intValue2 = intValue;
      intValue = ints2[intIndex + 1];
      ints2[intIndex] = intValue2 << shift | intValue >>> shift2;
    }

    ints2[this.count + this.index - 1] = ints2[this.count + this.index - 1] << shift;
  }

  private Curve25519Field findCurve25519Field(int count2) {
    if (this.isValid()) {
      return Curve25519Field.CURVE25519FIELD2;
    } else if (this.index < count2) {
      return this.getCurve25519Field(1);
    } else {
      while (count2 > 0 && this.ints[this.count + this.index - count2] == 0) {
        count2--;
      }

      int intValue = count2 > 0 ? 1 : 0;
      return new Curve25519Field(
          WindowsEnvironmentKeys.createIntArray(
              this.ints, this.count + this.index - count2, this.count + this.index),
          intValue);
    }
  }

  private void setInt4(int index2) {
    if (this.index >= index2) {
      this.count = this.count + (this.index - index2);
      this.index = index2;
    }
  }

  public final void setCurve25519Point(Curve25519Point curve25519Point2) {
    int count2 = this.index;
    int count3 = curve25519Point2.index;
    int index2 = this.index > curve25519Point2.index ? this.index : curve25519Point2.index;
    int[] ints2;
    int integerIndex = (ints2 = this.ints.length < index2 ? new int[index2] : this.ints).length - 1;
    long longValue = 0L;

    while (count2 > 0 && count3 > 0) {
      count2--;
      count3--;
      long sum =
          (this.ints[count2 + this.count] & 4294967295L)
              + (curve25519Point2.ints[count3 + curve25519Point2.count] & 4294967295L)
              + longValue;
      int integerIndex2 = integerIndex;
      integerIndex--;
      ints2[integerIndex2] = (int) sum;
      longValue = sum >>> 32;
    }

    while (count2 > 0) {
      count2--;
      if (longValue == 0L && ints2 == this.ints && integerIndex == count2 + this.count) {
        return;
      }

      long sum2 = (this.ints[count2 + this.count] & 4294967295L) + longValue;
      int integerIndex3 = integerIndex;
      integerIndex--;
      ints2[integerIndex3] = (int) sum2;
      longValue = sum2 >>> 32;
    }

    while (count3 > 0) {
      count3--;
      long sum3 =
          (curve25519Point2.ints[count3 + curve25519Point2.count] & 4294967295L) + longValue;
      int integerIndex4 = integerIndex;
      integerIndex--;
      ints2[integerIndex4] = (int) sum3;
      longValue = sum3 >>> 32;
    }

    if (longValue > 0L) {
      if (ints2.length < ++index2) {
        int[] intValues = new int[index2];
        int length = ints2.length;
        WindowsEnvironmentKeys.applyIntArray(ints2, 0, intValues, 1, length);
        intValues[0] = 1;
        ints2 = intValues;
      } else {
        ints2[integerIndex] = 1;
      }
    }

    this.ints = ints2;
    this.index = index2;
    this.count = ints2.length - index2;
  }

  private void applyCurve25519Point(Curve25519Point curve25519Point2, int count2) {
    if (!curve25519Point2.isValid()) {
      int count3 = this.index;
      count2 = curve25519Point2.index + count2;
      int index2 = this.index > count2 ? this.index : count2;
      int[] ints2;
      int integerIndex =
          (ints2 = this.ints.length < index2 ? new int[index2] : this.ints).length - 1;
      long longValue = 0L;

      while (count3 > 0 && count2 > 0) {
        count3--;
        count2--;
        int intValue =
            count2 + curve25519Point2.count < curve25519Point2.ints.length
                ? curve25519Point2.ints[count2 + curve25519Point2.count]
                : 0;
        long sum =
            (this.ints[count3 + this.count] & 4294967295L) + (intValue & 4294967295L) + longValue;
        int integerIndex2 = integerIndex;
        integerIndex--;
        ints2[integerIndex2] = (int) sum;
        longValue = sum >>> 32;
      }

      while (count3 > 0) {
        count3--;
        if (longValue == 0L && ints2 == this.ints && integerIndex == count3 + this.count) {
          return;
        }

        long sum2 = (this.ints[count3 + this.count] & 4294967295L) + longValue;
        int integerIndex3 = integerIndex;
        integerIndex--;
        ints2[integerIndex3] = (int) sum2;
        longValue = sum2 >>> 32;
      }

      while (count2 > 0) {
        count2--;
        long sum3 =
            ((count2 + curve25519Point2.count < curve25519Point2.ints.length
                        ? curve25519Point2.ints[count2 + curve25519Point2.count]
                        : 0)
                    & 4294967295L)
                + longValue;
        int integerIndex4 = integerIndex;
        integerIndex--;
        ints2[integerIndex4] = (int) sum3;
        longValue = sum3 >>> 32;
      }

      if (longValue > 0L) {
        if (ints2.length < ++index2) {
          int[] intValues = new int[index2];
          int length = ints2.length;
          WindowsEnvironmentKeys.applyIntArray(ints2, 0, intValues, 1, length);
          intValues[0] = 1;
          ints2 = intValues;
        } else {
          ints2[integerIndex] = 1;
        }
      }

      this.ints = ints2;
      this.index = index2;
      this.count = ints2.length - index2;
    }
  }

  private void updateCurve25519Point(Curve25519Point curve25519Point2, int intValue) {
    if (!curve25519Point2.isValid()) {
      int index2 = this.index;
      intValue = curve25519Point2.index + intValue;
      int index3 = this.index > intValue ? this.index : intValue;
      int[] ints2;
      if (this.ints.length < index3) {
        ints2 = new int[index3];
      } else {
        ints2 = this.ints;
        WindowsEnvironmentKeys.applyIntArray(this.ints, this.count + this.index, this.ints.length);
      }

      int difference = ints2.length - 1;
      int difference2 = difference + 1 - index2;
      int count2 = this.count;
      int[] ints3 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints3, count2, ints2, difference2, index2);
      intValue -= index2;
      difference -= index2;
      index2 = createInt(intValue, curve25519Point2.ints.length - curve25519Point2.count);
      int difference3 = difference + 1 - intValue;
      int count3 = curve25519Point2.count;
      int[] ints4 = curve25519Point2.ints;
      WindowsEnvironmentKeys.applyIntArray(ints4, count3, ints2, difference3, index2);

      for (int index4 = difference + 1 - intValue + index2; index4 < difference + 1; index4++) {
        ints2[index4] = 0;
      }

      this.ints = ints2;
      this.index = index3;
      this.count = ints2.length - index3;
    }
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  private void writeCurve25519Point(Curve25519Point curve25519Point2, int index2) {
    if ((curve25519Point2 = new Curve25519Point(curve25519Point2)).count + curve25519Point2.index
        >= index2) {
      curve25519Point2.count = curve25519Point2.count + curve25519Point2.index - index2;
      curve25519Point2.index = index2;
    }

    curve25519Point2.clearState();
    this.setCurve25519Point(curve25519Point2);
  }

  public final int findInt(Curve25519Point curve25519Point2) {
    Curve25519Point curve25519Point3 = this;
    int[] ints2 = this.ints;
    int intValue;
    if ((intValue = this.getInt(curve25519Point2)) == 0) {
      this.refresh();
      return 0;
    } else {
      if (intValue < 0) {
        curve25519Point3 = curve25519Point2;
        curve25519Point2 = this;
      }

      int index2 = curve25519Point3.index;
      if (ints2.length < index2) {
        ints2 = new int[index2];
      }

      long intValue2 = 0L;
      int count2 = curve25519Point3.index;
      int count3 = curve25519Point2.index;
      int count4 = ints2.length - 1;

      while (count3 > 0) {
        count2--;
        count3--;
        intValue2 =
            (curve25519Point3.ints[count2 + curve25519Point3.count] & 4294967295L)
                - (curve25519Point2.ints[count3 + curve25519Point2.count] & 4294967295L)
                - (int) (-(intValue2 >> 32));
        int index3 = count4;
        count4--;
        ints2[index3] = (int) intValue2;
      }

      while (count2 > 0) {
        count2--;
        intValue2 =
            (curve25519Point3.ints[count2 + curve25519Point3.count] & 4294967295L)
                - (int) (-(intValue2 >> 32));
        int index4 = count4;
        count4--;
        ints2[index4] = (int) intValue2;
      }

      this.ints = ints2;
      this.index = index2;
      this.count = this.ints.length - index2;
      this.clearState();
      return intValue;
    }
  }

  public final void applyCurve25519Point(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    int index2 = this.index;
    int index3 = curve25519Point2.index;
    int index4 = index2 + index3;
    if (curve25519Point3.ints.length < index4) {
      curve25519Point3.ints = new int[index4];
    }

    curve25519Point3.count = 0;
    curve25519Point3.index = index4;
    long intValue = 0L;
    index4 = index3 - 1;

    for (int intIndex = index3 + index2 - 1; index4 >= 0; intIndex--) {
      long sum =
          (curve25519Point2.ints[index4 + curve25519Point2.count] & 4294967295L)
                  * (this.ints[index2 - 1 + this.count] & 4294967295L)
              + intValue;
      curve25519Point3.ints[intIndex] = (int) sum;
      intValue = sum >>> 32;
      index4--;
    }

    curve25519Point3.ints[index2 - 1] = (int) intValue;

    for (int intIndex2 = index2 - 2; intIndex2 >= 0; intIndex2--) {
      intValue = 0L;
      int count2 = index3 - 1;

      for (int intIndex3 = index3 + intIndex2; count2 >= 0; intIndex3--) {
        long sum2 =
            (curve25519Point2.ints[count2 + curve25519Point2.count] & 4294967295L)
                    * (this.ints[intIndex2 + this.count] & 4294967295L)
                + (curve25519Point3.ints[intIndex3] & 4294967295L)
                + intValue;
        curve25519Point3.ints[intIndex3] = (int) sum2;
        intValue = sum2 >>> 32;
        count2--;
      }

      curve25519Point3.ints[intIndex2] = (int) intValue;
    }

    curve25519Point3.clearState();
  }

  private void applyInt(int intValue, Curve25519Point curve25519Point2) {
    if (intValue == 1) {
      int index2 = this.index;
      if (curve25519Point2.ints.length < index2) {
        curve25519Point2.ints = new int[index2];
      }

      int[] ints2 = curve25519Point2.ints;
      int count2 = this.count;
      int[] ints3 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints3, count2, ints2, 0, index2);
      curve25519Point2.index = index2;
      curve25519Point2.count = 0;
    } else if (intValue == 0) {
      curve25519Point2.update();
    } else {
      long longValue = intValue & 4294967295L;
      int[] ints4 =
          curve25519Point2.ints.length < this.index + 1
              ? new int[this.index + 1]
              : curve25519Point2.ints;
      long intValue2 = 0L;

      for (int index3 = this.index - 1; index3 >= 0; index3--) {
        long sum = longValue * (this.ints[index3 + this.count] & 4294967295L) + intValue2;
        ints4[index3 + 1] = (int) sum;
        intValue2 = sum >>> 32;
      }

      if (intValue2 == 0L) {
        curve25519Point2.count = 1;
        curve25519Point2.index = this.index;
      } else {
        curve25519Point2.count = 0;
        curve25519Point2.index = this.index + 1;
        ints4[0] = (int) intValue2;
      }

      curve25519Point2.ints = ints4;
    }
  }

  public final int createInt(int intValue, Curve25519Point curve25519Point2) {
    long longValue = intValue & 4294967295L;
    if (this.index == 1) {
      long longValue2;
      int intValue2 = (int) ((longValue2 = this.ints[this.count] & 4294967295L) / longValue);
      int intValue3 = (int) (longValue2 - intValue2 * longValue);
      curve25519Point2.ints[0] = intValue2;
      curve25519Point2.index = intValue2 == 0 ? 0 : 1;
      curve25519Point2.count = 0;
      return intValue3;
    } else {
      if (curve25519Point2.ints.length < this.index) {
        curve25519Point2.ints = new int[this.index];
      }

      curve25519Point2.count = 0;
      curve25519Point2.index = this.index;
      int intValue4 = Curve25519Field.fromInt(intValue);
      int intValue5;
      long longValue3;
      if ((longValue3 = (intValue5 = this.ints[this.count]) & 4294967295L) < longValue) {
        curve25519Point2.ints[0] = 0;
      } else {
        curve25519Point2.ints[0] = (int) (longValue3 / longValue);
        longValue3 =
            (intValue5 = (int) (longValue3 - curve25519Point2.ints[0] * longValue)) & 4294967295L;
      }

      int count2 = this.index;

      while (--count2 > 0) {

        long longValue4;
        int intValue6;
        if ((longValue4 =
                longValue3 << 32 | this.ints[this.count + this.index - count2] & 4294967295L)
            >= 0L) {
          intValue6 = (int) (longValue4 / longValue);
          intValue5 = (int) (longValue4 - intValue6 * longValue);
        } else {
          long longValue5;
          intValue6 = (int) (longValue5 = createLong(longValue4, intValue));
          intValue5 = (int) (longValue5 >>> 32);
        }

        curve25519Point2.ints[this.index - count2] = intValue6;
        longValue3 = intValue5 & 4294967295L;
      }
      curve25519Point2.clearState();
      if (intValue4 > 0) {
        return intValue5 % intValue;
      }

      return intValue5;
    }
  }

  public final Curve25519Point append(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    return curve25519Point2.index >= 80 && this.index - curve25519Point2.index >= 40
        ? this.append2(curve25519Point2, curve25519Point3)
        : this.build(curve25519Point2, curve25519Point3);
  }

  public final Curve25519Point configure(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    return this.build(curve25519Point2, curve25519Point3);
  }

  private Curve25519Point build(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    if (this.index == 0) {
      curve25519Point3.index = curve25519Point3.count = 0;
      return new Curve25519Point();
    } else {
      int intValue;
      if ((intValue = this.getInt(curve25519Point2)) < 0) {
        curve25519Point3.index = curve25519Point3.count = 0;
        return new Curve25519Point(this);
      } else if (intValue == 0) {
        curve25519Point3.ints[0] = curve25519Point3.index = 1;
        curve25519Point3.count = 0;
        return new Curve25519Point();
      } else {
        curve25519Point3.update();
        if (curve25519Point2.index == 1) {
          return (intValue =
                      this.createInt(
                          curve25519Point2.ints[curve25519Point2.count], curve25519Point3))
                  == 0
              ? new Curve25519Point()
              : new Curve25519Point(intValue);
        } else if (this.index >= 6
            && (intValue = createInt(this.getInt(), curve25519Point2.getInt())) >= 96) {
          Curve25519Point curve25519Point4 = new Curve25519Point(this);
          curve25519Point2 = new Curve25519Point(curve25519Point2);
          curve25519Point4.onInt(intValue);
          curve25519Point2.onInt(intValue);
          Curve25519Point curve25519Point5;
          (curve25519Point5 = curve25519Point4.build(curve25519Point2, curve25519Point3))
              .updateInt(intValue);
          return curve25519Point5;
        } else {
          return this.append5(curve25519Point2, curve25519Point3);
        }
      }
    }
  }

  private static long getLong(long longValue) {
    return 0L >= longValue ? 0L : longValue;
  }

  public final Curve25519Point append2(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    int index2 = this.index;
    int index3 = curve25519Point2.index;
    curve25519Point3.count = curve25519Point3.index = 0;
    if (index2 < index3) {
      return this;
    } else {
      index2 = 1 << 32 - Curve25519Field.fromInt(index3 / 80);
      index2 = (index3 + index2 - 1) / index2 * index2;
      long longValue;
      index3 = (int) getLong((longValue = 32L * index2) - curve25519Point2.getLong());
      Curve25519Point curve25519Point4;
      (curve25519Point4 = new Curve25519Point(curve25519Point2)).writeInt(index3);
      Curve25519Point curve25519Point5;
      (curve25519Point5 = new Curve25519Point(this)).writeInt(index3);
      int intValue;
      if ((intValue = (int) ((curve25519Point5.getLong() + longValue) / longValue)) < 2) {
        intValue = 2;
      }

      Curve25519Point curve25519Point6 = curve25519Point5.append(intValue - 1, intValue, index2);
      Curve25519Point curve25519Point7;
      (curve25519Point7 = curve25519Point5.append(intValue - 2, intValue, index2))
          .updateCurve25519Point(curve25519Point6, index2);
      curve25519Point6 = new Curve25519Point();

      for (int index4 = intValue - 2; index4 > 0; index4--) {
        Curve25519Point curve25519Point8 =
            curve25519Point7.append3(curve25519Point4, curve25519Point6);
        (curve25519Point7 = curve25519Point5.append(index4 - 1, intValue, index2))
            .updateCurve25519Point(curve25519Point8, index2);
        curve25519Point3.applyCurve25519Point(curve25519Point6, index4 * index2);
      }

      Curve25519Point curve25519Point9 =
          curve25519Point7.append3(curve25519Point4, curve25519Point6);
      curve25519Point3.setCurve25519Point(curve25519Point6);
      curve25519Point9.onInt(index3);
      return curve25519Point9;
    }
  }

  private Curve25519Point append3(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    int index2 = curve25519Point2.index;
    if (curve25519Point2.index % 2 == 0 && index2 >= 80) {
      Curve25519Point curve25519Point4;
      (curve25519Point4 = new Curve25519Point(this)).applyInt(32 * (index2 / 2));
      this.setInt4(index2 / 2);
      Curve25519Point curve25519Point5 = new Curve25519Point();
      curve25519Point4 = curve25519Point4.append4(curve25519Point2, curve25519Point5);
      this.updateCurve25519Point(curve25519Point4, index2 / 2);
      curve25519Point2 = this.append4(curve25519Point2, curve25519Point3);
      curve25519Point3.updateCurve25519Point(curve25519Point5, index2 / 2);
      return curve25519Point2;
    } else {
      return this.build(curve25519Point2, curve25519Point3);
    }
  }

  private Curve25519Point append4(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    int quotient = curve25519Point2.index / 2;
    Curve25519Point curve25519Point4;
    (curve25519Point4 = new Curve25519Point(this)).applyInt(quotient << 5);
    Curve25519Point curve25519Point5;
    (curve25519Point5 = new Curve25519Point(curve25519Point2)).applyInt(quotient << 5);
    Curve25519Field curve25519Field = curve25519Point2.findCurve25519Field(quotient);
    if (this.createInt(curve25519Point2, quotient) < 0) {
      curve25519Point4 = curve25519Point4.append3(curve25519Point5, curve25519Point3);
      curve25519Point5 =
          new Curve25519Point(
              curve25519Point3.getCurve25519Field().appendCurve25519Field2(curve25519Field));
    } else {
      curve25519Point3.setInt(quotient);
      curve25519Point4.setCurve25519Point(curve25519Point5);
      curve25519Point5.updateInt(quotient << 5);
      curve25519Point4.findInt(curve25519Point5);
      (curve25519Point5 = new Curve25519Point(curve25519Field)).updateInt(quotient << 5);
      curve25519Point5.findInt(new Curve25519Point(curve25519Field));
    }

    curve25519Point4.updateInt(quotient << 5);
    curve25519Point4.writeCurve25519Point(this, quotient);

    while (curve25519Point4.getInt(curve25519Point5) < 0) {
      curve25519Point4.setCurve25519Point(curve25519Point2);
      curve25519Point3.findInt(curve25519Point);
    }

    curve25519Point4.findInt(curve25519Point5);
    return curve25519Point4;
  }

  private Curve25519Point append(int index2, int intValue, int intValue2) {
    int intValue3;
    if ((intValue3 = index2 * intValue2) >= this.index) {
      return new Curve25519Point();
    } else {
      if (index2 == intValue - 1) {
        index2 = this.index;
      } else {
        index2 = (index2 + 1) * intValue2;
      }

      if (index2 > this.index) {
        return new Curve25519Point();
      } else {
        int[] intArray =
            WindowsEnvironmentKeys.createIntArray(
                this.ints, this.count + this.index - index2, this.count + this.index - intValue3);
        return new Curve25519Point(intArray);
      }
    }
  }

  private long getLong() {
    return this.index == 0
        ? 0L
        : ((long) this.index << 5) - Curve25519Field.fromInt(this.ints[this.count]);
  }

  private static void applyIntArray(
      int[] integers, int integerIndex, int intValue, int[] integers2, int intValue2, int shift) {
    int shift2 = 32 - shift;
    int intValue3 = integers[integerIndex];

    for (int index2 = 0; index2 < intValue - 1; index2++) {
      int intValue4 = intValue3;
      intValue3 = integers[++integerIndex];
      integers2[intValue2 + index2] = intValue4 << shift | intValue3 >>> shift2;
    }

    integers2[intValue2 + intValue - 1] = intValue3 << shift;
  }

  private Curve25519Point append5(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3) {
    int shift = Curve25519Field.fromInt(curve25519Point2.ints[curve25519Point2.count]);
    int length = curve25519Point2.index;
    int[] intValues;
    if (shift > 0) {
      intValues = new int[length];
      applyIntArray(curve25519Point2.ints, curve25519Point2.count, length, intValues, 0, shift);
      if (Curve25519Field.fromInt(this.ints[this.count]) >= shift) {
        int[] intValues2 = new int[this.index + 1];
        (curve25519Point2 = new Curve25519Point(intValues2)).index = this.index;
        curve25519Point2.count = 1;
        applyIntArray(this.ints, this.count, this.index, intValues2, 1, shift);
      } else {
        int[] intValues3 = new int[this.index + 2];
        (curve25519Point2 = new Curve25519Point(intValues3)).index = this.index + 1;
        curve25519Point2.count = 1;
        int intIndex = this.count;
        int intValue = 0;
        int shift2 = 32 - shift;

        for (int index2 = 1; index2 < this.index + 1; intIndex++) {
          int intValue2 = intValue;
          intValue = this.ints[intIndex];
          intValues3[index2] = intValue2 << shift | intValue >>> shift2;
          index2++;
        }

        intValues3[this.index + 1] = intValue << shift;
      }
    } else {
      intValues =
          WindowsEnvironmentKeys.createIntArray(
              curve25519Point2.ints,
              curve25519Point2.count,
              curve25519Point2.count + curve25519Point2.index);
      curve25519Point2 = new Curve25519Point(new int[this.index + 1]);
      int index3 = this.index;
      int[] ints2 = curve25519Point2.ints;
      int count2 = this.count;
      int[] ints3 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints3, count2, ints2, 1, index3);
      curve25519Point2.index = this.index;
      curve25519Point2.count = 1;
    }

    int index4 = curve25519Point2.index;
    int index5 = curve25519Point2.index - length + 1;
    if (curve25519Point3.ints.length < index5) {
      curve25519Point3.ints = new int[index5];
      curve25519Point3.count = 0;
    }

    curve25519Point3.index = index5;
    int[] ints4 = curve25519Point3.ints;
    if (curve25519Point2.index == index4) {
      curve25519Point2.count = 0;
      curve25519Point2.ints[0] = 0;
      curve25519Point2.index++;
    }

    int intValue3;
    long longValue = (intValue3 = intValues[0]) & 4294967295L;
    index4 = intValues[1];

    for (int intIndex2 = 0; intIndex2 < index5 - 1; intIndex2++) {
      int intValue4 = 0;
      int longValue2;
      int sum =
          (longValue2 = curve25519Point2.ints[intIndex2 + curve25519Point2.count])
              + Integer.MIN_VALUE;
      int intValue5 = curve25519Point2.ints[intIndex2 + 1 + curve25519Point2.count];
      int count3;
      int intValue6;
      if (longValue2 == intValue3) {
        count3 = -1;
        intValue4 = (intValue6 = longValue2 + intValue5) + Integer.MIN_VALUE < sum ? 1 : 0;
      } else {
        long longValue3;
        if ((longValue3 = (long) longValue2 << 32 | intValue5 & 4294967295L) >= 0L) {
          count3 = (int) (longValue3 / longValue);
          intValue6 = (int) (longValue3 - count3 * longValue);
        } else {
          long longValue4;
          count3 = (int) (longValue4 = createLong(longValue3, intValue3));
          intValue6 = (int) (longValue4 >>> 32);
        }
      }

      if (count3 != 0) {
        if (intValue4 == 0) {
          long longValue5 =
              curve25519Point2.ints[intIndex2 + 2 + curve25519Point2.count] & 4294967295L;
          long longValue6 = (intValue6 & 4294967295L) << 32 | longValue5;
          long product = (index4 & 4294967295L) * (count3 & 4294967295L);
          if (this.matchesLong(product, longValue6)) {
            count3--;
            if (((intValue6 = (int) ((intValue6 & 4294967295L) + longValue)) & 4294967295L)
                >= longValue) {
              product -= index4 & 4294967295L;
              longValue6 = (intValue6 & 4294967295L) << 32 | longValue5;
              if (this.matchesLong(product, longValue6)) {
                count3--;
              }
            }
          }
        }

        curve25519Point2.ints[intIndex2 + curve25519Point2.count] = 0;
        if (this.createInt(
                    curve25519Point2.ints,
                    intValues,
                    count3,
                    length,
                    intIndex2 + curve25519Point2.count)
                + Integer.MIN_VALUE
            > sum) {
          this.createInt(intValues, curve25519Point2.ints, intIndex2 + 1 + curve25519Point2.count);
          count3--;
        }

        ints4[intIndex2] = count3;
      }
    }

    int intValue7 = 0;
    int longValue7;
    int sum2 =
        (longValue7 = curve25519Point2.ints[index5 - 1 + curve25519Point2.count])
            + Integer.MIN_VALUE;
    int intValue8 = curve25519Point2.ints[index5 + curve25519Point2.count];
    int count4;
    int intValue9;
    if (longValue7 == intValue3) {
      count4 = -1;
      intValue7 = (intValue9 = longValue7 + intValue8) + Integer.MIN_VALUE < sum2 ? 1 : 0;
    } else {
      long longValue8;
      if ((longValue8 = (long) longValue7 << 32 | intValue8 & 4294967295L) >= 0L) {
        count4 = (int) (longValue8 / longValue);
        intValue9 = (int) (longValue8 - count4 * longValue);
      } else {
        long longValue9;
        count4 = (int) (longValue9 = createLong(longValue8, intValue3));
        intValue9 = (int) (longValue9 >>> 32);
      }
    }

    if (count4 != 0) {
      if (intValue7 == 0) {
        long longValue10 = curve25519Point2.ints[index5 + 1 + curve25519Point2.count] & 4294967295L;
        long longValue11 = (intValue9 & 4294967295L) << 32 | longValue10;
        long product2 = (index4 & 4294967295L) * (count4 & 4294967295L);
        if (this.matchesLong(product2, longValue11)) {
          count4--;
          if (((intValue9 = (int) ((intValue9 & 4294967295L) + longValue)) & 4294967295L)
              >= longValue) {
            product2 -= index4 & 4294967295L;
            longValue11 = (intValue9 & 4294967295L) << 32 | longValue10;
            if (this.matchesLong(product2, longValue11)) {
              count4--;
            }
          }
        }
      }

      curve25519Point2.ints[index5 - 1 + curve25519Point2.count] = 0;
      if (this.createInt(
                  curve25519Point2.ints,
                  intValues,
                  count4,
                  length,
                  index5 - 1 + curve25519Point2.count)
              + Integer.MIN_VALUE
          > sum2) {
        this.createInt(intValues, curve25519Point2.ints, index5 - 1 + 1 + curve25519Point2.count);
        count4--;
      }

      ints4[index5 - 1] = count4;
    }

    if (shift > 0) {
      curve25519Point2.onInt(shift);
    }

    curve25519Point2.clearState();
    curve25519Point3.clearState();
    return curve25519Point2;
  }

  private boolean matchesLong(long longValue, long longValue2) {
    return (longValue + Long.MIN_VALUE > longValue2 + Long.MIN_VALUE);
  }

  private static long createLong(long intValue, int intValue2) {
    long longValue;
    if ((longValue = intValue2 & 4294967295L) == 1L) {
      long longValue2 = (int) intValue;
      return 0L | longValue2 & 4294967295L;
    } else {
      long count2 = (intValue >>> 1) / (longValue >>> 1);

      long total;
      for (total = intValue - count2 * longValue; total < 0L; count2--) {
        total += longValue;
      }

      while (total >= longValue) {
        total -= longValue;
        count2++;
      }

      return total << 32 | count2 & 4294967295L;
    }
  }

  public final Curve25519Point appendCurve25519Point(Curve25519Point curve25519Point2) {
    if ((!curve25519Point2.isValid()
                && (curve25519Point2.ints[curve25519Point2.count + curve25519Point2.index - 1] & 1)
                    == 1
            ? 1
            : 0)
        != 0) {
      return this.withCurve25519Point(curve25519Point2);
    } else {
      int intValue = curve25519Point2.getInt();
      Curve25519Point curve25519Point3;
      (curve25519Point3 = new Curve25519Point(curve25519Point2)).onInt(intValue);
      if (curve25519Point3.isActive()) {
        return this.appendInt(intValue);
      } else {
        Curve25519Point curve25519Point4 = this.withCurve25519Point(curve25519Point3);
        Curve25519Point curve25519Point5 = this.appendInt(intValue);
        Curve25519Point curve25519Point6 =
            createCurve25519Point(
                new Curve25519Point(1), new Curve25519Point(curve25519Point3), intValue);
        Curve25519Point curve25519Point7 = curve25519Point3.appendInt(intValue);
        Curve25519Point curve25519Point8 = new Curve25519Point();
        Curve25519Point curve25519Point9 = new Curve25519Point();
        Curve25519Point curve25519Point10 = new Curve25519Point();
        curve25519Point4.updateInt(intValue);
        curve25519Point4.applyCurve25519Point(curve25519Point6, curve25519Point10);
        curve25519Point5.applyCurve25519Point(curve25519Point3, curve25519Point8);
        curve25519Point8.applyCurve25519Point(curve25519Point7, curve25519Point9);
        curve25519Point10.setCurve25519Point(curve25519Point9);
        return curve25519Point10.append(curve25519Point2, curve25519Point8);
      }
    }
  }

  private Curve25519Point appendInt(int shift) {
    if (shift > 64) {
      return this.withInt(shift);
    } else {
      int intValue = getInt(this.ints[this.count + this.index - 1]);
      if (shift < 33) {
        intValue = shift == 32 ? intValue : intValue & (1 << shift) - 1;
        return new Curve25519Point(intValue);
      } else {
        long longValue = this.ints[this.count + this.index - 1] & 4294967295L;
        if (this.index > 1) {
          longValue |= (long) this.ints[this.count + this.index - 2] << 32;
        }

        long intValue2;
        intValue2 = (intValue2 = intValue & 4294967295L) * (2L - longValue * intValue2);
        intValue2 = shift == 64 ? intValue2 : intValue2 & (1L << shift) - 1L;
        Curve25519Point curve25519Point2;
        (curve25519Point2 = new Curve25519Point(new int[2])).ints[0] = (int) (intValue2 >>> 32);
        curve25519Point2.ints[1] = (int) intValue2;
        curve25519Point2.index = 2;
        curve25519Point2.clearState();
        return curve25519Point2;
      }
    }
  }

  public static int getInt(int intValue) {
    int intValue2;
    int intValue3;
    int intValue4;
    return (intValue4 =
            (intValue3 =
                    (intValue2 = intValue * (2 - intValue * intValue)) * (2 - intValue * intValue2))
                * (2 - intValue * intValue3))
        * (2 - intValue * intValue4);
  }

  private Curve25519Point withCurve25519Point(Curve25519Point curve25519Point2) {
    curve25519Point2 = new Curve25519Point(curve25519Point2);
    Curve25519Point curve25519Point3 = new Curve25519Point(this);
    Curve25519Point curve25519Point4 = new Curve25519Point(curve25519Point2);
    Curve25519ExtendedPoint curve25519ExtendedPoint = new Curve25519ExtendedPoint((byte) 0);
    Curve25519ExtendedPoint curve25519ExtendedPoint2 = new Curve25519ExtendedPoint();
    int total = 0;
    if (curve25519Point3.isReady()) {
      int intValue = curve25519Point3.getInt();
      curve25519Point3.onInt(intValue);
      curve25519ExtendedPoint2.updateInt(intValue);
      total = intValue;
    }

    while (!curve25519Point3.isActive()) {
      if (curve25519Point3.getInt(curve25519Point4) < 0) {
        Curve25519Point curve25519Point5 = curve25519Point3;
        curve25519Point3 = curve25519Point4;
        curve25519Point4 = curve25519Point5;
        Curve25519ExtendedPoint curve25519ExtendedPoint3 = curve25519ExtendedPoint2;
        curve25519ExtendedPoint2 = curve25519ExtendedPoint;
        curve25519ExtendedPoint = curve25519ExtendedPoint3;
      }

      if (((curve25519Point3.ints[curve25519Point3.count + curve25519Point3.index - 1]
                  ^ curve25519Point4.ints[curve25519Point4.count + curve25519Point4.index - 1])
              & 3)
          == 0) {
        curve25519Point3.findInt(curve25519Point4);
        curve25519ExtendedPoint.applyCurve25519Extended(curve25519ExtendedPoint2);
      } else {
        curve25519Point3.setCurve25519Point(curve25519Point4);
        curve25519ExtendedPoint.setCurve25519Extended(curve25519ExtendedPoint2);
      }

      int intValue2 = curve25519Point3.getInt();
      curve25519Point3.onInt(intValue2);
      curve25519ExtendedPoint2.updateInt(intValue2);
      total += intValue2;
    }

    while (curve25519ExtendedPoint.index < 0) {
      curve25519ExtendedPoint.applyCurve25519Point(curve25519Point2);
    }

    return createCurve25519Point(curve25519ExtendedPoint, curve25519Point2, total);
  }

  private static Curve25519Point createCurve25519Point(
      Curve25519Point curve25519Point2, Curve25519Point curve25519Point3, int intValue) {
    Curve25519Point curve25519Point4 = new Curve25519Point();
    int intValue2 =
        -getInt(curve25519Point3.ints[curve25519Point3.count + curve25519Point3.index - 1]);
    int shift = 0;

    for (int index2 = intValue >> 5; shift < index2; shift++) {
      int product =
          intValue2 * curve25519Point2.ints[curve25519Point2.count + curve25519Point2.index - 1];
      curve25519Point3.applyInt(product, curve25519Point4);
      curve25519Point2.setCurve25519Point(curve25519Point4);
      curve25519Point2.index--;
    }

    if ((shift = intValue & 31) != 0) {
      int intValue3 =
          intValue2 * curve25519Point2.ints[curve25519Point2.count + curve25519Point2.index - 1]
              & (1 << shift) - 1;
      curve25519Point3.applyInt(intValue3, curve25519Point4);
      curve25519Point2.setCurve25519Point(curve25519Point4);
      curve25519Point2.onInt(shift);
    }

    while (curve25519Point2.getInt(curve25519Point3) >= 0) {
      curve25519Point2.findInt(curve25519Point3);
    }

    return curve25519Point2;
  }

  private Curve25519Point withInt(int intValue) {
    Curve25519Point curve25519Point2;
    (curve25519Point2 = new Curve25519Point(1)).updateInt(intValue);
    Curve25519Point curve25519Point3 = new Curve25519Point(curve25519Point2);
    Curve25519Point curve25519Point4 = new Curve25519Point(this);
    Curve25519Point curve25519Point5 = new Curve25519Point();
    curve25519Point2 = curve25519Point2.append(curve25519Point4, curve25519Point5);
    Curve25519Point curve25519Point6 = new Curve25519Point(curve25519Point5);
    Curve25519Point curve25519Point7 = new Curve25519Point(1);
    Curve25519Point curve25519Point8 = new Curve25519Point();

    while (!curve25519Point2.isActive()) {
      curve25519Point4 = curve25519Point4.append(curve25519Point2, curve25519Point5);
      if (curve25519Point5.index == 1) {
        curve25519Point6.applyInt(curve25519Point5.ints[curve25519Point5.count], curve25519Point8);
      } else {
        curve25519Point5.applyCurve25519Point(curve25519Point6, curve25519Point8);
      }

      curve25519Point7.setCurve25519Point(curve25519Point8);
      if (curve25519Point4.isActive()) {
        return curve25519Point7;
      }

      curve25519Point2 = curve25519Point2.append(curve25519Point4, curve25519Point8);
      if (curve25519Point8.index == 1) {
        curve25519Point7.applyInt(curve25519Point8.ints[curve25519Point8.count], curve25519Point5);
      } else {
        curve25519Point8.applyCurve25519Point(curve25519Point7, curve25519Point5);
      }
      curve25519Point6.setCurve25519Point(curve25519Point5);
    }

    curve25519Point3.findInt(curve25519Point6);
    return curve25519Point3;
  }
}
