package com.doomsdayclient.jvm;

import com.doomsdayclient.util.io.ByteBufferWriter;

public class NativeMemoryAddressCheck {
  private static int createInt(int intValue, int intValue2, int intValue3) {
    if (intValue2 < 0 || intValue2 > 65535) {
      throw new RuntimeException();
    } else if (intValue >= 0 && intValue <= 31) {
      int intValue4 = intValue3 == 0 ? -763363328 : -226492416;
      if (intValue3 == 0) {
        intValue3 = 0;
      } else if (intValue3 == 16) {
        intValue3 = 2097152;
      } else if (intValue3 == 32) {
        intValue3 = 4194304;
      } else {
        if (intValue3 != 48) {
          throw new RuntimeException();
        }

        intValue3 = 6291456;
      }

      return intValue4 | intValue3 | intValue2 << 5 | intValue;
    } else {
      throw new RuntimeException();
    }
  }

  public static void applyInt(int intValue, long longValue, ByteBufferWriter byteBufferWriter) {
    try {
      if (longValue == 0L) {
        byteBufferWriter.updateInt(Integer.reverseBytes(createInt(intValue, 0, 0)));
      } else {
        long intValue2 = longValue & 65535L;
        long longValue2 = longValue & 4294901760L;
        long longValue3 = longValue & 281470681743360L;
        long longValue4 = longValue & -281474976710656L;
        if (intValue2 != 0L || longValue2 == 0L || longValue3 == 0L || longValue4 == 0L) {
          byteBufferWriter.updateInt(Integer.reverseBytes(createInt(intValue, (int) intValue2, 0)));
        }

        if (longValue2 != 0L) {
          byteBufferWriter.updateInt(
              Integer.reverseBytes(createInt(intValue, (int) (longValue2 >>> 16), 16)));
        }

        if (longValue3 != 0L) {
          byteBufferWriter.updateInt(
              Integer.reverseBytes(createInt(intValue, (int) (longValue3 >>> 32), 32)));
        }

        if (longValue4 != 0L) {
          byteBufferWriter.updateInt(
              Integer.reverseBytes(createInt(intValue, (int) (longValue4 >>> 48), 48)));
        }
      }
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }
}
