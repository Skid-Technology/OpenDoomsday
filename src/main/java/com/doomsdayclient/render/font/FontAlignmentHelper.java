package com.doomsdayclient.render.font;

import com.doomsdayclient.lifecycle.ClientOptionsSnapshot;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class FontAlignmentHelper {
  public static void applyByteArray(byte[] bytes, int intValue, int intValue2) {
    int count;
    int count2 = count = intValue2 * 6 + 1;
    int sum = intValue2 * 6 + 1;
    int byteValueIndex = intValue2 * 6 + 1;
    int byteIndex = intValue2;
    int intValue3 = intValue2;
    sum -= intValue2 << 1;
    byteValueIndex -= intValue2 << 1;
    byte[] byteValues = new byte[count * count2];
    byte[] byteValues2 = new byte[count * count2];

    for (int index = intValue2; index < intValue3 + byteValueIndex && index < count2; index++) {
      for (int index2 = byteIndex; index2 < byteIndex + sum && index2 < count; index2++) {
        int byteValueIndex2 = index * count + index2;
        byteValues2[byteValueIndex2] = -1;
      }
    }

    applyByteArray(byteValues, byteValues2, count, count2, intValue2);
    int sum2 = byteIndex + (intValue2 << 1);
    int sum3 = intValue3 + (intValue2 << 1);
    int count3 = 0;

    for (int index3 = 0; count3 <= sum2; index3++) {
      count2 = 0;

      for (int index4 = 0; count2 <= sum3; index4++) {
        byteValueIndex = count3 * count + count2;
        byteIndex = index3 * intValue + index4;
        bytes[byteIndex] = byteValues[byteValueIndex];
        count2++;
      }

      count3++;
    }

    UnsafeMemory.setByteArray(byteValues2);
    UnsafeMemory.setByteArray(byteValues);
  }

  public static void applyByteArray(byte[] bytes, int intValue, int total, int intValue2) {
    int intValue3;
    int count = intValue3 = total + (total << 1);
    byte[] byteValues = new byte[intValue3 * count];
    byte[] byteValues2;
    byte[] bytes2 = byteValues2 = new byte[intValue3 * count];
    applyByteArray(bytes2, intValue3, total, total, total);
    applyByteArray(byteValues, byteValues2, intValue3, count, intValue2);
    intValue2 = total + total / 2;
    total += total / 2;
    count = 0;

    for (int index = 0; count <= intValue2; index++) {
      int count2 = 0;

      for (int index2 = 0; count2 <= total; index2++) {
        int byteValueIndex = count * intValue3 + count2;
        int byteIndex = index * intValue + index2;
        bytes[byteIndex] = byteValues[byteValueIndex];
        count2++;
      }

      count++;
    }

    UnsafeMemory.setByteArray(byteValues2);
    UnsafeMemory.setByteArray(byteValues);
  }

  private static double[] getDoubleArray(int count) {
    int count2;
    double[] doubleArray = new double[count2 = (count << 1) + 1];
    double quotient = count / 3.0;
    double total = 0.0;

    for (int index = -count; index <= count; index++) {
      double doubleValue = MathHelper.getDouble11(-(index * index) / (quotient * 2.0 * quotient));
      doubleArray[index + count] = doubleValue;
      total += doubleValue;
    }

    for (int doubleValueIndex = 0; doubleValueIndex < count2; doubleValueIndex++) {
      doubleArray[doubleValueIndex] /= total;
    }

    return doubleArray;
  }

  private static void applyByteArray(
      byte[] bytes, byte[] bytes2, int count, int count2, int count3) {
    double[] doubleArray = getDoubleArray(count3);
    byte[] byteValues = new byte[bytes2.length];

    for (int index = 0; index < count2; index++) {
      for (int index2 = 0; index2 < count; index2++) {
        double total = 0.0;

        for (int index3 = -count3; index3 <= count3; index3++) {
          int byteIndex;
          if ((byteIndex = index2 + index3) < 0) {
            byteIndex = -byteIndex;
          }

          if (byteIndex >= count) {
            byteIndex = count - 1 - (byteIndex - count);
          }

          byteIndex = index * count + byteIndex;
          double doubleValue = doubleArray[index3 + count3];
          total += (bytes2[byteIndex] & 255) * doubleValue;
        }

        int byteValueIndex = index * count + index2;
        byteValues[byteValueIndex] =
            (byte) MathHelper.createInt(255, MathHelper.computeInt(0, (int) total));
      }
    }

    for (int index4 = 0; index4 < count2; index4++) {
      for (int index5 = 0; index5 < count; index5++) {
        double total2 = 0.0;

        for (int index6 = -count3; index6 <= count3; index6++) {
          int byteValueIndex2;
          if ((byteValueIndex2 = index4 + index6) < 0) {
            byteValueIndex2 = -byteValueIndex2;
          }

          if (byteValueIndex2 >= count2) {
            byteValueIndex2 = count2 - 1 - (byteValueIndex2 - count2);
          }

          byteValueIndex2 = byteValueIndex2 * count + index5;
          double doubleValue2 = doubleArray[index6 + count3];
          total2 += (byteValues[byteValueIndex2] & 255) * doubleValue2;
        }

        int byteIndex2 = index4 * count + index5;
        bytes[byteIndex2] =
            (byte) MathHelper.createInt(255, MathHelper.computeInt(0, (int) total2));
      }
    }

    UnsafeMemory.setByteArray(byteValues);
    UnsafeMemory.setDoubleArray(doubleArray);
  }

  public static void updateByteArray(byte[] bytes, int intValue, int total, int intValue2) {
    int count = total + 1;
    int count2 = total + 1;
    total += -1;
    float floatValue;
    float sum = (floatValue = total / 2.0F) + 1.0F;
    float sum2 = floatValue + 1.0F;
    float difference = floatValue - intValue2;

    for (int index = 1; index < count2; index++) {
      int product = index * intValue;

      for (int index2 = 1; index2 < count; index2++) {
        double difference2 = sum - index2;
        double difference3 = sum2 - index;
        double doubleValue;
        if (!((doubleValue =
                    MathHelper.getDouble7(difference2 * difference2 + difference3 * difference3))
                + 1.0
            < difference)) {
          float floatValue2;
          if (floatValue == difference) {
            floatValue2 = MathHelper.parseFloat((float) (floatValue - doubleValue));
            floatValue2 = 1.0F - getFloat(floatValue2);
          } else {
            floatValue2 = (float) (doubleValue - floatValue);
            float floatValue3 = (float) (difference - doubleValue);
            if (floatValue2 >= 1.0F || difference - doubleValue >= 1.0) {
              floatValue2 = 0.0F;
            } else if (floatValue2 < 1.0F && floatValue2 > 0.0F) {
              floatValue2 = 1.0F - floatValue2;
            } else if (floatValue3 < 1.0F && difference - doubleValue > 0.0) {
              floatValue2 = 1.0F - floatValue3;
            } else {
              floatValue2 = 1.0F;
            }
          }

          bytes[product + index2] = (byte) (255.0F * floatValue2);
        }
      }
    }
  }

  public static void applyByteArray(
      byte[] bytes, int intValue, int total, int intValue2, int total2, int total3) {
    total2 += -90;
    total3 += -90;
    int count = total + 1;
    int count2 = total + 1;
    total += -1;
    float floatValue;
    float sum = (floatValue = total / 2.0F) + 1.0F;
    float sum2 = floatValue + 1.0F;
    float difference = floatValue - intValue2;

    for (int index = 1; index < count2; index++) {
      int product = index * intValue;

      for (int index2 = 1; index2 < count; index2++) {
        double difference2 = sum - index2;
        double difference3 = sum2 - index;
        double doubleValue;
        if (!((doubleValue =
                    MathHelper.getDouble7(difference2 * difference2 + difference3 * difference3))
                + 1.0
            < difference)) {
          float floatValue2 = index2;
          float floatValue3 = index;
          float floatValue4 = total2;
          float floatValue5 = total3;
          float difference4 = floatValue2 - sum;
          difference4 =
              ((float)
                          MathHelper.lookupDouble(
                              MathHelper.findDouble(floatValue3 - sum2, difference4))
                      + 360.0F)
                  % 360.0F;
          floatValue4 = (floatValue4 + 360.0F) % 360.0F;
          float remainder = (floatValue5 + 360.0F) % 360.0F;
          if ((floatValue4 < remainder
                  ? (difference4 >= floatValue4 && difference4 <= remainder ? 1 : 0)
                  : (!(difference4 >= floatValue4) && !(difference4 <= remainder) ? 0 : 1))
              != 0) {
            if (floatValue == difference) {
              difference4 = MathHelper.parseFloat((float) (floatValue - doubleValue));
              difference4 = 1.0F - getFloat(difference4);
            } else {
              difference4 = (float) (doubleValue - floatValue);
              floatValue3 = (float) (difference - doubleValue);
              if (difference4 >= 1.0F || difference - doubleValue >= 1.0) {
                difference4 = 0.0F;
              } else if (difference4 < 1.0F && difference4 > 0.0F) {
                difference4 = 1.0F - difference4;
              } else if (floatValue3 < 1.0F && difference - doubleValue > 0.0) {
                difference4 = 1.0F - floatValue3;
              } else {
                difference4 = 1.0F;
              }
            }

            bytes[product + index2] = (byte) (255.0F * difference4);
          }
        }
      }
    }
  }

  private static float getFloat(float floatValue) {
    return MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, floatValue));
  }

  public static void applyByteArray(
      byte[] bytes, int intValue, int intValue2, int intValue3, int total) {
    int intValue4 = intValue2;
    int count = intValue2 + total;
    int count2 = intValue3;
    int sum = intValue3 + total;
    total += -1;
    float quotient = total / 2.0F;
    float sum2 = intValue2 + quotient;

    for (float index = intValue3 + quotient; count2 < sum; count2++) {
      int product = count2 * intValue;

      for (int index2 = intValue4; index2 < count; index2++) {
        float difference = index2 - sum2;
        float difference2 = count2 - index;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference2 * difference2))
            <= quotient) {
          bytes[product + index2] = -1;
        } else if (doubleValue <= quotient + 1.0F) {
          difference = 1.0F - (float) (doubleValue - quotient);
          bytes[product + index2] = (byte) (255.0F * difference);
        }
      }
    }
  }

  public static float createFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    floatValue -= floatValue3;
    floatValue2 -= floatValue4;
    return floatValue * floatValue / (floatValue5 * floatValue5)
        + floatValue2 * floatValue2 / (floatValue6 * floatValue6);
  }

  public static long[] createLongArray(
      ClientOptionsSnapshot clientOptionsSnapshot,
      double doubleValue,
      ClientOptionsSnapshot clientOptionsSnapshot2,
      double doubleValue2,
      ClientOptionsSnapshot clientOptionsSnapshot3) {
    if (doubleValue < 0.0) {
      doubleValue = 1.0;
    }

    if (doubleValue2 < 0.0) {
      doubleValue2 = 1.0;
    }

    int count;
    long[] longArray =
        new long
            [count =
                ((int) ((Math.PI * 2) * MathHelper.getDouble(doubleValue2, doubleValue)) << 2) + 1];
    double doubleValue3;
    float floatValue = (float) MathHelper.getDouble14(doubleValue3 = 6.2831852 / count);
    float floatValue2 = (float) MathHelper.getDouble13(doubleValue3);
    float floatValue3 = 0.0F;
    float floatValue4 = 1.0F;

    for (int longValueIndex = 0; longValueIndex < count; longValueIndex++) {
      long longValue =
          (long) Float.floatToIntBits(floatValue3) << 32
              | Float.floatToIntBits(floatValue4) & 4294967295L;
      longArray[longValueIndex] = longValue;
      float floatValue5 = floatValue3;
      floatValue3 = floatValue * floatValue3 - floatValue2 * floatValue4;
      floatValue4 = floatValue2 * floatValue5 + floatValue * floatValue4;
    }

    return longArray;
  }

  public static double createDouble(
      long[] longArray,
      double floatValue,
      double floatValue2,
      double doubleValue,
      double doubleValue2,
      float floatValue3,
      float floatValue4) {
    floatValue -= doubleValue;
    floatValue2 -= doubleValue2;
    float floatValue5 = (float) floatValue;
    float floatValue6 = (float) floatValue2;
    if (longArray == null) {
      double doubleValue3 = floatValue3;
      double doubleValue4 = floatValue4;
      longArray = createLongArray(null, doubleValue3, null, doubleValue4, null);
    }

    int count = longArray.length;
    float positiveInfinity = Float.POSITIVE_INFINITY;

    for (int longIndex = 0; longIndex < count; longIndex++) {
      float product = Float.intBitsToFloat((int) (longArray[longIndex] >>> 32)) * floatValue3;
      float product2 = Float.intBitsToFloat((int) longArray[longIndex]) * floatValue4;
      product = floatValue5 - product;
      float difference = floatValue6 - product2;
      if ((product = product * product + difference * difference) < positiveInfinity) {
        positiveInfinity = product;
      }
    }

    return MathHelper.getDouble7(positiveInfinity);
  }
}
