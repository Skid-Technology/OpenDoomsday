package com.doomsdayclient.text;

import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.charset.Charset;
import java.util.Arrays;

public class ProtectedString implements ProtectedCharSequence {
  public static final ProtectedString PROTECTED_STRING =
      new ProtectedString("null", StringCodec.getInt());
  public static final ProtectedString PROTECTED_STRING2 =
      new ProtectedString("", StringCodec.getInt());
  private static ProtectedString protectedString = new ProtectedString("[]", StringCodec.getInt());
  public char[] chars;
  public char[] chars2;
  private int index;
  public byte kind;

  static {
    new ProtectedString("true", StringCodec.getInt());
    new ProtectedString("false", StringCodec.getInt());
  }

  public ProtectedString() {}

  public static int findInt(int intValue) {
    return intValue >= 65536 ? 2 : 1;
  }

  public static ProtectedString getProtectedString(ProtectedString[] texts) {
    if (texts == null) {
      return PROTECTED_STRING;
    }
    if (texts.length == 0) {
      return protectedString;
    }
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    builder.appendChar('[');
    for (int textIndex = 0; textIndex < texts.length; textIndex++) {
      if (textIndex != 0) {
        builder.appendString(", ");
      }
      builder.appendProtectedCharSeque(texts[textIndex]);
    }
    return builder.appendChar(']').getProtectedString();
  }

  public ProtectedString(byte[] bytes) {
    this(bytes, 0, bytes.length, StringCodec.getInt(), UnsafeMemory.charset);
  }

  public ProtectedString(byte[] bytes, Charset charset) {
    this(bytes, 0, bytes.length, StringCodec.getInt(), charset);
  }

  public ProtectedString(byte[] bytes, int offset, int length) {
    this(bytes, offset, length, StringCodec.getInt(), UnsafeMemory.charset);
  }

  public ProtectedString(ByteSlice byteSlice, int intValue, int intValue2) {
    this(byteSlice, intValue, intValue2, StringCodec.getInt());
  }

  public ProtectedString(byte[] bytes, int offset, int length, Charset charset) {
    this(bytes, offset, length, StringCodec.getInt(), charset);
  }

  private ProtectedString(ByteSlice byteSlice, int offset, int length, int intValue) {
    this.chars = byteSlice.createCharArray(offset, length);
    this.chars2 = new char[this.chars.length];
    StringCodec.applyCharArray(this.chars2, intValue);

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }
  }

  private ProtectedString(
      byte[] bytes, int intValue, int intValue2, int intValue3, Charset charset) {
    this.chars = StringCodec.createCharArray(charset, bytes, intValue, intValue2);
    this.chars2 = new char[this.chars.length];
    StringCodec.applyCharArray(this.chars2, intValue3);

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }
  }

  public final byte[] readByteArray() {
    byte[] byteValues = new byte[this.getInt() << 1];
    int count = 0;

    for (int index2 = 0; count < this.getInt(); count++) {
      byteValues[index2++] = (byte) this.getChar(count);
      byteValues[index2++] = (byte) (this.getChar(count) >> '\b');
    }

    return byteValues;
  }

  public final byte[] buildByteArray() {
    byte[] byteArray = new byte[this.chars.length];

    for (int byteValueIndex = 0; byteValueIndex < byteArray.length; byteValueIndex++) {
      byteArray[byteValueIndex] = (byte) this.getChar(byteValueIndex);
    }

    return byteArray;
  }

  @Override
  public byte[] getByteArray() {
    char[] characters = new char[this.chars.length];

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] = this.getChar(characterIndex);
    }

    int length = characters.length;
    Charset charset = UnsafeMemory.charset;
    byte[] bytes = StringCodec.createByteArray(charset, characters, length);
    Arrays.fill(characters, '\u0000');
    return bytes;
  }

  public final byte[] createByteArray() {
    byte[] byteValues = new byte[(this.chars.length << 1) + 2];
    int count = 0;

    for (int index2 = 0; count < this.getInt(); count++) {
      char byteValue = this.getChar(count);
      byteValues[index2++] = (byte) byteValue;
      byteValues[index2++] = (byte) (byteValue >>> '\b');
    }

    return byteValues;
  }

  public final byte[] computeByteArray() {
    char[] characters = new char[this.chars.length];
    byte byteValue = 1;

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] = this.getChar(characterIndex);
      if (characters[characterIndex] >= 127) {
        byteValue = 0;
      }
    }

    if (byteValue == 0) {
      int length = characters.length;
      Charset charset = UnsafeMemory.charset;
      byte[] bytes = StringCodec.createByteArray(charset, characters, length);
      byte[] bytes2 = Arrays.copyOf(bytes, bytes.length + 1);
      Arrays.fill(characters, '\u0000');
      Arrays.fill(bytes, (byte) 0);
      return bytes2;
    } else {
      byte[] byteValues = new byte[characters.length + 1];

      for (int characterIndex2 = 0; characterIndex2 < characters.length; characterIndex2++) {
        byteValues[characterIndex2] = (byte) characters[characterIndex2];
      }

      Arrays.fill(characters, '\u0000');
      return byteValues;
    }
  }

  public final byte[] getByteArray(Charset charset) {
    char[] characters = new char[this.chars.length];

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] = this.getChar(characterIndex);
    }

    int length = characters.length;
    byte[] bytes = StringCodec.createByteArray(charset, characters, length);
    Arrays.fill(characters, '\u0000');
    return bytes;
  }

  public ProtectedString(String text) {
    this(text, StringCodec.getInt());
  }

  public ProtectedString(ProtectedCharSequence text) {
    this.chars = new char[text.getInt()];
    this.chars2 = new char[text.getInt()];
    StringCodec.applyCharArray(this.chars2, StringCodec.getInt());

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      char character = text.getChar(charIndex);
      this.chars[charIndex] = (char) (character ^ this.chars2[charIndex]);
    }
  }

  public ProtectedString(StringBuilder builder) {
    this.chars = new char[builder.length()];
    this.chars2 = new char[builder.length()];
    StringCodec.applyCharArray(this.chars2, StringCodec.getInt());

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      char character = builder.charAt(charIndex);
      this.chars[charIndex] = (char) (character ^ this.chars2[charIndex]);
    }
  }

  private ProtectedString(String text, int intValue) {
    this.chars = new char[text.length()];
    this.chars2 = new char[text.length()];
    StringCodec.applyCharArray(this.chars2, intValue);

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      char character = text.charAt(charIndex);
      this.chars[charIndex] = (char) (character ^ this.chars2[charIndex]);
    }
  }

  public ProtectedString(char[] chars3, char[] chars22) {
    this.chars = chars3;
    this.chars2 = chars22;
  }

  public ProtectedString(StringCharProbe stringCharProbe) {
    this.chars = stringCharProbe.getCharArray();
    this.chars2 = new char[this.chars.length];
    int intValue = StringCodec.getInt();
    StringCodec.applyCharArray(this.chars2, intValue);

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }
  }

  public ProtectedString(char[] characters) {
    this.chars = (char[]) characters.clone();
    this.chars2 = new char[this.chars.length];
    int intValue = StringCodec.getInt();
    StringCodec.applyCharArray(this.chars2, intValue);

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }
  }

  public ProtectedString(char[] characters, int intValue, int intValue2) {
    if (intValue > characters.length - intValue2) {
      throw new StringIndexOutOfBoundsClientException(intValue + intValue2);
    } else {
      this.chars = Arrays.copyOfRange(characters, intValue, intValue + intValue2);
      this.chars2 = new char[this.chars.length];
      int intValue3 = StringCodec.getInt();
      StringCodec.applyCharArray(this.chars2, intValue3);

      for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
        this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
      }
    }
  }

  public ProtectedString(char[] characters, char[] characters2, int intValue, int intValue2) {
    if (intValue < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue);
    } else if (intValue2 <= 0 && intValue2 < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue2);
    } else if (intValue > characters.length - intValue2) {
      throw new StringIndexOutOfBoundsClientException(intValue + intValue2);
    } else {
      this.chars = Arrays.copyOfRange(characters, intValue, intValue + intValue2);
      this.chars2 = Arrays.copyOfRange(characters2, intValue, intValue + intValue2);
    }
  }

  @Override
  public char getChar(int charIndex) {
    return (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
  }

  @Override
  public int getInt(int charIndex) {
    char character;
    if (supportsChar(character = this.getChar(charIndex))) {
      charIndex++;
      char character2;
      if (charIndex < this.chars.length && containsChar(character2 = this.getChar(charIndex))) {
        return createInt(character, character2);
      }
    }

    return character;
  }

  public final boolean isActive() {
    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      if (this.getChar(charIndex) > 0 && this.getChar(charIndex) <= 31) {
        return true;
      }
    }

    return false;
  }

  @Override
  public int getInt() {
    return this.chars.length;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (!(object instanceof ProtectedString other) || this.getInt() != other.getInt()) {
      return false;
    }
    for (int index = 0; index < this.getInt(); index++) {
      if (this.getChar(index) != other.getChar(index)) {
        return false;
      }
    }
    return true;
  }

  public final ProtectedString[] getProtectedStringArray(char character) {
    int count = 0;

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      if (this.getChar(charIndex) == character) {
        count++;
      }
    }

    if (count == 0) {
      return new ProtectedString[] {this};
    } else {
      ProtectedString[] protectedStringArray = new ProtectedString[count + 1];
      count = 0;
      int textIndex = 0;

      for (int charIndex2 = 0; charIndex2 < this.chars.length; charIndex2++) {
        if (this.getChar(charIndex2) == character) {
          protectedStringArray[textIndex++] = this.append(count, charIndex2);
          count = charIndex2 + 1;
        }
      }

      protectedStringArray[textIndex] = this.append(count, this.chars.length);
      return protectedStringArray;
    }
  }

  public final boolean supportsProtectedCharSeque(ProtectedCharSequence other) {
    if (this == other) {
      return true;
    } else {
      return (other != null
          && other.getInt() == this.chars.length
          && this.matchesProtectedCharSeque(other, this.chars.length));
    }
  }

  public final boolean matchesString(String other) {
    return (other != null
        && other.length() == this.chars.length
        && this.matchesString(other, this.chars.length));
  }

  public final boolean matchesProtectedString(ProtectedString other) {
    if (this == other) {
      return true;
    } else {
      return (other != null
          && other.chars.length == this.chars.length
          && this.matchesProtectedCharSeque(other, this.chars.length));
    }
  }

  private boolean matchesString(String other, int length) {
    if ((long) this.chars.length < length || (long) other.length() < length) {
      return false;
    }
    for (int index = 0; index < length; index++) {
      char left = this.getChar(index);
      char right = other.charAt(index);
      if (left != right) {
        left = Character.toUpperCase(left);
        right = Character.toUpperCase(right);
        if (left != right && Character.toLowerCase(left) != Character.toLowerCase(right)) {
          return false;
        }
      }
    }
    return true;
  }

  public static boolean matchesByte(byte intValue, byte intValue2) {
    if (intValue >= 32 && intValue2 >= 32) {
      return (Character.toUpperCase((int) intValue) == Character.toUpperCase((int) intValue2));
    } else {
      return (intValue == intValue2);
    }
  }

  private boolean matchesProtectedCharSeque(ProtectedCharSequence other, int length) {
    if ((long) this.chars.length < length || (long) other.getInt() < length) {
      return false;
    }
    for (int index = 0; index < length; index++) {
      char left = this.getChar(index);
      char right = other.getChar(index);
      if (left != right) {
        left = Character.toUpperCase(left);
        right = Character.toUpperCase(right);
        if (left != right && Character.toLowerCase(left) != Character.toLowerCase(right)) {
          return false;
        }
      }
    }
    return true;
  }

  private boolean matchesProtectedString(ProtectedString other, int offset) {
    if (offset < 0 || offset > this.chars.length - other.chars.length) {
      return false;
    }
    for (int index = 0; index < other.chars.length; index++) {
      if (this.getChar(offset + index) != other.getChar(index)) {
        return false;
      }
    }
    return true;
  }

  public final boolean supportsString(String prefix) {
    if (prefix.length() > this.chars.length) {
      return false;
    }
    for (int index = 0; index < prefix.length(); index++) {
      if (this.getChar(index) != prefix.charAt(index)) {
        return false;
      }
    }
    return true;
  }

  public final boolean supportsProtectedString(ProtectedString other) {
    return this.matchesProtectedString(other, 0);
  }

  public final boolean containsProtectedString(ProtectedString other) {
    return this.matchesProtectedString(other, this.chars.length - other.chars.length);
  }

  @Override
  public int hashCode() {
    int index2 = this.index;
    if (this.index == 0 && this.chars.length > 0) {
      for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
        index2 = index2 * 31 + this.getChar(charIndex);
      }

      this.index = index2;
    }

    return index2;
  }

  public final int readInt() {
    int index2 = this.index;
    if (this.index == 0 && this.chars.length > 0) {
      for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
        index2 = index2 * 31 + this.getChar(charIndex);
      }

      this.index = index2;
    }

    return index2;
  }

  public final int fromInt(int intValue) {
    return this.createInt(intValue, 0);
  }

  public final int createInt(int intValue, int count) {
    int charsLength = this.chars.length;
    if (count < 0) {
      count = 0;
    } else if (count >= charsLength) {
      return -1;
    }

    if (intValue >= 65536) {
      return this.computeInt(intValue, count);
    } else {
      while (count < charsLength) {
        if (this.getChar(count) == intValue) {
          return count;
        }

        count++;
      }

      return -1;
    }
  }

  private int computeInt(int intValue, int count) {
    if (Character.isValidCodePoint(intValue)) {
      char character = Character.highSurrogate(intValue);
      char character2 = Character.lowSurrogate(intValue);
      int difference = this.chars.length - 1;

      while (count < difference) {
        if (this.getChar(count) == character && this.getChar(count + 1) == character2) {
          return count;
        }

        count++;
      }
    }

    return -1;
  }

  public final int parseInt(int intValue) {
    int difference = this.chars.length - 1;
    int intValue2 = intValue;
    ProtectedString text = this;
    if (intValue < 65536) {
      for (int index2 = Math.min(difference, this.chars.length - 1); index2 >= 0; index2 += -1) {
        if (text.getChar(index2) == intValue2) {
          return index2;
        }
      }
    } else if (Character.isValidCodePoint(intValue)) {
      char character = Character.highSurrogate(intValue);
      char character2 = Character.lowSurrogate(intValue);

      for (int index3 = Math.min(difference, this.chars.length - 2); index3 >= 0; index3 += -1) {
        if (text.getChar(index3) == character && text.getChar(index3 + 1) == character2) {
          return index3;
        }
      }
    }

    return -1;
  }

  public final int getInt(ProtectedString text) {
    return this.createInt(text, 0);
  }

  public final int createInt(ProtectedString text, int intValue) {
    return createInt(this, this.chars.length, text, text.getInt(), intValue);
  }

  public static int createInt(ProtectedStringBuilder builder, int intValue, ProtectedString text) {
    return createInt(builder, intValue, text, text.getInt(), 0);
  }

  private static int createInt(
      ProtectedCharSequence text, int intValue, ProtectedString text2, int intValue2, int count) {
    if (count >= intValue) {
      return intValue2 == 0 ? intValue : -1;
    } else {
      if (count < 0) {
        count = 0;
      }

      if (intValue2 == 0) {
        return count;
      } else {
        char character = text2.getChar(0);

        for (int index2 = 0 + (intValue - intValue2); count <= index2; count++) {
          if (text.getChar(count) != character) {
            do {
              count++;
            } while (count <= index2 && text.getChar(count) != character);
          }

          if (count <= index2) {
            int count2;
            int difference = (count2 = count + 1) + intValue2 - 1;

            for (int index3 = 1;
                count2 < difference && text.getChar(count2) == text2.getChar(index3);
                index3++) {
              count2++;
            }

            if (count2 == difference) {
              return count;
            }
          }
        }

        return -1;
      }
    }
  }

  public final boolean matchesCharArray(char[] characters) {
    if (characters == null) {
      return false;
    } else if (characters.length != this.getInt()) {
      return false;
    } else {
      for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
        char upperCase = Character.toUpperCase(characters[characterIndex]);
        char upperCase2 = Character.toUpperCase(this.getChar(characterIndex));
        if (upperCase != upperCase2) {
          return false;
        }
      }

      return true;
    }
  }

  public final boolean containsString(String other) {
    return (other != null
        && other.length() == this.chars.length
        && this.matchesString(other, this.chars.length));
  }

  public final boolean checkProtectedString(ProtectedString other) {
    return (other != null
        && other.getInt() == this.chars.length
        && this.matchesProtectedCharSeque(other, this.chars.length));
  }

  public final int getInt(char character) {
    int count = this.chars.length;
    int count2 = 0;

    for (int index2 = 0; index2 < count; index2++) {
      if (this.getChar(index2) == character) {
        count2++;
      }
    }

    return count2;
  }

  public final boolean checkString(String text) {
    int count;
    if ((count = this.chars.length) != text.length()) {
      return false;
    } else {
      for (int index2 = 0; index2 < count; index2++) {
        if (this.getChar(index2) != text.charAt(index2)) {
          return false;
        }
      }

      return true;
    }
  }

  @Override
  public boolean matchesProtectedCharSeque(ProtectedCharSequence text) {
    if (this == text) {
      return true;
    } else if (text == null) {
      return false;
    } else {
      int count;
      if ((count = this.chars.length) != text.getInt()) {
        return false;
      } else {
        for (int index2 = 0; index2 < count; index2++) {
          if (this.getChar(index2) != text.getChar(index2)) {
            return false;
          }
        }

        return true;
      }
    }
  }

  public final int getInt(String text) {
    int charsLength = this.chars.length;
    int length = text.length();
    return createInt(this, charsLength, text, length, 0);
  }

  public static int createInt(
      ProtectedStringBuilder builder, int intValue, String text, int intValue2) {
    int length = text.length();
    return createInt(builder, intValue, text, length, intValue2);
  }

  private static int createInt(
      ProtectedCharSequence text, int intValue, String text2, int intValue2, int count) {
    if (count >= intValue) {
      return intValue2 == 0 ? intValue : -1;
    } else {
      if (count < 0) {
        count = 0;
      }

      if (intValue2 == 0) {
        return count;
      } else {
        char character = text2.charAt(0);

        for (int index2 = 0 + (intValue - intValue2); count <= index2; count++) {
          if (text.getChar(count) != character) {
            do {
              count++;
            } while (count <= index2 && text.getChar(count) != character);
          }

          if (count <= index2) {
            int count2;
            int difference = (count2 = count + 1) + intValue2 - 1;

            for (int index3 = 1;
                count2 < difference && text.getChar(count2) == text2.charAt(index3);
                index3++) {
              count2++;
            }

            if (count2 == difference) {
              return count;
            }
          }
        }

        return -1;
      }
    }
  }

  public final int findInt(ProtectedString target) {
    int lastStart = this.chars.length - target.getInt();
    if (target.getInt() == 0) {
      return this.chars.length;
    }
    for (int start = lastStart; start >= 0; start--) {
      int index = 0;
      while (index < target.getInt() && this.getChar(start + index) == target.getChar(index)) {
        index++;
      }
      if (index == target.getInt()) {
        return start;
      }
    }
    return -1;
  }

  public final ProtectedString append() {
    char[] characters = new char[this.chars.length];
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] =
          (char)
              (Character.toLowerCase(chars3[characterIndex] ^ chars22[characterIndex])
                  ^ chars22[characterIndex]);
    }

    char[] chars23 = this.chars2;
    return new ProtectedString(characters, chars23);
  }

  public final ProtectedString configure() {
    char[] characters = new char[this.chars.length];
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] =
          (char)
              (Character.toUpperCase(chars3[characterIndex] ^ chars22[characterIndex])
                  ^ chars22[characterIndex]);
    }

    char[] chars23 = this.chars2;
    return new ProtectedString(characters, chars23);
  }

  @Override
  public final ProtectedString getProtectedCharSeque(int start) {
    return this.withInt(start);
  }

  public final ProtectedString withInt(int intValue) {
    if (intValue < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue);
    } else {
      int intValue2;
      if ((intValue2 = this.chars.length - intValue) < 0) {
        throw new StringIndexOutOfBoundsClientException(intValue2);
      } else if (intValue == 0) {
        return this;
      } else {
        char[] chars22 = this.chars2;
        char[] chars3 = this.chars;
        return new ProtectedString(chars3, chars22, intValue, intValue2);
      }
    }
  }

  public final ProtectedString append(int intValue, int charIndex) {
    if (intValue < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue);
    } else if (charIndex > this.chars.length) {
      throw new StringIndexOutOfBoundsClientException(charIndex);
    } else {
      int intValue2;
      if ((intValue2 = charIndex - intValue) < 0) {
        throw new StringIndexOutOfBoundsClientException(intValue2);
      } else if (intValue == 0 && charIndex == this.chars.length) {
        return this;
      } else {
        char[] chars22 = this.chars2;
        char[] chars3 = this.chars;
        return new ProtectedString(chars3, chars22, intValue, intValue2);
      }
    }
  }

  public final ProtectedString append(ProtectedString text, ProtectedString text2) {
    if (text != null && text2 != null && !text.isValid()) {
      ProtectedString text3 = this;

      int intValue;
      while ((intValue = text3.createInt(text, 0)) >= 0) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder(text3.append(0, intValue)))
            .appendProtectedCharSeque(text2);
        builder.appendProtectedCharSeque(text3.withInt(intValue + text.getInt()));
        text3 = builder.getProtectedString();
      }

      return text3;
    } else {
      return this;
    }
  }

  public final ProtectedString append(char character, char character2) {
    if (character != character2) {
      int length = this.chars.length;
      int characterIndex = -1;
      char[] chars3 = this.chars;

      do {
        characterIndex++;
      } while (characterIndex < length && this.getChar(characterIndex) != character);

      if (characterIndex < length) {
        char[] characters = new char[length];

        for (int characterIndex2 = 0; characterIndex2 < characterIndex; characterIndex2++) {
          characters[characterIndex2] = chars3[characterIndex2];
        }

        for (; characterIndex < length; characterIndex++) {
          if (this.getChar(characterIndex) == character) {
            characters[characterIndex] = (char) (character2 ^ this.chars2[characterIndex]);
          } else {
            characters[characterIndex] = chars3[characterIndex];
          }
        }

        char[] chars22 = this.chars2;
        return new ProtectedString(characters, chars22);
      }
    }

    return this;
  }

  public final boolean isValidProtectedString(ProtectedString text) {
    return (this.createInt(text, 0) >= 0);
  }

  public final boolean matchesChar(char character) {
    return (this.createInt(character, 0) >= 0);
  }

  public final boolean isValidString(String text) {
    return (this.getInt(text) >= 0);
  }

  public final ProtectedString build() {
    int charIndex = this.chars.length;
    int count = 0;

    while (count < charIndex && this.getChar(count) <= ' ') {
      count++;
    }

    while (count < charIndex && this.getChar(charIndex - 1) <= ' ') {
      charIndex += -1;
    }

    return count <= 0 && charIndex >= this.chars.length ? this : this.append(count, charIndex);
  }

  @Override
  public String toString() {
    return this.getString();
  }

  @Override
  public String readString() {
    return this.buildString();
  }

  public final String buildString() {
    int count;
    char[] characters = new char[count = this.chars.length];
    if (this.kind < 0) {
      for (int characterIndex = 0; characterIndex < count; characterIndex++) {
        characters[characterIndex] = this.chars[characterIndex];
      }
    } else {
      for (int characterIndex2 = 0; characterIndex2 < count; characterIndex2++) {
        characters[characterIndex2] = this.getChar(characterIndex2);
      }
    }

    String string = new String(characters);

    for (int characterIndex3 = 0; characterIndex3 < count; characterIndex3++) {
      characters[characterIndex3] = 0;
    }

    return string;
  }

  public static ProtectedString getProtectedString(char character) {
    char[] characters = new char[] {character};
    char[] characters2;
    StringCodec.applyCharArray(characters2 = new char[1], character * 31);
    characters[0] ^= characters2[0];
    return new ProtectedString(characters, characters2);
  }

  public static ProtectedString getProtectedString(int intValue) {
    int length;
    char[] characters = new char[length = StringCodec.findInt(intValue)];
    char[] characters2;
    StringCodec.applyCharArray(characters2 = new char[length], intValue * 31);
    StringCodec.applyInt(intValue, length, characters);

    for (int characterIndex = 0; characterIndex < length; characterIndex++) {
      characters[characterIndex] ^= characters2[characterIndex];
    }

    return new ProtectedString(characters, characters2);
  }

  public static ProtectedString getProtectedString(long longValue) {
    int length;
    char[] characters = new char[length = StringCodec.fromLong(longValue)];
    char[] characters2;
    StringCodec.applyCharArray(characters2 = new char[length], (int) (longValue * 31L));
    StringCodec.applyLong(longValue, length, characters);

    for (int characterIndex = 0; characterIndex < length; characterIndex++) {
      characters[characterIndex] ^= characters2[characterIndex];
    }

    return new ProtectedString(characters, characters2);
  }

  public static ProtectedString getProtectedString(float floatValue) {
    StringBuilder stringBuilder;
    (stringBuilder = StringCodec.getStringBuilder()).append(floatValue);
    int length;
    char[] characters = new char[length = stringBuilder.length()];
    char[] characters2;
    StringCodec.applyCharArray(
        characters2 = new char[length], Float.floatToRawIntBits(floatValue) * 31);
    stringBuilder.getChars(0, stringBuilder.length(), characters, 0);

    for (int characterIndex = 0; characterIndex < length; characterIndex++) {
      characters[characterIndex] ^= characters2[characterIndex];
    }

    stringBuilder.append(1.0F);
    stringBuilder.setLength(0);
    stringBuilder.append(StringCodec.CHARS);
    stringBuilder.setLength(0);
    return new ProtectedString(characters, characters2);
  }

  public static ProtectedString getProtectedString(double doubleValue) {
    StringBuilder stringBuilder;
    (stringBuilder = StringCodec.getStringBuilder()).append(doubleValue);
    int length;
    char[] characters = new char[length = stringBuilder.length()];
    char[] characters2;
    StringCodec.applyCharArray(
        characters2 = new char[length], (int) (Double.doubleToRawLongBits(doubleValue) * 31L));
    stringBuilder.getChars(0, stringBuilder.length(), characters, 0);

    for (int characterIndex = 0; characterIndex < length; characterIndex++) {
      characters[characterIndex] ^= characters2[characterIndex];
    }

    stringBuilder.append(1.0);
    stringBuilder.setLength(0);
    stringBuilder.append(StringCodec.CHARS);
    stringBuilder.setLength(0);
    return new ProtectedString(characters, characters2);
  }

  public ProtectedString appendInt(int intValue) {
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    StringCodec.applyCharArray(chars3, chars22, intValue);
    return this;
  }

  @Override
  public String getString() {
    return new String(this.chars);
  }

  public final ProtectedTextMatcher getProtectedTextMatch() {
    return new ProtectedTextMatcher(this);
  }

  @Override
  public ProtectedCharSequence createProtectedCharSeque(int intValue, int intValue2) {
    return this.append(intValue, intValue2);
  }

  public final int fromProtectedString(ProtectedString text) {
    int charsLength = this.chars.length;
    int charsLength2 = text.chars.length;
    int count = Math.min(charsLength, charsLength2);

    for (int index2 = 0; index2 < count; index2++) {
      char character = this.getChar(index2);
      char character2 = text.getChar(index2);
      if (character != character2) {
        return character - character2;
      }
    }

    return charsLength - charsLength2;
  }

  public final boolean isValid() {
    return (this.chars.length == 0);
  }

  public final long getLong() {
    long[] longs = (long[]) UnsafeMemory.getLongs();
    long longValue = -4953706369002393500L;
    int count = this.chars.length;

    for (int index2 = 0; index2 < count; index2++) {
      byte byteValue = (byte) (this.getChar(index2) >> '\b');
      byte byteValue2 = (byte) this.getChar(index2);
      longValue =
          (longValue * 7664345821815920749L ^ longs[byteValue & 255]) * 7664345821815920749L
              ^ longs[byteValue2 & 255];
    }

    return longValue;
  }

  @Override
  public ProtectedString getProtectedString() {
    return this;
  }

  @Override
  public ProtectedString getProtectedString3() {
    return this.getProtectedString();
  }

  @Override
  public ProtectedString readProtectedString() {
    return this;
  }

  @Override
  public ProtectedString buildProtectedString() {
    return this;
  }

  @Override
  public ProtectedString createProtectedString() {
    return this;
  }

  @Override
  public ProtectedString computeProtectedString() {
    return this;
  }

  @Override
  public ProtectedString getProtectedString2() {
    return this;
  }

  public static EncodedProtectedString createEncodedProtectedSt(
      ByteSlice byteSlice, int count, int length, byte kind2) {
    int index2 = StringCodec.getInt();
    int count2 = length;
    char[] characters = new char[length];
    char[] characters2 = new char[length];
    int intValue = 0;
    StringCodec.applyCharArray(characters2, index2);

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      char character =
          (char) ((byte) (~byteSlice.getByte(count++)) & 255 ^ characters2[characterIndex]);
      characters[characterIndex] = character;
      intValue = intValue * 31 + character;
    }

    double doubleValue;
    int intValue2;
    if ((intValue2 = (int) (doubleValue = (count = (kind2 = (byte) (kind2 & 63)) / 8 * 6) / 8.0))
        == 1) {
      int intValue3 = (int) (doubleValue * 5.0);

      for (int characterIndex2 = 0; characterIndex2 < count2; characterIndex2++) {
        characters[characterIndex2] = (char) (characters[characterIndex2] + intValue3);
      }

      index2 -= intValue2;
    } else if (intValue2 == 2) {
      int intValue4 = (int) (doubleValue * 3.0);

      for (int characterIndex3 = 0; characterIndex3 < count2; characterIndex3++) {
        characters[characterIndex3] = (char) (characters[characterIndex3] - intValue4);
      }

      index2 += intValue2;
    } else if (intValue2 == 3) {
      for (int characterIndex4 = 0; characterIndex4 < count2; characterIndex4++) {
        characters[characterIndex4] = (char) (characters[characterIndex4] ^ 255);
      }

      index2 = ~index2;
    } else if (intValue2 == 4) {
      for (int characterIndex5 = 0; characterIndex5 < count2; characterIndex5++) {
        characters[characterIndex5] = (char) ((characters[characterIndex5] ^ 255) + count);
      }

      index2 = -index2;
    } else if (intValue2 == 5) {
      for (int characterIndex6 = 0; characterIndex6 < count2; characterIndex6++) {
        characters[characterIndex6] = (char) (characters[characterIndex6] - count ^ 255);
      }

      index2 = -index2 + kind2;
    } else {
      for (int characterIndex7 = 0; characterIndex7 < count2; characterIndex7++) {
        characters[characterIndex7] = (char) (characters[characterIndex7] ^ kind2);
      }

      index2 += kind2;
    }

    StringCodec.applyCharArray(characters2, intValue);
    EncodedProtectedString encodedProtectedSt;
    (encodedProtectedSt = new EncodedProtectedString(characters, characters2)).index = index2;
    encodedProtectedSt.kind = kind2;
    return encodedProtectedSt;
  }

  public static EncodedProtectedString computeEncodedProtectedSt(
      ByteSlice byteSlice, int count, int intValue, byte kind2) {
    int index2 = StringCodec.getInt();
    int length;
    char[] characters = new char[length = intValue / 2];
    char[] characters2 = new char[length];
    int intValue2 = 0;
    StringCodec.applyCharArray(characters2, index2);

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      int intValue3 = (byte) (~byteSlice.getByte(count++)) & 255;
      int intValue4 = (byte) (~byteSlice.getByte(count++)) & 255;
      char character = (char) ((intValue3 << 8 | intValue4) ^ characters2[characterIndex]);
      characters[characterIndex] = character;
      intValue2 = intValue2 * 31 + character;
    }

    int intValue5;
    double doubleValue;
    if ((intValue5 = (int) (doubleValue = (count = (kind2 = (byte) (kind2 & 63)) / 8 * 6) / 8.0))
        == 1) {
      int intValue6 = (int) (doubleValue * 5.0);

      for (int characterIndex2 = 0; characterIndex2 < length; characterIndex2++) {
        characters[characterIndex2] = (char) (characters[characterIndex2] + intValue6);
      }

      index2 -= intValue5;
    } else if (intValue5 == 2) {
      int intValue7 = (int) (doubleValue * 3.0);

      for (int characterIndex3 = 0; characterIndex3 < length; characterIndex3++) {
        characters[characterIndex3] = (char) (characters[characterIndex3] - intValue7);
      }

      index2 += intValue5;
    } else if (intValue5 == 3) {
      for (int characterIndex4 = 0; characterIndex4 < length; characterIndex4++) {
        characters[characterIndex4] = (char) (characters[characterIndex4] ^ 255);
      }

      index2 = ~index2;
    } else if (intValue5 == 4) {
      for (int characterIndex5 = 0; characterIndex5 < length; characterIndex5++) {
        characters[characterIndex5] = (char) ((characters[characterIndex5] ^ 255) + count);
      }

      index2 = -index2;
    } else if (intValue5 == 5) {
      for (int characterIndex6 = 0; characterIndex6 < length; characterIndex6++) {
        characters[characterIndex6] = (char) (characters[characterIndex6] - count ^ 255);
      }

      index2 = -index2 + kind2;
    } else {
      for (int characterIndex7 = 0; characterIndex7 < length; characterIndex7++) {
        characters[characterIndex7] = (char) (characters[characterIndex7] ^ kind2);
      }

      index2 += kind2;
    }

    StringCodec.applyCharArray(characters2, intValue2);
    EncodedProtectedString encodedProtectedSt;
    (encodedProtectedSt = new EncodedProtectedString(characters, characters2)).index = index2;
    encodedProtectedSt.kind = kind2;
    return encodedProtectedSt;
  }

  public static int createInt(char character, char character2) {
    return (character << 10) + character2 + -56613888;
  }

  public static boolean supportsChar(char character) {
    return (character >= '\ud800' && character < '\udc00');
  }

  public static boolean containsChar(char character) {
    return (character >= '\udc00' && character < '\ue000');
  }
}
