package com.doomsdayclient.text;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

public class ByteSlice {
  private int index;
  private int count;
  private int size;
  private int length;
  private int capacity;
  private byte[] bytes;

  public ByteSlice(byte[] bytes2) {
    this(bytes2, 0, bytes2.length);
  }

  public ByteSlice(byte[] bytes2, int index2, int size2) {
    this.bytes = bytes2;
    this.index = index2;
    this.size = size2;
    this.count = index2 + size2;
    this.length = index2;
    this.capacity = index2;
  }

  private void setInt(int intValue) {
    throw new ClientRuntimeException(
        new ProtectedStringBuilder()
            .appendInt(intValue)
            .appendProtectedCharSeque(StringTable.STR_OUT_OF)
            .appendInt(this.index)
            .appendChar(',')
            .appendInt(this.count)
            .appendChar(']'));
  }

  public final int getSize() {
    return this.size;
  }

  public final void applyInt(int intValue) {
    this.capacity = this.index + intValue;
  }

  public final int getInt() {
    return this.capacity - this.index;
  }

  public final int readInt() {
    return this.length - this.index;
  }

  public final int buildInt() {
    return this.bytes[this.capacity++] & 0xFF;
  }

  public final byte getByte(int intValue) {
    return this.bytes[this.index + intValue];
  }

  public final byte[] getByteArray() {
    return Arrays.copyOfRange(this.bytes, this.index, this.index + this.size);
  }

  public final int createInt() {
    return 0 | (this.bytes[this.capacity++] & 0xFF) << 8 | this.bytes[this.capacity++] & 0xFF;
  }

  public final int getInt(int byteIndex) {
    byteIndex += this.index;
    return 0 | (this.bytes[byteIndex] & 0xFF) << 8 | this.bytes[byteIndex + 1] & 0xFF;
  }

  public final int computeInt() {
    return 0
        | (this.bytes[this.capacity++] & 0xFF) << 24
        | (this.bytes[this.capacity++] & 0xFF) << 16
        | (this.bytes[this.capacity++] & 0xFF) << 8
        | this.bytes[this.capacity++] & 0xFF;
  }

  public final int findInt(int byteIndex) {
    byteIndex += this.index;
    return 0
        | (this.bytes[byteIndex] & 0xFF) << 24
        | (this.bytes[byteIndex + 1] & 0xFF) << 16
        | (this.bytes[byteIndex + 2] & 0xFF) << 8
        | this.bytes[byteIndex + 3] & 0xFF;
  }

  public final int getInt2() {
    return 0
        | (this.bytes[this.capacity++] & 0xFF) << 16
        | (this.bytes[this.capacity++] & 0xFF) << 8
        | this.bytes[this.capacity++] & 0xFF;
  }

  public final int fromInt(int byteIndex) {
    byteIndex += this.index;
    return 0
        | (this.bytes[byteIndex] & 0xFF) << 16
        | (this.bytes[byteIndex + 1] & 0xFF) << 8
        | this.bytes[byteIndex + 2] & 0xFF;
  }

  public final void setByteArray(byte[] byteArray) {
    for (int byteIndex = 0; byteIndex < byteArray.length; byteIndex++) {
      byteArray[byteIndex] = this.bytes[this.capacity++];
    }
  }

  public final ProtectedString getProtectedString() {
    int intValue = this.buildInt();
    if (this.capacity + intValue > this.count) {
      this.setInt(this.capacity + intValue);
      return null;
    } else {
      ProtectedString text = new ProtectedString(this.bytes, this.capacity, intValue);
      this.capacity += intValue;
      return text;
    }
  }

  public final int parseInt(int intValue) {
    int count2 = intValue + this.index;

    while (this.bytes[count2++] != 0) {}

    return count2 - intValue - 1 - this.index;
  }

  public final void update() {
    for (int byteIndex = this.index; byteIndex < this.count; byteIndex++) {
      this.bytes[byteIndex] = 0;
    }

    this.capacity = this.index;
    this.length = this.index;
  }

  public final void onInt(int intValue) {
    if (this.capacity + intValue > this.count) {
      this.setInt(this.capacity + intValue);
    }

    this.capacity += intValue;
  }

  private static char[] createCharArray(char[] characters, int intValue) {
    char[] characters2 = Arrays.copyOf(characters, intValue);
    Arrays.fill(characters, '\u0000');
    return characters2;
  }

  public final char[] createCharArray(int offset, int length) {
    int start = this.index + offset;
    for (int index = start; index < start + length; index++) {
      if (this.bytes[index] < 0) {
        return this.createCharArray(UnsafeMemory.charset, offset, length);
      }
    }
    char[] characters = new char[length];
    for (int index = 0; index < length; index++) {
      characters[index] = (char) this.bytes[start + index];
    }
    return characters;
  }

  private char[] createCharArray(Charset charset, int intValue, int doubleValue) {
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

      ByteBuffer buffer = ByteBuffer.wrap(this.bytes, this.index + intValue, doubleValue);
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

  public final ByteSlice append(int intValue, int intValue2) {
    return new ByteSlice(this.bytes, this.index + intValue, intValue2);
  }
}
