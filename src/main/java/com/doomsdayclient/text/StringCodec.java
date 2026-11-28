package com.doomsdayclient.text;

import com.doomsdayclient.platform.probe.ProbeUtil;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

public final class StringCodec {
  private static ProbeUtil probeUtil;
  private static int index = (probeUtil = new ProbeUtil()).getInt();
  public static final char[] CHARS = new char[64];
  private static final CodecBufferThreadLocal CODEC_BUFFER_THREAD_LOCAL =
      new CodecBufferThreadLocal();
  private static char[] chars =
      new char[] {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h',
        'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'
      };
  private static char[] chars2 =
      new char[] {
        '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1',
        '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3',
        '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5',
        '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7',
        '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8',
        '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'
      };
  private static char[] chars3 =
      new char[] {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7',
        '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5',
        '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3',
        '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1',
        '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'
      };
  private static int[] ints =
      new int[] {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};

  public static StringBuilder getStringBuilder() {
    return (StringBuilder) CODEC_BUFFER_THREAD_LOCAL.get();
  }

  public static int getInt() {
    int intValue;
    while ((intValue = probeUtil.getInt()) == index) {}

    return intValue;
  }

  private static long getLong(long longValue) {
    return longValue * 25214903917L + 11L & 281474976710655L;
  }

  private static int getInt(long longValue) {
    return (int) ((longValue * 25214903917L + 11L & 281474976710655L) >>> 16);
  }

  private static boolean matchesByte(byte byteValue) {
    return (byteValue >= 32 && byteValue < 127);
  }

  public static void applyCharArray(char[] characters, int intValue) {
    long longValue = intValue;

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      byte byteValue = (byte) getInt(longValue);
      long longValue2;
      byte byteValue2 = (byte) getInt(longValue2 = getLong(longValue));
      longValue = getLong(longValue2);
      if (matchesByte(byteValue)) {
        while (matchesByte(byteValue2)) {
          byteValue2 = (byte) getInt(longValue);
          longValue = getLong(longValue);
        }
      }

      char character = (char) ((byteValue & 255) << 8 | byteValue2 & 255);
      characters[characterIndex] = character;
    }
  }

  public static void applyCharArray(char[] characters, char[] characters2, int intValue) {
    long longValue = intValue;

    for (int characterIndex = 0; characterIndex < characters2.length; characterIndex++) {
      char character = (char) (characters[characterIndex] ^ characters2[characterIndex]);
      byte byteValue = (byte) getInt(longValue);
      long longValue2;
      byte byteValue2 = (byte) getInt(longValue2 = getLong(longValue));
      longValue = getLong(longValue2);
      if (matchesByte(byteValue)) {
        while (matchesByte(byteValue2)) {
          byteValue2 = (byte) getInt(longValue);
          longValue = getLong(longValue);
        }
      }

      char character2 = (char) ((byteValue & 255) << 8 | byteValue2 & 255);
      characters2[characterIndex] = character2;
      characters[characterIndex] = (char) (character ^ characters2[characterIndex]);
    }
  }

  public static void setCharArray(char[] charArray) {
    Arrays.fill(charArray, '\u0000');
  }

  public static void updateCharArray(char[] characters, int intValue) {
    Arrays.fill(characters, intValue, 0, '\u0000');
  }

  public static void applyInt(int intValue, int characterIndex, char[] characters) {
    if (intValue == Integer.MIN_VALUE) {
      characterIndex += -1;
      characters[characterIndex] = '8';
      characterIndex += -1;
      characters[characterIndex] = '4';
      characterIndex += -1;
      characters[characterIndex] = '6';
      characterIndex += -1;
      characters[characterIndex] = '3';
      characterIndex += -1;
      characters[characterIndex] = '8';
      characterIndex += -1;
      characters[characterIndex] = '4';
      characterIndex += -1;
      characters[characterIndex] = '7';
      characterIndex += -1;
      characters[characterIndex] = '4';
      characterIndex += -1;
      characters[characterIndex] = '1';
      characterIndex += -1;
      characters[characterIndex] = '2';
      characterIndex += -1;
      characters[characterIndex] = '-';
    } else {
      int characterIndex2 = characterIndex;
      byte character = 0;
      if (intValue < 0) {
        character = 45;
        intValue = -intValue;
      }

      while (intValue >= 65536) {
        characterIndex = intValue / 100;
        int chars3Index =
            intValue - ((characterIndex << 6) + (characterIndex << 5) + (characterIndex << 2));
        intValue = characterIndex;
        int characterIndex3 = characterIndex2 + -1;
        characters[characterIndex3] = chars3[chars3Index];
        characterIndex2 = characterIndex3 + -1;
        characters[characterIndex2] = chars2[chars3Index];
      }

      do {
        characterIndex = intValue * 52429 >>> 19;
        int charIndex = intValue - ((characterIndex << 3) + (characterIndex << 1));
        characterIndex2 += -1;
        characters[characterIndex2] = chars[charIndex];
        intValue = characterIndex;
      } while (characterIndex != 0);

      if (character != 0) {
        characterIndex2 += -1;
        characters[characterIndex2] = (char) character;
      }
    }
  }

  private static int getInt(int intValue) {
    int intIndex = 0;

    while (intValue > ints[intIndex]) {
      intIndex++;
    }

    return intIndex + 1;
  }

  public static int findInt(int intValue) {
    if (intValue == Integer.MIN_VALUE) {
      return 11;
    } else {
      return intValue < 0 ? getInt(-intValue) + 1 : getInt(intValue);
    }
  }

  public static void applyLong(long intValue, int characterIndex, char[] characters) {
    if (intValue == Long.MIN_VALUE) {
      characterIndex += -1;
      characters[characterIndex] = '8';
      characterIndex += -1;
      characters[characterIndex] = '0';
      characterIndex += -1;
      characters[characterIndex] = '8';
      characterIndex += -1;
      characters[characterIndex] = '5';
      characterIndex += -1;
      characters[characterIndex] = '7';
      characterIndex += -1;
      characters[characterIndex] = '7';
      characterIndex += -1;
      characters[characterIndex] = '4';
      characterIndex += -1;
      characters[characterIndex] = '5';
      characterIndex += -1;
      characters[characterIndex] = '8';
      characterIndex += -1;
      characters[characterIndex] = '6';
      characterIndex += -1;
      characters[characterIndex] = '3';
      characterIndex += -1;
      characters[characterIndex] = '0';
      characterIndex += -1;
      characters[characterIndex] = '2';
      characterIndex += -1;
      characters[characterIndex] = '7';
      characterIndex += -1;
      characters[characterIndex] = '3';
      characterIndex += -1;
      characters[characterIndex] = '3';
      characterIndex += -1;
      characters[characterIndex] = '2';
      characterIndex += -1;
      characters[characterIndex] = '2';
      characterIndex += -1;
      characters[characterIndex] = '9';
      characterIndex += -1;
      characters[characterIndex] = '-';
    } else {
      int characterIndex2 = characterIndex;
      byte character = 0;
      if (intValue < 0L) {
        character = 45;
        intValue = -intValue;
      }

      while (intValue > 2147483647L) {
        long quotient = intValue / 100L;
        characterIndex = (int) (intValue - ((quotient << 6) + (quotient << 5) + (quotient << 2)));
        intValue = quotient;
        int characterIndex3 = characterIndex2 + -1;
        characters[characterIndex3] = chars3[characterIndex];
        characterIndex2 = characterIndex3 + -1;
        characters[characterIndex2] = chars2[characterIndex];
      }

      int intValue2 = (int) intValue;

      while (intValue2 >= 65536) {
        int quotient2 = intValue2 / 100;
        characterIndex = intValue2 - ((quotient2 << 6) + (quotient2 << 5) + (quotient2 << 2));
        intValue2 = quotient2;
        int characterIndex4 = characterIndex2 + -1;
        characters[characterIndex4] = chars3[characterIndex];
        characterIndex2 = characterIndex4 + -1;
        characters[characterIndex2] = chars2[characterIndex];
      }

      int intValue3;
      do {
        intValue3 = intValue2 * 52429 >>> 19;
        characterIndex = intValue2 - ((intValue3 << 3) + (intValue3 << 1));
        characterIndex2 += -1;
        characters[characterIndex2] = chars[characterIndex];
        intValue2 = intValue3;
      } while (intValue3 != 0);

      if (character != 0) {
        characterIndex2 += -1;
        characters[characterIndex2] = (char) character;
      }
    }
  }

  public static void applyCharArray(
      char[] characters,
      char[] characters2,
      int intValue,
      char[] characters3,
      char[] characters4,
      int intValue2,
      int count) {
    if (intValue > intValue2) {
      for (int index2 = 0; index2 < count; index2++) {
        int characterIndex = intValue + index2;
        int characterIndex2 = intValue2 + index2;
        characterIndex = characters[characterIndex] ^ characters2[characterIndex];
        characters3[characterIndex2] = (char) (characterIndex ^ characters4[characterIndex2]);
      }
    } else {
      for (int index3 = count - 1; index3 >= 0; index3 += -1) {
        int characterIndex3 = intValue + index3;
        int characterIndex4 = intValue2 + index3;
        characterIndex3 = characters[characterIndex3] ^ characters2[characterIndex3];
        characters3[characterIndex4] = (char) (characterIndex3 ^ characters4[characterIndex4]);
      }
    }
  }

  private static int findInt(long longValue) {
    long longValue2 = 10L;

    for (int index2 = 1; index2 < 19; index2++) {
      if (longValue < longValue2) {
        return index2;
      }

      longValue2 *= 10L;
    }

    return 19;
  }

  public static int fromLong(long longValue) {
    if (longValue == Long.MIN_VALUE) {
      return 20;
    } else {
      return longValue < 0L ? findInt(-longValue) + 1 : findInt(longValue);
    }
  }

  public static char[] createCharArray(
      Charset charset, byte[] bytes, int intValue, int doubleValue) {
    CharsetDecoder charsetDecoder = charset.newDecoder();
    float floatValue = charsetDecoder.maxCharsPerByte();
    char[] characters = new char[(int) ((double) doubleValue * floatValue)];
    if (doubleValue == 0) {
      return characters;
    } else {
      charsetDecoder
          .onMalformedInput(CodingErrorAction.REPLACE)
          .onUnmappableCharacter(CodingErrorAction.REPLACE)
          .reset();

      ByteBuffer buffer = ByteBuffer.wrap(bytes, intValue, doubleValue);
      CharBuffer buffer2 = CharBuffer.wrap(characters);

      try {
        CoderResult coderResult;
        if (!(coderResult = charsetDecoder.decode(buffer, buffer2, true)).isUnderflow()) {
          coderResult.throwException();
        }

        CoderResult coderResult2;
        if (!(coderResult2 = charsetDecoder.flush(buffer2)).isUnderflow()) {
          coderResult2.throwException();
        }
      } catch (CharacterCodingException characterCodingException) {
        throw new Error(characterCodingException);
      }

      return createCharArray(characters, buffer2.position());
    }
  }

  private static char[] createCharArray(char[] characters, int intValue) {
    char[] characters2 = Arrays.copyOf(characters, intValue);
    Arrays.fill(characters, '\u0000');
    return characters2;
  }

  public static byte[] createByteArray(Charset charset, char[] characters, int doubleValue) {
    CharsetEncoder charsetEncoder = charset.newEncoder();
    float floatValue = charsetEncoder.maxBytesPerChar();
    byte[] byteValues = new byte[(int) ((double) doubleValue * floatValue)];
    if (doubleValue == 0) {
      return byteValues;
    } else {
      charsetEncoder
          .onMalformedInput(CodingErrorAction.REPLACE)
          .onUnmappableCharacter(CodingErrorAction.REPLACE)
          .reset();

      ByteBuffer buffer = ByteBuffer.wrap(byteValues);
      CharBuffer buffer2 = CharBuffer.wrap(characters, 0, doubleValue);

      try {
        CoderResult coderResult;
        if (!(coderResult = charsetEncoder.encode(buffer2, buffer, true)).isUnderflow()) {
          coderResult.throwException();
        }

        CoderResult coderResult2;
        if (!(coderResult2 = charsetEncoder.flush(buffer)).isUnderflow()) {
          coderResult2.throwException();
        }
      } catch (CharacterCodingException characterCodingException) {
        throw new Error(characterCodingException);
      }

      return createByteArray(byteValues, buffer.position());
    }
  }

  private static byte[] createByteArray(byte[] bytes, int intValue) {
    if (intValue == bytes.length) {
      return bytes;
    } else {
      byte[] bytes2 = Arrays.copyOf(bytes, intValue);
      Arrays.fill(bytes, (byte) 0);
      return bytes2;
    }
  }
}
