package com.doomsdayclient.gui.hud;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.util.math.MathHelper;

public final class HudModuleRowEntry {
  public static int createInt(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double quotient2 =
        (MathHelper.getDouble13(longValue * doubleValue2 + quotient * 2.0 * Math.PI) + 1.0) / 2.0;
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int computeInt(
      long longValue,
      int intValue,
      int intValue2,
      double doubleValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (intValue2 - 1) / 2.0;
    double doubleValue2 = MathHelper.getDouble2(intValue - quotient);
    double product = doubleValue2 / quotient * Math.PI;
    double quotient2 = (MathHelper.getDouble13(longValue * doubleValue + product) + 1.0) / 2.0;
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int findInt(
      long longValue,
      int intValue,
      int intValue2,
      double doubleValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (intValue2 - 1) / 2.0;
    double quotient2 = (intValue - quotient) / quotient;
    double quotient3 =
        (MathHelper.getDouble13(
                    longValue * doubleValue + MathHelper.getDouble2(quotient2) * Math.PI * 2.0)
                + 1.0)
            / 2.0;
    return createInt(
        (float) (floatValue3 + quotient3 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt(
      long longValue,
      int intValue,
      double doubleValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double doubleValue2 = intValue % 2 == 0 ? 0.0 : Math.PI;
    double quotient = (MathHelper.getDouble13(longValue * doubleValue + doubleValue2) + 1.0) / 2.0;
    return createInt(
        (float) (floatValue3 + quotient * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int readInt(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double doubleValue3 = MathHelper.getDouble13(longValue * doubleValue2);
    double doubleValue4 = MathHelper.getDouble13(quotient * Math.PI * 4.0);
    double quotient2 = (doubleValue3 * doubleValue4 + 1.0) / 2.0;
    quotient2 = MathHelper.getDouble(0.0, MathHelper.readDouble(1.0, quotient2));
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int getInt(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double remainder = longValue * doubleValue2 % 1.0;
    double doubleValue3;
    doubleValue3 =
        MathHelper.readDouble(
            doubleValue3 = MathHelper.getDouble2((double) doubleValue / intValue - remainder),
            1.0 - doubleValue3);
    double doubleValue4 =
        MathHelper.createDouble(MathHelper.getDouble(0.0, 1.0 - doubleValue3 * 3.0), 2.0);
    return createInt(
        (float) (floatValue3 + doubleValue4 * (floatValue4 - floatValue3)),
        floatValue,
        floatValue2);
  }

  public static int buildInt(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double product = (double) doubleValue / intValue * Math.PI * 2.0;
    double sum = longValue * doubleValue2 * 1.3 + product;
    double sum2 = longValue * doubleValue2 * 0.7 + product * 2.0;
    double sum3 = (MathHelper.getDouble13(sum) + MathHelper.getDouble13(sum2)) / 4.0 + 0.5;
    return createInt(
        (float) (floatValue3 + sum3 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt2(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double doubleValue3 =
        MathHelper.createDouble(
            (MathHelper.getDouble13(longValue * doubleValue2 + quotient * Math.PI * 6.0) + 1.0)
                / 2.0,
            1.5);
    return createInt(
        (float) (floatValue3 + doubleValue3 * (floatValue4 - floatValue3)),
        floatValue,
        floatValue2);
  }

  public static int createInt3(
      long longValue,
      int intValue,
      int intValue2,
      double doubleValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (intValue2 - 1) / 2.0;
    double doubleValue2;
    if (intValue <= quotient) {
      doubleValue2 = intValue / quotient;
    } else {
      doubleValue2 = (intValue2 - 1 - intValue) / quotient;
    }

    double quotient2 =
        (MathHelper.getDouble13(longValue * doubleValue + doubleValue2 * Math.PI * 2.0) + 1.0)
            / 2.0;
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt4(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double product = doubleValue2 * 0.95;
    double doubleValue3 =
        MathHelper.getDouble13(longValue * doubleValue2 + quotient * Math.PI * 2.0);
    double doubleValue4 = MathHelper.getDouble13(longValue * product + quotient * Math.PI * 2.0);
    double quotient2 = (doubleValue3 * doubleValue4 + 1.0) / 2.0;
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt5(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double product = (double) doubleValue / intValue * Math.PI * 4.0;
    double quotient = (MathHelper.getDouble14(longValue * doubleValue2 + product) + 1.0) / 2.0;
    return createInt(
        (float) (floatValue3 + quotient * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt6(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double doubleValue3 =
        MathHelper.getDouble13(longValue * doubleValue2 + quotient * Math.PI * 2.0) >= 0.0
            ? 1.0
            : 0.0;
    return createInt(
        (float) (floatValue3 + doubleValue3 * (floatValue4 - floatValue3)),
        floatValue,
        floatValue2);
  }

  public static int createInt7(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double sum = longValue * doubleValue2 + quotient * Math.PI * 2.0;
    double product =
        2.0 * MathHelper.getDouble2(sum / Math.PI - MathHelper.getDouble4(sum / Math.PI + 0.5));
    product = MathHelper.readDouble(1.0, MathHelper.getDouble(0.0, product));
    return createInt(
        (float) (floatValue3 + product * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  public static int createInt8(
      long longValue,
      int doubleValue,
      int intValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double quotient = (double) doubleValue / intValue;
    double doubleValue3 =
        MathHelper.createDouble(1.0 - MathHelper.getDouble2(quotient - 0.5) * 2.0, 2.0);
    double quotient2 =
        (MathHelper.getDouble13(longValue * doubleValue2 + doubleValue3 * Math.PI * 2.0) + 1.0)
            / 2.0;
    return createInt(
        (float) (floatValue3 + quotient2 * (floatValue4 - floatValue3)), floatValue, floatValue2);
  }

  private static int createInt(float floatValue, float floatValue2, float floatValue3) {
    int selector = (int) (floatValue * 6.0F) % 6;
    floatValue = floatValue * 6.0F - selector;
    float product = floatValue3 * (1.0F - floatValue2);
    float product2 = floatValue3 * (1.0F - floatValue * floatValue2);
    floatValue = floatValue3 * (1.0F - (1.0F - floatValue) * floatValue2);
    float floatValue4;
    switch (selector) {
      case 0:
        floatValue2 = floatValue3;
        floatValue4 = floatValue;
        floatValue = product;
        break;
      case 1:
        floatValue2 = product2;
        floatValue4 = floatValue3;
        floatValue = product;
        break;
      case 2:
        floatValue2 = product;
        floatValue4 = floatValue3;
        break;
      case 3:
        floatValue2 = product;
        floatValue4 = product2;
        floatValue = floatValue3;
        break;
      case 4:
        floatValue2 = floatValue;
        floatValue4 = product;
        floatValue = floatValue3;
        break;
      case 5:
        floatValue2 = floatValue3;
        floatValue4 = product;
        floatValue = product2;
        break;
      default:
        throw new ClientRuntimeException();
    }

    int intValue = getInt((int) (floatValue2 * 255.0F));
    int intValue2 = getInt((int) (floatValue4 * 255.0F));
    int intValue3 = getInt((int) (floatValue * 255.0F));
    return 0xFF000000 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  private static int getInt(int intValue) {
    if (intValue < 0) {
      return 0;
    } else {
      return intValue > 255 ? 255 : intValue;
    }
  }
}
