package com.doomsdayclient.util.math;

import com.doomsdayclient.exception.ClientArithmeticException;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class MathHelper {
  public static final double X = Math.PI;
  public static final double Y = 2.7182799211104123;
  public static final int INDEX = 750;
  public static final int COUNT = 1500;
  public static final int SIZE = 1024;
  public static final int LENGTH = 1025;
  private static final ProtectedString PROTECTED_STRING = StringTable.STR_DIVISION_BY_ZERO;
  private static final ProtectedString PROTECTED_STRING2 = StringTable.STR_OVERFLOW;
  private static final long ADDRESS = 1073741824L;
  private static final long HANDLE = -5368709120L;
  private static final int CAPACITY = Integer.MAX_VALUE;
  private static final long TIMESTAMP = 9223372032559808511L;
  private static final long START_TIME = 9218868437227405312L;
  private static final long LAST_TIME = 4503595332403199L;
  private static final long DURATION = 4503599627370496L;
  private static final double Z = 4.5035996E15F;
  private static final double MIN_X = 0.3333333333333333;
  private static final double MIN_Y = 0.19999988079071046;
  private static final double MIN_Z = 0.1428570236478533;
  private static final double MAX_X = 0.1111111111111111;
  private static final double MAX_Y = 0.09090909090909091;
  private static final double MAX_Z = 0.07692307692307693;
  private static final double MOTION_X = 0.06666666666666667;
  private static final double MOTION_Y = 0.058823529411764705;
  private static final double MOTION_Z = 0.75;
  private static final double SPEED = 0.9375;
  private static final double RANGE = 0.9285714285714286;
  private static final double DISTANCE = 0.9166666666666666;
  private static final double SCALE = 0.8999995231628418;
  private static final double FACTOR = 0.875;
  private static final double VALUE = 0.8333328564961752;
  private static final double STEP = 0.5;
  private static final double OFFSET = 0.25;
  private static final ProbeUtil PROBE_UTIL = new ProbeUtil();

  private MathHelper() {}

  private static double getDouble(double doubleValue) {
    return doubleValue > -Double.MIN_NORMAL && doubleValue < Double.MIN_NORMAL
        ? doubleValue
        : Double.longBitsToDouble(Double.doubleToRawLongBits(doubleValue) & -1073741824L);
  }

  public static double findDouble(double doubleValue) {
    if (doubleValue < 0.0) {
      return -1.0;
    } else {
      return doubleValue > 0.0 ? 1.0 : doubleValue;
    }
  }

  public static float getFloat(float floatValue) {
    if (floatValue < 0.0F) {
      return -1.0F;
    } else {
      return floatValue > 0.0F ? 1.0F : floatValue;
    }
  }

  public static double fromDouble(double doubleValue) {
    return computeDouble(doubleValue, Double.POSITIVE_INFINITY);
  }

  public static float findFloat(float floatValue) {
    return createFloat(floatValue, Double.POSITIVE_INFINITY);
  }

  public static double parseDouble(double doubleValue) {
    return computeDouble(doubleValue, Double.NEGATIVE_INFINITY);
  }

  public static float fromFloat(float floatValue) {
    return createFloat(floatValue, Double.NEGATIVE_INFINITY);
  }

  public static double createDouble(double doubleValue, int intValue) {
    long longValue = intValue;
    return createDouble(doubleValue, longValue);
  }

  public static double createDouble(double doubleValue, double doubleValue2) {
    return Math.pow(doubleValue, doubleValue2);
  }

  public static double createDouble(double doubleValue, long longValue) {
    if (longValue == 0L) {
      return 1.0;
    } else {
      return longValue > 0L
          ? DoublePair.getDouble(
              DoublePair.createDoublePair(new DoublePair(doubleValue), longValue))
          : DoublePair.getDouble(
              DoublePair.createDoublePair(new DoublePair(doubleValue).append(), -longValue));
    }
  }

  public static double createDouble(double doubleValue) {
    if (!Double.isInfinite(doubleValue) && doubleValue != 0.0) {
      double doubleValue2 = getDouble(doubleValue);
      double doubleValue3;
      double doubleValue4;
      if ((doubleValue4 =
              (doubleValue3 = doubleValue - doubleValue2) * 1.997844754509471E-9
                  + doubleValue3 * 0.01745329F
                  + doubleValue2 * 1.997844754509471E-9
                  + doubleValue2 * 0.01745329F)
          == 0.0) {
        doubleValue4 *= doubleValue;
      }

      return doubleValue4;
    } else {
      return doubleValue;
    }
  }

  public static double lookupDouble(double doubleValue) {
    if (!Double.isInfinite(doubleValue) && doubleValue != 0.0) {
      double doubleValue2 = getDouble(doubleValue);
      double doubleValue3;
      return (doubleValue3 = doubleValue - doubleValue2) * 3.145894820876798E-6
          + doubleValue3 * 180.0F / (float) Math.PI
          + doubleValue2 * 3.145894820876798E-6
          + doubleValue2 * 180.0F / (float) Math.PI;
    } else {
      return doubleValue;
    }
  }

  public static int getInt(int intValue) {
    int intValue2 = intValue >>> 31;
    return (intValue ^ ~intValue2 + 1) + intValue2;
  }

  public static long getLong(long longValue) {
    long longValue2 = longValue >>> 63;
    return (longValue ^ ~longValue2 + 1L) + longValue2;
  }

  public static float parseFloat(float floatValue) {
    return Float.intBitsToFloat(2147483647 & Float.floatToRawIntBits(floatValue));
  }

  public static double getDouble2(double doubleValue) {
    return Double.longBitsToDouble(Long.MAX_VALUE & Double.doubleToRawLongBits(doubleValue));
  }

  public static double getDouble3(double doubleValue) {
    return Double.isInfinite(doubleValue)
        ? Double.POSITIVE_INFINITY
        : getDouble2(
            doubleValue - Double.longBitsToDouble(Double.doubleToRawLongBits(doubleValue) ^ 1L));
  }

  public static float createFloat(float floatValue) {
    return Float.isInfinite(floatValue)
        ? Float.POSITIVE_INFINITY
        : parseFloat(floatValue - Float.intBitsToFloat(Float.floatToIntBits(floatValue) ^ 1));
  }

  public static double computeDouble(double doubleValue, int intValue) {
    if (intValue > -1023 && intValue < 1024) {
      return doubleValue * Double.longBitsToDouble((long) (intValue + 1023) << 52);
    } else if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue) || doubleValue == 0.0) {
      return doubleValue;
    } else if (intValue < -2098) {
      return doubleValue > 0.0 ? 0.0 : -0.0;
    } else if (intValue <= 2097) {
      long longValue;
      long longValue2 = (longValue = Double.doubleToRawLongBits(doubleValue)) & Long.MIN_VALUE;
      int intValue2 = (int) (longValue >>> 52) & 2047;
      long count = longValue & 4503599627370495L;
      int total = intValue2 + intValue;
      if (intValue < 0) {
        if (total > 0) {
          return Double.longBitsToDouble(longValue2 | (long) total << 52 | count);
        } else if (total > -53) {
          long longValue3;
          long longValue4 = (longValue3 = count | 4503599627370496L) & 1L << -total;
          count = longValue3 >>> 1 - total;
          if (longValue4 != 0L) {
            count++;
          }

          return Double.longBitsToDouble(longValue2 | count);
        } else {
          return longValue2 == 0L ? 0.0 : -0.0;
        }
      } else if (intValue2 == 0) {
        while (count >>> 52 != 1L) {
          count <<= 1;
          total += -1;
        }

        total++;
        count &= 4503599627370495L;
        if (total < 2047) {
          return Double.longBitsToDouble(longValue2 | (long) total << 52 | count);
        } else {
          return longValue2 == 0L ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
      } else if (total < 2047) {
        return Double.longBitsToDouble(longValue2 | (long) total << 52 | count);
      } else {
        return longValue2 == 0L ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
      }
    } else {
      return doubleValue > 0.0 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
    }
  }

  public static float createFloat(float floatValue, int intValue) {
    if (intValue > -127 && intValue < 128) {
      return floatValue * Float.intBitsToFloat(intValue + 127 << 23);
    } else if (Float.isNaN(floatValue) || Float.isInfinite(floatValue) || floatValue == 0.0F) {
      return floatValue;
    } else if (intValue < -277) {
      return floatValue > 0.0F ? 0.0F : -0.0F;
    } else if (intValue <= 276) {
      int intValue2;
      int intValue3 = (intValue2 = Float.floatToIntBits(floatValue)) & -2147483648;
      int intValue4 = intValue2 >>> 23 & 0xFF;
      int intValue5 = intValue2 & 8388607;
      int total = intValue4 + intValue;
      if (intValue < 0) {
        if (total > 0) {
          return Float.intBitsToFloat(intValue3 | total << 23 | intValue5);
        } else if (total > -24) {
          int intValue6;
          intValue = (intValue6 = intValue5 | 8388608) & 1 << -total;
          int count = intValue6 >>> 1 - total;
          if (intValue != 0) {
            count++;
          }

          return Float.intBitsToFloat(intValue3 | count);
        } else {
          return intValue3 == 0 ? 0.0F : -0.0F;
        }
      } else if (intValue4 == 0) {
        while (intValue5 >>> 23 != 1) {
          intValue5 <<= 1;
          total += -1;
        }

        total++;
        int intValue7 = intValue5 & 8388607;
        if (total < 255) {
          return Float.intBitsToFloat(intValue3 | total << 23 | intValue7);
        } else {
          return intValue3 == 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
      } else if (total < 255) {
        return Float.intBitsToFloat(intValue3 | total << 23 | intValue5);
      } else {
        return intValue3 == 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
      }
    } else {
      return floatValue > 0.0F ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
    }
  }

  public static double computeDouble(double doubleValue, double doubleValue2) {
    if (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2)) {
      return Double.NaN;
    } else if (doubleValue == doubleValue2) {
      return doubleValue2;
    } else if (Double.isInfinite(doubleValue)) {
      return doubleValue < 0.0 ? -Double.MAX_VALUE : Double.MAX_VALUE;
    } else if (doubleValue != 0.0) {
      long longValue;
      long longValue2 = (longValue = Double.doubleToRawLongBits(doubleValue)) & Long.MIN_VALUE;
      return ((doubleValue2 < doubleValue ? 1 : 0) ^ (longValue2 == 0L ? 1 : 0)) != 0
          ? Double.longBitsToDouble(longValue2 | (longValue & Long.MAX_VALUE) + 1L)
          : Double.longBitsToDouble(longValue2 | (longValue & Long.MAX_VALUE) - 1L);
    } else {
      return doubleValue2 < 0.0 ? -Double.MIN_VALUE : Double.MIN_VALUE;
    }
  }

  public static float createFloat(float floatValue, double floatValue2) {
    if (!Double.isNaN(floatValue) && !Double.isNaN(floatValue2)) {
      if (floatValue == floatValue2) {
        return (float) floatValue2;
      } else if (Float.isInfinite(floatValue)) {
        return floatValue < 0.0F ? -Float.MAX_VALUE : Float.MAX_VALUE;
      } else if (floatValue != 0.0F) {
        int intValue;
        int intValue2 = (intValue = Float.floatToIntBits(floatValue)) & -2147483648;
        return ((floatValue2 < floatValue ? 1 : 0) ^ (intValue2 == 0 ? 1 : 0)) != 0
            ? Float.intBitsToFloat(intValue2 | (intValue & 2147483647) + 1)
            : Float.intBitsToFloat(intValue2 | (intValue & 2147483647) - 1);
      } else {
        return floatValue2 < 0.0 ? -Float.MIN_VALUE : Float.MIN_VALUE;
      }
    } else {
      return Float.NaN;
    }
  }

  public static double getDouble4(double longValue) {
    if (Double.isNaN(longValue)) {
      return longValue;
    } else if (!(longValue >= 4.5035996E15F) && !(longValue <= -4.5035996E15F)) {
      long count = (long) longValue;
      if (longValue < 0.0 && count != longValue) {
        count--;
      }

      return count == 0L ? longValue * count : count;
    } else {
      return longValue;
    }
  }

  public static double getDouble5(double doubleValue) {
    if (Double.isNaN(doubleValue)) {
      return doubleValue;
    } else {
      double count;
      if ((count = getDouble4(doubleValue)) == doubleValue) {
        return count;
      } else {
        return ++count == 0.0 ? doubleValue * count : count;
      }
    }
  }

  public static double getDouble6(double doubleValue) {
    double longValue = getDouble4(doubleValue);
    double doubleValue2;
    if ((doubleValue2 = doubleValue - longValue) > 0.5) {
      return longValue == -1.0 ? -0.0 : longValue + 1.0;
    } else if (doubleValue2 < 0.5) {
      return longValue;
    } else {
      return ((long) longValue & 1L) == 0L ? longValue : longValue + 1.0;
    }
  }

  public static long getLong(double longValue) {
    long longValue2;
    int shift = (int) ((longValue2 = Double.doubleToRawLongBits(longValue)) >> 52) & 2047;
    if (((shift = 1074 - shift) & -64) == 0) {
      long longValue3 = 4503599627370496L | longValue2 & 4503599627370495L;
      if (longValue2 < 0L) {
        longValue3 = -longValue3;
      }

      return (longValue3 >> shift) + 1L >> 1;
    } else {
      return (long) longValue;
    }
  }

  public static int getInt(float intValue) {
    int intValue2;
    int shift = (intValue2 = Float.floatToRawIntBits(intValue)) >> 23 & 0xFF;
    if (((shift = 149 - shift) & -32) == 0) {
      int intValue3 = 8388608 | intValue2 & 8388607;
      if (intValue2 < 0) {
        intValue3 = -intValue3;
      }

      return (intValue3 >> shift) + 1 >> 1;
    } else {
      return (int) intValue;
    }
  }

  public static final double getDouble7(double doubleValue) {
    return Math.sqrt(doubleValue);
  }

  public static final double getDouble8(double doubleValue) {
    return Math.atan(doubleValue);
  }

  public static final double findDouble(double doubleValue, double doubleValue2) {
    return Math.atan2(doubleValue, doubleValue2);
  }

  public static final float lookupFloat(float floatValue) {
    return (float) Math.sin(floatValue);
  }

  public static final double getDouble9(double doubleValue) {
    return Math.log(doubleValue);
  }

  public static final float getFloat2(float floatValue) {
    return (float) Math.cos(floatValue);
  }

  public static final float getFloat3(float floatValue) {
    return (float) Math.acos(floatValue);
  }

  public static final double getDouble10(double doubleValue) {
    return Math.acos(doubleValue);
  }

  public static double getDouble11(double doubleValue) {
    return Math.exp(doubleValue);
  }

  public static final float getFloat4(float floatValue) {
    return (float) Math.asin(floatValue);
  }

  public static final double getDouble12(double doubleValue) {
    return Math.asin(doubleValue);
  }

  public static final double getDouble13(double doubleValue) {
    return Math.sin(doubleValue);
  }

  public static final double getDouble14(double doubleValue) {
    return Math.cos(doubleValue);
  }

  public static int createInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public static long createLong(long longValue, long longValue2) {
    return longValue <= longValue2 ? longValue : longValue2;
  }

  public static float createFloat(float floatValue, float floatValue2) {
    if (floatValue > floatValue2) {
      return floatValue2;
    } else if (floatValue < floatValue2) {
      return floatValue;
    } else if (floatValue != floatValue2) {
      return Float.NaN;
    } else {
      return Float.floatToRawIntBits(floatValue) == Integer.MIN_VALUE ? floatValue : floatValue2;
    }
  }

  public static double readDouble(double doubleValue, double doubleValue2) {
    if (doubleValue > doubleValue2) {
      return doubleValue2;
    } else if (doubleValue < doubleValue2) {
      return doubleValue;
    } else if (doubleValue != doubleValue2) {
      return Double.NaN;
    } else {
      return Double.doubleToRawLongBits(doubleValue) == Long.MIN_VALUE ? doubleValue : doubleValue2;
    }
  }

  public static int computeInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue2 : intValue;
  }

  public static long computeLong(long longValue, long longValue2) {
    return longValue <= longValue2 ? longValue2 : longValue;
  }

  public static float computeFloat(float floatValue, float floatValue2) {
    if (floatValue > floatValue2) {
      return floatValue;
    } else if (floatValue < floatValue2) {
      return floatValue2;
    } else if (floatValue != floatValue2) {
      return Float.NaN;
    } else {
      return Float.floatToRawIntBits(floatValue) == Integer.MIN_VALUE ? floatValue2 : floatValue;
    }
  }

  public static double getDouble(double doubleValue, double doubleValue2) {
    if (doubleValue > doubleValue2) {
      return doubleValue;
    } else if (doubleValue < doubleValue2) {
      return doubleValue2;
    } else if (doubleValue != doubleValue2) {
      return Double.NaN;
    } else {
      return Double.doubleToRawLongBits(doubleValue) == Long.MIN_VALUE ? doubleValue2 : doubleValue;
    }
  }

  public static final double getDouble() {
    return PROBE_UTIL.getDouble();
  }

  public static double buildDouble(double doubleValue, double doubleValue2) {
    if (Double.isInfinite(doubleValue) || Double.isInfinite(doubleValue2)) {
      return Double.POSITIVE_INFINITY;
    } else if (!Double.isNaN(doubleValue) && !Double.isNaN(doubleValue2)) {
      int intValue = getInt(doubleValue);
      int intValue2 = getInt(doubleValue2);
      if (intValue > intValue2 + 27) {
        return getDouble2(doubleValue);
      } else if (intValue2 > intValue + 27) {
        return getDouble2(doubleValue2);
      } else {
        intValue = (intValue + intValue2) / 2;
        double doubleValue3 = computeDouble(doubleValue, -intValue);
        double doubleValue4 = computeDouble(doubleValue2, -intValue);
        return computeDouble(
            Math.sqrt(doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4), intValue);
      }
    } else {
      return Double.NaN;
    }
  }

  public static double createDouble2(double doubleValue, double doubleValue2) {
    if (getInt(doubleValue) != 1024 && getInt(doubleValue2) != 1024 && doubleValue2 != 0.0) {
      double doubleValue3;
      double doubleValue4;
      return (doubleValue4 =
                  Double.isInfinite(doubleValue3 = getDouble6(doubleValue / doubleValue2))
                      ? 0.0
                      : doubleValue - doubleValue2 * doubleValue3)
              == 0.0
          ? createDouble3(doubleValue4, doubleValue)
          : doubleValue4;
    } else {
      return Double.isInfinite(doubleValue2) && !Double.isInfinite(doubleValue)
          ? doubleValue
          : Double.NaN;
    }
  }

  public static int getInt(long intValue) {
    if (intValue >= -2147483648L && intValue <= 2147483647L) {
      return (int) intValue;
    } else {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    }
  }

  public static int findInt(int intValue) {
    if (intValue == Integer.MAX_VALUE) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return intValue + 1;
    }
  }

  public static long findLong(long longValue) {
    if (longValue == Long.MAX_VALUE) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return longValue + 1L;
    }
  }

  public static int fromInt(int intValue) {
    if (intValue == Integer.MIN_VALUE) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return intValue - 1;
    }
  }

  public static long fromLong(long longValue) {
    if (longValue == Long.MIN_VALUE) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return longValue - 1L;
    }
  }

  public static int findInt(int intValue, int intValue2) {
    int sum = intValue + intValue2;
    if ((intValue ^ intValue2) >= 0 && (sum ^ intValue2) < 0) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return sum;
    }
  }

  public static long findLong(long longValue, long longValue2) {
    long sum = longValue + longValue2;
    if ((longValue ^ longValue2) >= 0L && (sum ^ longValue2) < 0L) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return sum;
    }
  }

  public static int readInt(int intValue, int intValue2) {
    int difference = intValue - intValue2;
    if ((intValue ^ intValue2) < 0 && (difference ^ intValue2) >= 0) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return difference;
    }
  }

  public static long readLong(long longValue, long longValue2) {
    long difference = longValue - longValue2;
    if ((longValue ^ longValue2) < 0L && (difference ^ longValue2) >= 0L) {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    } else {
      return difference;
    }
  }

  public static int getInt(int intValue, int intValue2) {
    if ((intValue2 <= 0
            || intValue <= Integer.MAX_VALUE / intValue2
                && intValue >= Integer.MIN_VALUE / intValue2)
        && (intValue2 >= -1
            || intValue <= Integer.MIN_VALUE / intValue2
                && intValue >= Integer.MAX_VALUE / intValue2)
        && (intValue2 != -1 || intValue != Integer.MIN_VALUE)) {
      return intValue * intValue2;
    } else {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    }
  }

  public static long getLong(long longValue, long longValue2) {
    if ((longValue2 <= 0L
            || longValue <= Long.MAX_VALUE / longValue2 && longValue >= Long.MIN_VALUE / longValue2)
        && (longValue2 >= -1L
            || longValue <= Long.MIN_VALUE / longValue2 && longValue >= Long.MAX_VALUE / longValue2)
        && (longValue2 != -1L || longValue != Long.MIN_VALUE)) {
      return longValue * longValue2;
    } else {
      throw new ClientArithmeticException(PROTECTED_STRING2);
    }
  }

  public static int buildInt(int intValue, int intValue2) {
    if (intValue2 == 0) {
      throw new ClientArithmeticException(PROTECTED_STRING);
    } else {
      int remainder = intValue % intValue2;
      return (intValue ^ intValue2) < 0 && remainder != 0
          ? intValue / intValue2 - 1
          : intValue / intValue2;
    }
  }

  public static long buildLong(long longValue, long longValue2) {
    if (longValue2 == 0L) {
      throw new ClientArithmeticException(PROTECTED_STRING);
    } else {
      long remainder = longValue % longValue2;
      return (longValue ^ longValue2) < 0L && remainder != 0L
          ? longValue / longValue2 - 1L
          : longValue / longValue2;
    }
  }

  public static int createInt2(int intValue, int intValue2) {
    if (intValue2 == 0) {
      throw new ClientArithmeticException(PROTECTED_STRING);
    } else {
      int remainder = intValue % intValue2;
      return (intValue ^ intValue2) < 0 && remainder != 0 ? intValue2 + remainder : remainder;
    }
  }

  public static long createLong2(long longValue, long longValue2) {
    if (longValue2 == 0L) {
      throw new ClientArithmeticException(PROTECTED_STRING);
    } else {
      long remainder = longValue % longValue2;
      return (longValue ^ longValue2) < 0L && remainder != 0L ? longValue2 + remainder : remainder;
    }
  }

  public static double createDouble3(double doubleValue, double doubleValue2) {
    long longValue = Double.doubleToRawLongBits(doubleValue);
    long longValue2 = Double.doubleToRawLongBits(doubleValue2);
    return (longValue ^ longValue2) >= 0L ? doubleValue : -doubleValue;
  }

  public static float findFloat(float floatValue, float floatValue2) {
    int intValue = Float.floatToRawIntBits(floatValue);
    int intValue2 = Float.floatToRawIntBits(floatValue2);
    return (intValue ^ intValue2) >= 0 ? floatValue : -floatValue;
  }

  public static int getInt(double doubleValue) {
    return (int) (Double.doubleToRawLongBits(doubleValue) >>> 52 & 2047L) - 1023;
  }

  public static int findInt(float floatValue) {
    return (Float.floatToRawIntBits(floatValue) >>> 23 & 0xFF) - 127;
  }
}
