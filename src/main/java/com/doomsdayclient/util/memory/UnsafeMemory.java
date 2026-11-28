package com.doomsdayclient.util.memory;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.DirectBufferUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public class UnsafeMemory {
  public static Charset charset = Charset.forName("UTF-8");
  public static DirectBufferUtil directBufferUtil = new DirectBufferUtil("");
  private static long[] longs;
  private static int index;
  private static ProbeUtil probeUtil;
  private static int count;

  static {
    long[] longs2 = new long[256];
    long longValue = 6074001001750140548L;

    for (int longValueIndex = 0; longValueIndex < 256; longValueIndex++) {
      for (int index2 = 0; index2 < 31; index2++) {
        long longValue2;
        long longValue3;
        longValue =
            (longValue3 = (longValue2 = longValue >>> 7 ^ longValue) << 11 ^ longValue2) >>> 10
                ^ longValue3;
      }

      longs2[longValueIndex] = longValue;
    }

    longs = longs2;
    index = 64;
    probeUtil = new ProbeUtil();
    count = -1;
  }

  public static long getLong(ProtectedString text) {
    if (text != null) {
      try {
        int intValue;
        if ((intValue = text.fromInt(44)) >= 0) {
          text = text.withInt(intValue + 1).build();
        }

        ProtectedString[] protectedStringArray;
        intValue =
            NumberParser.getInt((protectedStringArray = text.getProtectedStringArray(' '))[0]);
        int count2 = 0;
        if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_JAN)) {
          count2 = 1;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_FEB)) {
          count2 = 2;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_MAR)) {
          count2 = 3;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_APR)) {
          count2 = 4;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_MAY)) {
          count2 = 5;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_JUN)) {
          count2 = 6;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_JUL)) {
          count2 = 7;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_AUG)) {
          count2 = 8;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_SEP)) {
          count2 = 9;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_OCT)) {
          count2 = 10;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_NOV)) {
          count2 = 11;
        } else if (protectedStringArray[1].matchesProtectedCharSeque(StringTable.STR_DEC)) {
          count2 = 12;
        }

        int count3 = NumberParser.getInt(protectedStringArray[2]);
        int total = 0;

        for (int index2 = 1970; index2 < count3; index2++) {
          if (matchesInt(index2)) {
            total += 366;
          } else {
            total += 365;
          }
        }

        for (int index3 = 1; index3 < count2; index3++) {
          total +=
              index3 == 1
                  ? 31
                  : (index3 == 2
                      ? (matchesInt(count3) ? 29 : 28)
                      : (index3 == 3
                          ? 31
                          : (index3 == 4
                              ? 30
                              : (index3 == 5
                                  ? 31
                                  : (index3 == 6
                                      ? 30
                                      : (index3 == 7
                                          ? 31
                                          : (index3 == 8
                                              ? 31
                                              : (index3 == 9
                                                  ? 30
                                                  : (index3 == 10
                                                      ? 31
                                                      : (index3 == 11
                                                          ? 30
                                                          : (index3 == 12 ? 31 : 0)))))))))));
        }

        long product = (total + (intValue - 1)) * 86400;
        ProtectedString[] protectedStringArray2;
        intValue =
            NumberParser.getInt(
                (protectedStringArray2 = protectedStringArray[3].getProtectedStringArray(':'))[0]);
        count2 = NumberParser.getInt(protectedStringArray2[1]);
        int intValue2 = NumberParser.getInt(protectedStringArray2[2]);
        return (product + intValue * 3600 + count2 * 60 + intValue2) * 1000L;
      } catch (Throwable exception) {
        ClientLog.onProtectedCharSeque(StringTable.STR_ERROR_TIME);
        ClientLog.applyThrowable(exception);
      }
    }

    return 0L;
  }

  private static boolean matchesInt(int intValue) {
    return (!(intValue <= 1584
        || intValue % 400 != 0 && (intValue % 4 != 0 || intValue % 100 == 0)));
  }

  public static void setThrowable(Throwable failure) {
    UnsafeMemory.<RuntimeException>throwUnchecked(failure);
  }

  @SuppressWarnings("unchecked")
  private static <T extends Throwable> void throwUnchecked(Throwable failure) throws T {
    throw (T) failure;
  }

  public static Object getLongs() {
    return longs;
  }

  public static long getLong(byte[] bytes) {
    int quotient = bytes.length / 2;
    long longValue = createInt(bytes, 0, quotient) & 4294967295L;
    long longValue2 = createInt(bytes, quotient, bytes.length) & 4294967295L;
    return (longValue << 32) + longValue2;
  }

  private static int createInt(byte[] bytes, int byteIndex, int intValue) {
    int intValue2 = 0;

    while (byteIndex < intValue) {
      intValue2 = intValue2 * 31 + bytes[byteIndex];
      byteIndex++;
    }

    return intValue2 * 31;
  }

  public static int createInt(float floatValue, float floatValue2, float floatValue3) {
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
    return intValue << 16 | intValue2 << 8 | intValue3;
  }

  public static int computeInt(float floatValue, float floatValue2, float floatValue3) {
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

  public static int createInt(Object[] arguments, Object value) {
    for (int argumentIndex = 0; argumentIndex < arguments.length; argumentIndex++) {
      Object value2;
      if (((value2 = arguments[argumentIndex]) == value
          || value2 != null && value2.equals(value))) {
        return argumentIndex;
      }
    }

    return -1;
  }

  public static boolean matchesByteArray(byte[] bytes, byte[] bytes2) {
    if (bytes == bytes2) {
      return true;
    } else if (bytes != null && bytes2 != null) {
      int count2 = bytes.length;
      if (bytes2.length != count2) {
        return false;
      } else {
        for (int byteIndex = 0; byteIndex < count2; byteIndex++) {
          if (bytes[byteIndex] != bytes2[byteIndex]) {
            return false;
          }
        }

        return true;
      }
    } else {
      return false;
    }
  }

  public static void applyByteArray(byte[] bytes, int longValue, int intValue) {
    long longValue2 = (long) longValue << 32 | intValue;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      bytes[byteIndex] ^= (byte) (longValue2 >>> (byteIndex << 3) % 64);
    }
  }

  private static int getInt(int intValue) {
    if (intValue < 0) {
      return 0;
    } else {
      return intValue > 255 ? 255 : intValue;
    }
  }

  public static ProtectedString getProtectedString() {
    char[] characters = new char[24];

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      int intValue;
      characters[characterIndex] =
          (char)
              ((intValue = probeUtil.findInt(index)) <= 25
                  ? (char) (intValue + 65)
                  : (intValue <= 51
                      ? (char) (intValue + 71)
                      : (intValue == 61
                          ? 48
                          : (intValue <= 60
                              ? (char) (intValue - 3)
                              : (intValue == 62 ? 36 : (intValue == 63 ? 95 : 0))))));
    }

    ProtectedString text = new ProtectedString(characters);
    setCharArray(characters);
    return text;
  }

  public static int createInt(byte[] bytes, byte[] target) {
    if (target.length == 0) {
      return -1;
    }
    for (int offset = 0; offset <= bytes.length - target.length; offset++) {
      int index = 0;
      while (index < target.length && target[index] == bytes[offset + index]) {
        index++;
      }
      if (index == target.length) {
        return offset;
      }
    }
    return -1;
  }

  public static ProtectedString getProtectedString(byte[] bytes) {
    return new ProtectedString(bytes, charset);
  }

  public static int computeInt(byte[] bytes, int count2, int intValue) {
    int intValue2 = 0;
    int index2 = index;

    for (int byteIndex = intValue + -1; byteIndex >= count2; byteIndex += -1) {
      char character;
      intValue2 =
          intValue2 * index2
              + ((character = (char) bytes[byteIndex]) >= 'A' && character <= 'Z'
                  ? character - 'A'
                  : (character >= 'a' && character <= 'z'
                      ? character - 'a' + 26
                      : (character >= '1' && character <= '9'
                          ? character - '1' + 52
                          : (character == '0'
                              ? 61
                              : (character == '$' ? 62 : (character == '_' ? 63 : -1))))));
    }

    return intValue2;
  }

  public static byte[] getByteArray(Class type) {
    return getByteArray("/" + type.getName().replace('.', '/') + ".class");
  }

  public static final byte[] getByteArray(byte[] bytes) {
    byte[] byteValues = new byte[(bytes.length + 2) / 3 << 2];
    int byteIndex = 0;

    int count2;
    for (count2 = 0; byteIndex < bytes.length - 2; byteIndex += 3) {
      byteValues[count2++] = (byte) (bytes[byteIndex] >>> 2 & 63);
      byteValues[count2++] = (byte) (bytes[byteIndex + 1] >>> 4 & 15 | bytes[byteIndex] << 4 & 63);
      byteValues[count2++] =
          (byte) (bytes[byteIndex + 2] >>> 6 & 3 | bytes[byteIndex + 1] << 2 & 63);
      byteValues[count2++] = (byte) (bytes[byteIndex + 2] & 63);
    }

    if (byteIndex < bytes.length) {
      byteValues[count2++] = (byte) (bytes[byteIndex] >>> 2 & 63);
      if (byteIndex < bytes.length - 1) {
        byteValues[count2++] =
            (byte) (bytes[byteIndex + 1] >>> 4 & 15 | bytes[byteIndex] << 4 & 63);
        byteValues[count2++] = (byte) (bytes[byteIndex + 1] << 2 & 63);
      } else {
        byteValues[count2++] = (byte) (bytes[byteIndex] << 4 & 63);
      }
    }

    for (byteIndex = 0; byteIndex < count2; byteIndex++) {
      if (byteValues[byteIndex] < 26) {
        byteValues[byteIndex] = (byte) (byteValues[byteIndex] + 65);
      } else if (byteValues[byteIndex] < 52) {
        byteValues[byteIndex] = (byte) (byteValues[byteIndex] + 97 - 26);
      } else if (byteValues[byteIndex] < 62) {
        byteValues[byteIndex] = (byte) (byteValues[byteIndex] + 48 - 52);
      } else if (byteValues[byteIndex] < 63) {
        byteValues[byteIndex] = 45;
      } else {
        byteValues[byteIndex] = 95;
      }
    }

    while (byteIndex < byteValues.length) {
      byteValues[byteIndex] = 61;
      byteIndex++;
    }

    return byteValues;
  }

  private static byte[] getByteArray(String text) {
    try {
      InputStream resourceAsStream;
      if ((resourceAsStream = UnsafeMemory.class.getResourceAsStream(text)) == null) {
        return null;
      } else {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        int intValue;
        while ((intValue = resourceAsStream.read()) != -1) {
          output.write(intValue);
        }

        return output.toByteArray();
      }
    } catch (IOException iOException) {
      throw new ClientRuntimeException(iOException);
    }
  }

  public static ProtectedString getProtectedString(ProtectedString text) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    for (int index2 = 0; index2 < text.getInt(); index2++) {
      char lowHexDigit2;
      if ((lowHexDigit2 = text.getChar(index2)) == '\\') {
        if (index2 + 3 >= text.getInt()) {
          break;
        }

        if (text.getChar(index2 + 1) == 'x'
            && matchesChar(text.getChar(index2 + 2))
            && matchesChar(text.getChar(index2 + 3))) {
          char lowHexDigit = text.getChar(index2 + 2);
          char character = text.getChar(index2 + 3);
          lowHexDigit2 = lowHexDigit;
          char character2 = 0;
          char character3 = 0;
          if (lowHexDigit2 >= '0' && lowHexDigit2 <= '9') {
            character2 = (char) (lowHexDigit2 - '0');
          }

          if (lowHexDigit2 >= 'A' && lowHexDigit2 <= 'F') {
            character2 = (char) (lowHexDigit2 - 'A' + 10);
          }

          if (lowHexDigit2 >= 'a' && lowHexDigit2 <= 'f') {
            character2 = (char) (lowHexDigit2 - 'a' + 10);
          }

          if (character >= '0' && character <= '9') {
            character3 = (char) (character - '0');
          }

          if (character >= 'A' && character <= 'F') {
            character3 = (char) (character - 'A' + 10);
          }

          if (character >= 'a' && character <= 'f') {
            character3 = (char) (character - 'a' + 10);
          }

          builder.appendChar((char) (character2 << 4 | character3));
        }

        index2 += 3;
      } else {
        builder.appendChar(lowHexDigit2);
      }
    }

    return builder.getProtectedString();
  }

  private static boolean matchesChar(char character) {
    if (character >= '0' && character <= '9') {
      return true;
    } else if (character >= 'A' && character <= 'F') {
      return true;
    } else {
      return (character >= 'a' && character <= 'f');
    }
  }

  public static void setByteBuffer(ByteBuffer byteBuffer) {
    ((Buffer) byteBuffer).position(0);

    for (int index2 = 0; index2 < byteBuffer.limit(); index2++) {
      byteBuffer.put((byte) 0);
    }
  }

  public static byte[] findByteArray(byte[] bytes) {
    byte[] byteValues = new byte[bytes.length];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      byteValues[byteValueIndex] = bytes[byteValueIndex];
    }

    return byteValues;
  }

  public static int[] getIntArray(int[] integers) {
    int[] intArray = new int[integers.length];

    for (int index2 = 0; index2 < intArray.length; index2++) {
      intArray[index2] = integers[index2];
    }

    return intArray;
  }

  public static void updateByteArray(byte[] bytes, int intValue, int count2) {
    for (int index2 = 0; index2 < count2; index2++) {
      bytes[intValue + index2] = 0;
    }
  }

  public static void setFloatArray(float[][] floatArray) {
    for (int floatIndex = 0; floatIndex < floatArray.length; floatIndex++) {
      for (int index2 = 0; index2 < floatArray[floatIndex].length; index2++) {
        floatArray[floatIndex][index2] = 0.0F;
      }
    }
  }

  public static void setIntArray(int[][] intArray) {
    for (int intIndex = 0; intIndex < intArray.length; intIndex++) {
      for (int index2 = 0; index2 < intArray[intIndex].length; index2++) {
        intArray[intIndex][index2] = 0;
      }
    }
  }

  public static void setByteArray(byte[] byteArray) {
    if (byteArray != null) {
      for (int byteIndex = 0; byteIndex < byteArray.length; byteIndex++) {
        byteArray[byteIndex] = 0;
      }
    }
  }

  public static void setCharArray(char[] charArray) {
    if (charArray != null) {
      for (int charIndex = 0; charIndex < charArray.length; charIndex++) {
        charArray[charIndex] = 0;
      }
    }
  }

  public static void setIntArray(int[] intArray) {
    if (intArray != null) {
      for (int intIndex = 0; intIndex < intArray.length; intIndex++) {
        intArray[intIndex] = 0;
      }
    }
  }

  public static void setLongArray(long[] longArray) {
    if (longArray != null) {
      for (int longIndex = 0; longIndex < longArray.length; longIndex++) {
        longArray[longIndex] = 0L;
      }
    }
  }

  public static void setFloatArray(float[] floatArray) {
    for (int floatIndex = 0; floatIndex < floatArray.length; floatIndex++) {
      floatArray[floatIndex] = 0.0F;
    }
  }

  public static void setDoubleArray(double[] doubleArray) {
    if (doubleArray != null) {
      for (int doubleIndex = 0; doubleIndex < doubleArray.length; doubleIndex++) {
        doubleArray[doubleIndex] = 0.0;
      }
    }
  }

  public static int getInt() {
    if (count == -1) {
      count =
          (int) Double.parseDouble(WindowsEnvironmentKeys.getProtectedString6().readString()) - 44;
    }

    return count;
  }

  public static void initialize() {
    for (int longIndex = 0; longIndex < longs.length; longIndex++) {
      longs[longIndex] = 0L;
    }

    longs = null;
  }
}
