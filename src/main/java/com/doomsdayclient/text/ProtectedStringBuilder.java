package com.doomsdayclient.text;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ProtectedStringBuilder implements ProtectedCharSequence, CallMarker {
  private char[] chars;
  private char[] chars2;
  private int index;
  private int count;
  private boolean enabled;

  public ProtectedStringBuilder() {
    int index2 = StringCodec.getInt();
    this.chars = new char[32];
    this.chars2 = new char[32];
    StringCodec.applyCharArray(this.chars2, index2);
    this.index = index2;
  }

  public ProtectedStringBuilder(ProtectedCharSequence text) {
    int index2 = StringCodec.getInt();
    int length = text.getInt();
    this.chars = new char[length];
    this.chars2 = new char[length];
    StringCodec.applyCharArray(this.chars2, index2);
    this.index = index2;
    this.appendProtectedCharSeque(text);
  }

  public ProtectedStringBuilder(String text) {
    int index2 = StringCodec.getInt();
    int length = text.length();
    this.chars = new char[length];
    this.chars2 = new char[length];
    StringCodec.applyCharArray(this.chars2, index2);
    this.index = index2;
    this.appendString(text);
  }

  public ProtectedStringBuilder(int index2) {
    this.chars = new char[index2];
    this.chars2 = new char[index2];
    index2 = StringCodec.getInt();
    StringCodec.applyCharArray(this.chars2, index2);
    this.index = index2;
  }

  @Override
  public final int getInt() {
    return this.count;
  }

  private void setInt(int intValue) {
    if (intValue - this.chars.length > 0) {
      int maxValue;
      if ((maxValue = (this.chars.length << 1) + 2) - intValue < 0) {
        maxValue = intValue;
      }

      if (maxValue < 0) {
        if (intValue < 0) {
          throw new OutOfMemoryError();
        }

        maxValue = Integer.MAX_VALUE;
      }

      char[] chars22 = this.chars;
      this.chars = WindowsEnvironmentKeys.createCharArray(this.chars, maxValue);
      StringCodec.setCharArray(chars22);
      chars22 = this.chars2;
      this.chars2 = new char[this.chars.length];
      StringCodec.applyCharArray(this.chars2, this.index);
      StringCodec.setCharArray(chars22);
    }
  }

  public final void update() {
    this.setInt(0);
    if (this.count < 0) {
      StringCodec.updateCharArray(this.chars, this.count);
    }

    this.count = 0;
  }

  @Override
  public final char getChar(int charIndex) {
    return (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
  }

  @Override
  public final int getInt(int charIndex) {
    char character;
    if (ProtectedString.supportsChar(character = this.getChar(charIndex))) {
      charIndex++;
      char character2;
      if (charIndex < this.chars.length
          && ProtectedString.containsChar(character2 = this.getChar(charIndex))) {
        return ProtectedString.createInt(character, character2);
      }
    }

    return character;
  }

  private ProtectedStringBuilder append() {
    int count2 = this.count;
    this.setInt(count2 + 4);
    char[] chars3 = this.chars;
    this.chars[count2++] = 'n';
    chars3[count2++] = 'u';
    chars3[count2++] = 'l';
    chars3[count2++] = 'l';
    this.count = count2;

    for (int charIndex = this.count - 4; charIndex < this.count; charIndex++) {
      chars3[charIndex] ^= this.chars2[charIndex];
    }

    return this;
  }

  public final ProtectedStringBuilder appendFastArrayList(FastArrayList fastArrayList) {
    if (fastArrayList.getIndex() == 0) {
      this.appendString("[]");
      return this;
    } else {
      this.appendChar('[');

      for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
        if (fastArrayList.getObject(index2) instanceof CallMarker) {
          ((CallMarker) fastArrayList.getObject(index2)).setProtectedStringBui(this);
        } else {
          this.withObject(fastArrayList.getObject(index2));
        }

        if (index2 == fastArrayList.getIndex() - 1) {
          this.appendChar(']');
        } else {
          this.appendString(", ");
        }
      }

      return this;
    }
  }

  public final ProtectedStringBuilder configure() {
    this.enabled = true;
    return this;
  }

  public final ProtectedStringBuilder appendObject(Object object) {
    Class<?> objectClass = object.getClass();
    return this.appendString(Reflector.constructorInvoker.findString(objectClass));
  }

  public final ProtectedStringBuilder appendClassRef(Class type) {
    return this.appendString(Reflector.constructorInvoker.findString(type));
  }

  public final ProtectedStringBuilder withObject(Object exception) {
    if (exception instanceof Throwable) {
      return this.appendString(((Throwable) exception).getMessage());
    } else {
      return exception instanceof CallMarker
          ? this.appendCallMarker((CallMarker) exception)
          : this.appendString(String.valueOf(exception));
    }
  }

  public final ProtectedStringBuilder appendObject2(Object value) {
    this.appendString(String.valueOf(value));
    return this.appendChar('\n');
  }

  public final ProtectedStringBuilder appendCallMarker(CallMarker callMarker) {
    callMarker.setProtectedStringBui(this);
    return this;
  }

  public final ProtectedStringBuilder appendString(String text) {
    if (text == null) {
      return this.append();
    } else {
      int length = text.length();
      this.setInt(this.count + length);
      text.getChars(0, length, this.chars, this.count);

      for (int charIndex = this.count; charIndex < this.count + length; charIndex++) {
        this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
      }

      this.count += length;
      return this;
    }
  }

  public final ProtectedStringBuilder appendLong(long longValue) {
    long longValue2;
    long quotient = (longValue2 = longValue / 1000L) / 3600L;
    long quotient2 = longValue2 % 3600L / 60L;
    long remainder = longValue2 % 60L;
    if (quotient > 0L) {
      if (quotient < 10L) {
        this.appendChar('0');
      }

      this.withLong(quotient);
      this.appendChar(':');
    }

    if (quotient2 < 10L) {
      this.appendChar('0');
    }

    this.withLong(quotient2);
    this.appendChar(':');
    if (remainder < 10L) {
      this.appendChar('0');
    }

    this.withLong(remainder);
    return this;
  }

  public final ProtectedStringBuilder append(ProtectedCharSequence text, int charIndex) {
    if (text == null) {
      return this.append();
    } else {
      int intValue = charIndex;
      this.setInt(this.count + charIndex);
      charIndex = this.count;

      for (int index2 = 0; charIndex < this.count + intValue; index2++) {
        this.chars[charIndex] = (char) (text.getChar(index2) ^ this.chars2[charIndex]);
        charIndex++;
      }

      this.count += intValue;
      return this;
    }
  }

  public final ProtectedStringBuilder appendProtectedCharSeque(ProtectedCharSequence text) {
    if (text == null) {
      return this.append();
    } else {
      int intValue = text.getInt();
      this.setInt(this.count + intValue);
      int charIndex = this.count;

      for (int index2 = 0; charIndex < this.count + intValue; index2++) {
        this.chars[charIndex] = (char) (text.getChar(index2) ^ this.chars2[charIndex]);
        charIndex++;
      }

      this.count += intValue;
      return this;
    }
  }

  public final ProtectedStringBuilder withProtectedCharSeque(ProtectedCharSequence text) {
    this.appendProtectedCharSeque(text);
    return this.appendChar('\n');
  }

  public final ProtectedStringBuilder append(char[] characters, int characterIndex, int intValue) {
    if (intValue > 0) {
      this.setInt(this.count + intValue);
    }

    int charIndex = this.count;

    while (charIndex < this.count + intValue) {
      this.chars[charIndex] = (char) (this.chars2[charIndex] ^ characters[characterIndex]);
      charIndex++;
      characterIndex++;
    }

    this.count += intValue;
    return this;
  }

  public final ProtectedStringBuilder appendBoolean(boolean flag) {
    if (flag) {
      this.setInt(this.count + 4);
      this.chars[this.count++] = 't';
      this.chars[this.count++] = 'r';
      this.chars[this.count++] = 'u';
      this.chars[this.count++] = 'e';

      for (int charIndex = this.count - 4; charIndex < this.count; charIndex++) {
        this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
      }
    } else {
      this.setInt(this.count + 5);
      this.chars[this.count++] = 'f';
      this.chars[this.count++] = 'a';
      this.chars[this.count++] = 'l';
      this.chars[this.count++] = 's';
      this.chars[this.count++] = 'e';

      for (int charIndex2 = this.count - 5; charIndex2 < this.count; charIndex2++) {
        this.chars[charIndex2] = (char) (this.chars[charIndex2] ^ this.chars2[charIndex2]);
      }
    }

    return this;
  }

  public final ProtectedStringBuilder appendChar(char character) {
    this.setInt(this.count + 1);
    this.chars[this.count] = (char) (character ^ this.chars2[this.count]);
    this.count++;
    return this;
  }

  public final ProtectedStringBuilder appendInt(int intValue) {
    int count2 = StringCodec.findInt(intValue);
    count2 = this.count + count2;
    this.setInt(count2);
    StringCodec.applyInt(intValue, count2, this.chars);

    for (int charIndex = this.count; charIndex < count2; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }

    this.count = count2;
    return this;
  }

  public final ProtectedStringBuilder withLong(long longValue) {
    int count2 = StringCodec.fromLong(longValue);
    count2 = this.count + count2;
    this.setInt(count2);
    StringCodec.applyLong(longValue, count2, this.chars);

    for (int charIndex = this.count; charIndex < count2; charIndex++) {
      this.chars[charIndex] = (char) (this.chars[charIndex] ^ this.chars2[charIndex]);
    }

    this.count = count2;
    return this;
  }

  public final ProtectedStringBuilder appendFloat(float floatValue) {
    StringBuilder stringBuilder;
    (stringBuilder = StringCodec.getStringBuilder()).append(floatValue);
    int count2 = stringBuilder.length();
    this.setInt(this.count + count2);
    stringBuilder.getChars(0, stringBuilder.length(), this.chars, this.count);

    for (int index2 = 0; index2 < count2; index2++) {
      this.chars[index2 + this.count] =
          (char) (this.chars[index2 + this.count] ^ this.chars2[index2 + this.count]);
    }

    stringBuilder.append(1.0F);
    stringBuilder.setLength(0);
    stringBuilder.append(StringCodec.CHARS);
    stringBuilder.setLength(0);
    this.count += count2;
    return this;
  }

  public final ProtectedStringBuilder appendDouble(double doubleValue) {
    StringBuilder stringBuilder;
    (stringBuilder = StringCodec.getStringBuilder()).append(doubleValue);
    int count2 = stringBuilder.length();
    this.setInt(this.count + count2);
    stringBuilder.getChars(0, stringBuilder.length(), this.chars, this.count);

    for (int index2 = 0; index2 < count2; index2++) {
      this.chars[index2 + this.count] =
          (char) (this.chars[index2 + this.count] ^ this.chars2[index2 + this.count]);
    }

    stringBuilder.append(1.0);
    stringBuilder.setLength(0);
    stringBuilder.append(StringCodec.CHARS);
    stringBuilder.setLength(0);
    this.count += count2;
    return this;
  }

  public final ProtectedStringBuilder append(int intValue, int count2) {
    if (intValue < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue);
    } else {
      if (count2 > this.count) {
        count2 = this.count;
      }

      if (intValue > count2) {
        throw new StringIndexOutOfBoundsClientException();
      } else {
        int intValue2;
        if ((intValue2 = count2 - intValue) > 0) {
          int sum = intValue + intValue2;
          int difference = this.count - count2;
          char[] chars22 = this.chars2;
          char[] chars3 = this.chars;
          char[] chars23 = this.chars2;
          char[] chars4 = this.chars;
          StringCodec.applyCharArray(chars4, chars23, sum, chars3, chars22, intValue, difference);
          this.count -= intValue2;
        }

        return this;
      }
    }
  }

  @Override
  public final ProtectedString getProtectedCharSeque(int start) {
    return this.createProtectedString(start, this.count);
  }

  public final ProtectedString createProtectedString(int intValue, int intValue2) {
    if (intValue < 0) {
      throw new StringIndexOutOfBoundsClientException(intValue);
    } else if (intValue2 > this.count) {
      throw new StringIndexOutOfBoundsClientException(intValue2);
    } else if (intValue > intValue2) {
      throw new StringIndexOutOfBoundsClientException(intValue2 - intValue);
    } else {
      int difference = intValue2 - intValue;
      char[] chars22 = this.chars2;
      char[] chars3 = this.chars;
      return new ProtectedString(chars3, chars22, intValue, difference);
    }
  }

  public final ProtectedStringBuilder append(int intValue, ProtectedCharSequence protectedString) {
    if (intValue >= 0 && intValue <= this.getInt()) {
      if (protectedString == null) {
        protectedString = ProtectedString.PROTECTED_STRING;
      }

      int count2 = ((ProtectedCharSequence) protectedString).getInt();
      this.setInt(this.count + count2);
      int sum = intValue + count2;
      int difference = this.count - intValue;
      char[] chars22 = this.chars2;
      char[] chars3 = this.chars;
      char[] chars23 = this.chars2;
      char[] chars4 = this.chars;
      StringCodec.applyCharArray(chars4, chars23, intValue, chars3, chars22, sum, difference);

      for (int index2 = 0; index2 < count2; index2++) {
        this.chars[intValue + index2] =
            (char)
                (((ProtectedCharSequence) protectedString).getChar(index2)
                    ^ this.chars2[intValue + index2]);
      }

      this.count += count2;
      return this;
    } else {
      throw new StringIndexOutOfBoundsClientException(intValue);
    }
  }

  public final ProtectedStringBuilder append(int charIndex, char character) {
    this.setInt(this.count + 1);
    int sum = charIndex + 1;
    int difference = this.count - charIndex;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    char[] chars23 = this.chars2;
    char[] chars4 = this.chars;
    StringCodec.applyCharArray(chars4, chars23, charIndex, chars3, chars22, sum, difference);
    this.chars[charIndex] = (char) (character ^ this.chars2[charIndex]);
    this.count++;
    return this;
  }

  public final int createInt(String text, int intValue) {
    int count2 = this.count;
    return ProtectedString.createInt(this, count2, text, intValue);
  }

  public final int getInt(ProtectedString text) {
    return ProtectedString.createInt(this, this.count, text);
  }

  @Override
  public final boolean matchesProtectedCharSeque(ProtectedCharSequence text) {
    int count2;
    if ((count2 = this.count) != text.getInt()) {
      return false;
    } else {
      for (int index2 = 0; index2 < count2; index2++) {
        if (this.getChar(index2) != text.getChar(index2)) {
          return false;
        }
      }

      return true;
    }
  }

  @Override
  public final boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (!(object instanceof ProtectedStringBuilder other) || this.count != other.count) {
      return false;
    }
    for (int index = 0; index < this.count; index++) {
      if (this.getChar(index) != other.getChar(index)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public final String readString() {
    if (this.enabled) {
      return new String(this.chars2);
    } else {
      char[] characters = new char[this.count];

      for (int characterIndex = 0; characterIndex < this.count; characterIndex++) {
        characters[characterIndex] = this.getChar(characterIndex);
      }

      String text = new String(characters);

      for (int characterIndex2 = 0; characterIndex2 < characters.length; characterIndex2++) {
        characters[characterIndex2] = 0;
      }

      return text;
    }
  }

  @Override
  public final String toString() {
    ProtectedStringBuilder builder = this;
    if (this.enabled) {
      return new String(this.chars);
    } else {
      char[] characters = new char[this.count];

      for (int characterIndex = 0; characterIndex < builder.count; characterIndex++) {
        characters[characterIndex] = builder.getChar(characterIndex);
      }

      String text = new String(characters);

      for (int characterIndex2 = 0; characterIndex2 < characters.length; characterIndex2++) {
        characters[characterIndex2] = 0;
      }

      return text;
    }
  }

  @Override
  public final String getString() {
    return new String(this.chars, 0, this.count);
  }

  @Override
  public final ProtectedString getProtectedString() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final ProtectedString getProtectedString3() {
    return this.getProtectedString();
  }

  @Override
  public final ProtectedString readProtectedString() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final ProtectedString buildProtectedString() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final ProtectedString createProtectedString() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final ProtectedString computeProtectedString() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final ProtectedString getProtectedString2() {
    int count2 = this.count;
    char[] chars22 = this.chars2;
    char[] chars3 = this.chars;
    return new ProtectedString(chars3, chars22, 0, count2);
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    int intValue = protectedStringBui.getInt();
    this.setInt(this.count + intValue);
    int chars2Index = 0;

    for (int charIndex = this.count; chars2Index < intValue; charIndex++) {
      this.chars[charIndex] =
          (char) (protectedStringBui.getChar(chars2Index) ^ this.chars2[chars2Index]);
      chars2Index++;
    }

    this.count += intValue;
  }

  public final ProtectedStringBuilder build() {
    return new ProtectedStringBuilder(this);
  }

  @Override
  public final ProtectedCharSequence createProtectedCharSeque(int intValue, int intValue2) {
    return this.createProtectedString(intValue, intValue2);
  }

  @Override
  public final byte[] getByteArray() {
    return this.getProtectedString().getByteArray();
  }

  public final byte[] readByteArray() {
    byte[] byteValues = new byte[this.getInt()];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      byteValues[byteValueIndex] = (byte) this.getChar(byteValueIndex);
    }

    return byteValues;
  }

  public final ProtectedStringBuilder append2() {
    this.append(0, this.getInt());
    return this;
  }
}
