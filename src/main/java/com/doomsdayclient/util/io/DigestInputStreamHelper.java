package com.doomsdayclient.util.io;

public final class DigestInputStreamHelper {
  public static int createInt(byte[] bytes, int byteIndex) {
    return ((bytes[byteIndex] & 0xFF) << 16)
        + ((bytes[byteIndex + 1] & 0xFF) << 8)
        + (bytes[byteIndex + 2] & 0xFF);
  }

  public static int computeInt(byte[] bytes, int byteIndex) {
    return ((bytes[byteIndex] & 0xFF) << 24)
        + ((bytes[byteIndex + 1] & 0xFF) << 16)
        + ((bytes[byteIndex + 2] & 0xFF) << 8)
        + (bytes[byteIndex + 3] & 0xFF);
  }

  public static void applyByteArray(byte[] bytes, long byteValue, int byteIndex) {
    bytes[byteIndex + 7] = (byte) (byteValue >>> 56);
    bytes[byteIndex + 6] = (byte) (byteValue >>> 48);
    bytes[byteIndex + 5] = (byte) (byteValue >>> 40);
    bytes[byteIndex + 4] = (byte) (byteValue >>> 32);
    bytes[byteIndex + 3] = (byte) (byteValue >>> 24);
    bytes[byteIndex + 2] = (byte) (byteValue >>> 16);
    bytes[byteIndex + 1] = (byte) (byteValue >>> 8);
    bytes[byteIndex] = (byte) byteValue;
  }
}
