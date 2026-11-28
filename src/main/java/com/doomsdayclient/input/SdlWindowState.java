package com.doomsdayclient.input;

public final class SdlWindowState {
  public static int getInt(int intValue) {
    byte byteValue = 0;
    if ((intValue & 3) != 0) {
      byteValue = 1;
    }

    if ((intValue & 192) != 0) {
      byteValue |= 2;
    }

    if ((intValue & 768) != 0) {
      byteValue |= 4;
    }

    if ((intValue & 3072) != 0) {
      byteValue |= 8;
    }

    if ((intValue & 8192) != 0) {
      byteValue |= 16;
    }

    if ((intValue & 4096) != 0) {
      byteValue |= 32;
    }

    return byteValue;
  }
}
