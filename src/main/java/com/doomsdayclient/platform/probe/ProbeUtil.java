package com.doomsdayclient.platform.probe;

import com.doomsdayclient.util.math.MathHelper;

public class ProbeUtil {
  private long address;
  private static long handle = 8682522807148012L;
  private double x;
  private boolean enabled;

  public ProbeUtil() {
    this(nextSeed() ^ System.nanoTime());
  }

  private static synchronized long nextSeed() {
    handle *= 181783497276652981L;
    return handle;
  }

  public ProbeUtil(long longValue) {
    this.address = (longValue ^ 25214903917L) & 281474976710655L;
  }

  private int getInt(int intValue) {
    long address2 = this.address * 25214903917L + 11L & 281474976710655L;
    this.address = address2;
    return (int) (address2 >>> 48 - intValue);
  }

  public final void setByteArray(byte[] bytes) {
    int offset = 0;
    while (offset < bytes.length) {
      int randomBits = this.getInt(32);
      int chunkSize = Math.min(bytes.length - offset, 4);
      for (int byteIndex = 0; byteIndex < chunkSize; byteIndex++) {
        bytes[offset++] = (byte) randomBits;
        randomBits >>= 8;
      }
    }
  }

  public final int getInt() {
    return this.getInt(32);
  }

  public final int findInt(int longValue) {
    int intValue = this.getInt(31);
    int difference = longValue - 1;
    if ((longValue & difference) == 0) {
      intValue = (int) ((long) longValue * intValue >> 31);
    } else {
      while (intValue - (intValue = intValue % longValue) + difference < 0) {
        intValue = this.getInt(31);
      }
    }

    return intValue;
  }

  public final long getLong() {
    return ((long) this.getInt(32) << 32) + this.getInt(32);
  }

  public final boolean isActive() {
    return (this.getInt(1) != 0);
  }

  public final float getFloat() {
    return this.getInt(24) / 1.6777216E7F;
  }

  public final double getDouble() {
    return (((long) this.getInt(26) << 27) + this.getInt(27)) * 1.110223E-16F;
  }

  public final double readDouble() {
    if (this.enabled) {
      this.enabled = false;
      return this.x;
    } else {
      double doubleValue;
      double doubleValue2;
      double doubleValue3;
      do {
        doubleValue = 2.0 * this.getDouble() - 1.0;
        doubleValue2 = 2.0 * this.getDouble() - 1.0;
      } while ((doubleValue3 = doubleValue * doubleValue + doubleValue2 * doubleValue2) >= 1.0
          || doubleValue3 == 0.0);

      double doubleValue4 =
          MathHelper.getDouble7(-2.0 * MathHelper.getDouble9(doubleValue3) / doubleValue3);
      this.x = doubleValue2 * doubleValue4;
      this.enabled = true;
      return doubleValue * doubleValue4;
    }
  }

  public final double createDouble(double doubleValue, double doubleValue2) {
    return doubleValue + this.readDouble() * doubleValue2;
  }

  public final double createDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double doubleValue5;
    if ((doubleValue5 = this.createDouble(doubleValue, doubleValue2)) < doubleValue3) {
      return doubleValue3;
    } else {
      return doubleValue5 > doubleValue4 ? doubleValue4 : doubleValue5;
    }
  }
}
