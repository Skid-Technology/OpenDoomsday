package com.doomsdayclient.text;

import com.doomsdayclient.exception.ClientNumberFormatException;

public class HexCodec {
  public static byte createByte(ProtectedString text, int count, int intValue) {
    byte byteValue = 0;

    while (count < intValue) {
      byteValue = (byte) ((byte) (byteValue << 4) | getInt(text.getChar(count)));
      count++;
    }

    return byteValue;
  }

  public static int getInt(ProtectedString text) {
    int count = text.getInt();
    int intValue = 0;

    for (int index = 0; index < count; index++) {
      intValue = intValue << 4 | getInt(text.getChar(index));
    }

    return intValue;
  }

  public static int createInt(String text, int count, int intValue) {
    int intValue2 = 0;

    while (count < intValue) {
      intValue2 = intValue2 << 4 | getInt(text.charAt(count));
      count++;
    }

    return intValue2;
  }

  public static ProtectedString getProtectedString(int intValue) {
    char[] characters = new char[8];

    for (int characterIndex = 7; characterIndex >= 0; characterIndex += -1) {
      characters[characterIndex] = getChar(intValue & 15);
      intValue >>= 4;
    }

    return new ProtectedString(characters);
  }

  public static ProtectedString findProtectedString(int intValue) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    for (int index = 7; index >= 0; index += -1) {
      char character = getChar(intValue & 15);
      builder.append(0, character);
      intValue >>= 4;
    }

    while (builder.getInt() > 0 && builder.getChar(0) == '0') {
      builder.append(0, 1);
    }

    return builder.getProtectedString();
  }

  public static String getString(long value) {
    char[] digits = new char[16];
    for (int index = digits.length - 1; index >= 0; index--) {
      digits[index] = getChar((int) (value & 15L));
      value >>>= 4;
    }
    return new String(digits);
  }

  public static long createLong(ProtectedString text, int count, int intValue) {
    long longValue = 0L;

    while (count < intValue) {
      longValue = longValue << 4 | getInt(text.getChar(count));
      count++;
    }

    return longValue;
  }

  private static int getInt(char character) {
    if (character >= '0' && character <= '9') {
      return character - 48;
    } else if (character >= 'A' && character <= 'F') {
      return character - 55;
    } else if (character >= 'a' && character <= 'f') {
      return character - 87;
    } else {
      throw new ClientNumberFormatException(
          new ProtectedStringBuilder(StringTable.STR_NOT_A_HEX_CHAR).appendChar(character));
    }
  }

  private static char getChar(int index) {
    if (index >= 0 && index <= 9) {
      return (char) (index + 48);
    } else if (index >= 10 && index <= 15) {
      return (char) (index + 55);
    } else {
      throw new ClientNumberFormatException(
          new ProtectedStringBuilder(StringTable.STR_INT_TO_BIG).appendInt(index));
    }
  }
}
