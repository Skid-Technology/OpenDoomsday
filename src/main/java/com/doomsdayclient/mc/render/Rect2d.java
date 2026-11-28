package com.doomsdayclient.mc.render;

import com.doomsdayclient.util.math.MathHelper;

public class Rect2d {
  public double x;
  public double y;

  public Rect2d() {}

  private Rect2d(double x2, double y2) {
    this.x = x2;
    this.y = y2;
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
      Rect2d other = (Rect2d) other2;
      if (this.x != other.x) {
        return false;
      } else {
        return (!(this.y != other.y));
      }
    }
  }

  public static int createInt(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      Rect2d[] rect2ds) {
    double difference = doubleValue4 - doubleValue2;
    double difference2 = doubleValue5 - doubleValue3;
    double doubleValue6;
    if ((doubleValue6 = MathHelper.getDouble7(difference * difference + difference2 * difference2))
        == 0.0) {
      return doubleValue == 0.4 ? -1 : 0;
    } else if (doubleValue6 > doubleValue + 0.4
        || doubleValue6 < MathHelper.getDouble2(doubleValue - 0.4)) {
      return 0;
    } else if (doubleValue6 != doubleValue + 0.4
        && doubleValue6 != MathHelper.getDouble2(doubleValue - 0.4)) {
      double quotient =
          (doubleValue * doubleValue - 0.16000000000000003 + doubleValue6 * doubleValue6)
              / (doubleValue6 * 2.0);
      double doubleValue7 = MathHelper.getDouble7(doubleValue * doubleValue - quotient * quotient);
      double sum = doubleValue2 + difference * quotient / doubleValue6;
      double sum2 = doubleValue3 + difference2 * quotient / doubleValue6;
      double product = -difference2 * (doubleValue7 / doubleValue6);
      double product2 = difference * (doubleValue7 / doubleValue6);
      double x2 = sum + product;
      double y2 = sum2 + product2;
      double x3 = sum - product;
      double y3 = sum2 - product2;
      if (rect2ds != null) {
        if (rect2ds.length > 0) {
          if (rect2ds[0] == null) {
            rect2ds[0] = new Rect2d(x2, y2);
          } else {
            rect2ds[0].x = x2;
            rect2ds[0].y = y2;
          }
        }

        if (rect2ds.length > 1) {
          if (rect2ds[1] == null) {
            rect2ds[1] = new Rect2d(x3, y3);
          } else {
            rect2ds[1].x = x3;
            rect2ds[1].y = y3;
          }
        }
      }

      return 2;
    } else {
      double doubleValue8 =
          doubleValue6 == doubleValue + 0.4
              ? doubleValue / doubleValue6
              : (doubleValue6 + doubleValue - 0.4) / (doubleValue6 * 2.0);
      double x4 = doubleValue2 + difference * doubleValue8;
      double y4 = doubleValue3 + difference2 * doubleValue8;
      if (rect2ds != null && rect2ds.length > 0) {
        if (rect2ds[0] == null) {
          rect2ds[0] = new Rect2d(x4, y4);
        } else {
          rect2ds[0].x = x4;
          rect2ds[0].y = y4;
        }
      }

      return 1;
    }
  }
}
