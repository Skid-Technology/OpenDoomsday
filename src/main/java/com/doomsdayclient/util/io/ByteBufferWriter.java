package com.doomsdayclient.util.io;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientNumberFormatException;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class ByteBufferWriter {
  public byte[] bytes;
  public int index;
  public int count;
  private byte[] bytes2 = new byte[8];

  public ByteBufferWriter() {
    this(32);
  }

  public ByteBufferWriter(byte[] bytes3) {
    this.bytes = bytes3;
  }

  public final int getIndex() {
    return this.index;
  }

  public final byte[] getBytes() {
    return this.bytes;
  }

  public ByteBufferWriter(int length) {
    if (length < 0) {
      throw new ClientIllegalArgumentException(
          new ProtectedStringBuilder(StringTable.STR_NEGATIVE_INITIAL_SIZE).appendInt(length));
    } else {
      this.bytes = new byte[length];
    }
  }

  private void setInt(int intValue) {
    if (intValue - this.bytes.length > 0) {
      int intValue2;
      if ((intValue2 = this.bytes.length << 1) - intValue < 0) {
        intValue2 = intValue;
      }

      if (intValue2 - 2147483639 > 0) {
        if (intValue < 0) {
          throw new OutOfMemoryError();
        }

        intValue2 = intValue > 2147483639 ? Integer.MAX_VALUE : 2147483639;
      }

      byte[] bytes3 = this.bytes;
      this.bytes = WindowsEnvironmentKeys.createByteArray(this.bytes, intValue2);

      for (int byteIndex = 0; byteIndex < bytes3.length; byteIndex++) {
        bytes3[byteIndex] = 0;
      }
    }
  }

  public final void execute() {
    this.setInt(this.index + 16384);
  }

  public final void setDouble(double doubleValue) {
    this.setLong(Double.doubleToLongBits(doubleValue));
  }

  public final void setByteArray(byte[] byteArray) {
    this.setInt(this.index + byteArray.length);

    for (int byteIndex = 0; byteIndex < byteArray.length; byteIndex++) {
      this.bytes[this.index + byteIndex] = byteArray[byteIndex];
    }

    this.index += byteArray.length;
  }

  public final ProtectedString getProtectedString() {
    int intValue = this.readInt();
    ProtectedString text = new ProtectedString(this.bytes, this.count, intValue);
    this.count += intValue;
    return text;
  }

  public final ProtectedString readProtectedString() {
    int intValue = this.createInt();
    ProtectedString text = new ProtectedString(this.bytes, this.count, intValue);
    this.count += intValue;
    return text;
  }

  public final ProtectedString buildProtectedString() {
    int intValue = this.computeInt();
    ProtectedString protectedString = new ProtectedString(this.bytes, this.count, intValue);
    this.count += intValue;
    return protectedString;
  }

  public final boolean isActive() {
    return (this.bytes[this.count++] != 0);
  }

  public final int readInt() {
    return this.bytes[this.count++] & 0xFF;
  }

  public final byte getByte() {
    return this.bytes[this.count++];
  }

  public int getInt() {
    return this.count < this.bytes.length ? this.bytes[this.count++] : -1;
  }

  public int getInt(byte[] bytes3) {
    for (int byteIndex = 0; byteIndex < bytes3.length; byteIndex++) {
      bytes3[byteIndex] = this.bytes[this.count++];
    }

    return bytes3.length;
  }

  public int createInt(byte[] bytes3, int byteIndex, int intValue) {
    intValue = MathHelper.createInt(intValue, this.getInt2());

    for (int index2 = byteIndex + intValue; byteIndex < index2; byteIndex++) {
      bytes3[byteIndex] = this.bytes[this.count++];
    }

    return intValue;
  }

  public final void applyInt(int byteValue) {
    this.setInt(this.index + 1);
    this.bytes[this.index] = (byte) byteValue;
    this.index++;
  }

  public final int getCount() {
    return this.count;
  }

  public final int buildInt() {
    return this.index;
  }

  public final void onInt(int intValue) {
    this.applyInt(intValue);
  }

  public final void applyInt(int byteIndex, int byteValue) {
    this.bytes[byteIndex] = (byte) byteValue;
  }

  public final byte getByte(int byteIndex) {
    return this.bytes[byteIndex];
  }

  public final void writeInt(int intValue) {
    this.applyInt(intValue >>> 8 & 0xFF);
    this.applyInt(intValue & 0xFF);
  }

  public final int createInt() {
    return 0 | (this.bytes[this.count++] & 0xFF) << 8 | this.bytes[this.count++] & 0xFF;
  }

  public final int computeInt() {
    return 0
        | (this.bytes[this.count++] & 0xFF) << 24
        | (this.bytes[this.count++] & 0xFF) << 16
        | (this.bytes[this.count++] & 0xFF) << 8
        | this.bytes[this.count++] & 0xFF;
  }

  public final long getLong() {
    return 0L
        | (this.bytes[this.count++] & 255L) << 56
        | (this.bytes[this.count++] & 255L) << 48
        | (this.bytes[this.count++] & 255L) << 40
        | (this.bytes[this.count++] & 255L) << 32
        | (this.bytes[this.count++] & 255L) << 24
        | (this.bytes[this.count++] & 255L) << 16
        | (this.bytes[this.count++] & 255L) << 8
        | this.bytes[this.count++] & 255L;
  }

  public final void setBoolean(boolean booleanValue) {
    if (booleanValue) {
      this.applyInt(1);
    } else {
      this.applyInt(0);
    }
  }

  public final void updateInt(int intValue) {
    this.applyInt(intValue >>> 24);
    this.applyInt(intValue >>> 16 & 0xFF);
    this.applyInt(intValue >>> 8 & 0xFF);
    this.applyInt(intValue & 0xFF);
  }

  public final void updateInt(int byteIndex, int byteValue) {
    this.bytes[byteIndex] = (byte) (byteValue >>> 24);
    this.bytes[byteIndex + 1] = (byte) (byteValue >>> 16);
    this.bytes[byteIndex + 2] = (byte) (byteValue >>> 8);
    this.bytes[byteIndex + 3] = (byte) byteValue;
  }

  public final void setFloat(float floatValue) {
    this.updateInt(Float.floatToIntBits(floatValue));
  }

  public final void setLong(long longValue) {
    this.bytes2[0] = (byte) (longValue >>> 56);
    this.bytes2[1] = (byte) (longValue >>> 48);
    this.bytes2[2] = (byte) (longValue >>> 40);
    this.bytes2[3] = (byte) (longValue >>> 32);
    this.bytes2[4] = (byte) (longValue >>> 24);
    this.bytes2[5] = (byte) (longValue >>> 16);
    this.bytes2[6] = (byte) (longValue >>> 8);
    this.bytes2[7] = (byte) longValue;
    this.applyByteArray(this.bytes2, 0, 8);
  }

  public final void applyByteArray(byte[] bytes3) {
    this.applyByteArray(bytes3, 0, bytes3.length);
  }

  public final void applyByteArray(byte[] bytes3, int byteIndex, int intValue) {
    if (byteIndex >= 0
        && byteIndex <= bytes3.length
        && intValue >= 0
        && byteIndex + intValue - bytes3.length <= 0) {
      this.setInt(this.index + intValue);
      WindowsEnvironmentKeys.applyByteArray(bytes3, byteIndex, this.bytes, this.index, intValue);
      this.index += intValue;
    } else {
      throw new IndexOutOfBoundsException();
    }
  }

  public final byte[] createByteArray(int intValue, int intValue2) {
    return WindowsEnvironmentKeys.createByteArray(this.bytes, intValue, intValue + intValue2);
  }

  public final int createInt(byte byteValue, int byteIndex) {
    while (byteIndex < this.index) {
      if (this.bytes[byteIndex] == byteValue) {
        return byteIndex;
      }

      byteIndex++;
    }

    return -1;
  }

  public final byte findByte(int byteIndex) {
    return this.bytes[byteIndex];
  }

  public final void setProtectedString(ProtectedString protectedString) {
    if (protectedString == null) {
      this.writeInt(0);
    } else {
      byte[] bytes3 = protectedString.getByteArray();
      this.writeInt(bytes3.length);
      this.setByteArray(bytes3);
      UnsafeMemory.setByteArray(bytes3);
    }
  }

  public final void applyProtectedString(ProtectedString text) {
    byte[] bytes3 = text.getByteArray();
    this.updateInt(bytes3.length);
    this.setByteArray(bytes3);
    UnsafeMemory.setByteArray(bytes3);
  }

  public final int createInt(int start, int end) {
    if (start < 0 || end > this.bytes.length || start >= end) {
      throw new ClientNumberFormatException("Invalid decimal range");
    }
    int cursor = start;
    boolean negative = this.bytes[cursor] == '-';
    if (negative && ++cursor == end) {
      throw new ClientNumberFormatException("Missing decimal digits");
    }
    int limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
    int multiplicationLimit = limit / 10;
    int value = 0;
    while (cursor < end) {
      int digit = this.bytes[cursor++] - '0';
      if (digit < 0 || digit > 9 || value < multiplicationLimit) {
        throw new ClientNumberFormatException("Invalid or overflowing decimal integer");
      }
      value *= 10;
      if (value < limit + digit) {
        throw new ClientNumberFormatException("Overflowing decimal integer");
      }
      value -= digit;
    }
    return negative ? value : -value;
  }

  public final ProtectedString createProtectedString(int intValue, int intValue2) {
    return new ProtectedString(this.bytes, intValue, intValue2, UnsafeMemory.charset);
  }

  public final int computeInt(byte[] target, int start, int end) {
    if (target.length == 0) {
      return -1;
    }
    for (int offset = start; offset <= end - target.length; offset++) {
      int index = 0;
      while (index < target.length
          && ProtectedString.matchesByte(target[index], this.bytes[offset + index])) {
        index++;
      }
      if (index == target.length) {
        return offset;
      }
    }
    return -1;
  }

  public final int createInt(byte[] target, int start) {
    return this.computeInt(target, start, this.index);
  }

  public final byte[] getByteArray(int length) {
    byte[] byteValues = new byte[length];
    this.getInt(byteValues);
    return byteValues;
  }

  public final ProtectedString createProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    int count2 = this.count;

    int character;
    while ((character = this.getInt()) != -1) {
      if (character == 13) {
        if (this.getInt() != 10) {
          this.count--;
        }

        this.writeInt(count2, this.count);
        return builder.getProtectedString();
      }

      if (character == 10) {
        this.writeInt(count2, this.count);
        return builder.getProtectedString();
      }

      builder.appendChar((char) character);
    }

    this.writeInt(count2, this.count);
    return builder.getProtectedString();
  }

  public final void writeInt(int index2, int intValue) {
    System.arraycopy(this.bytes, intValue, this.bytes, index2, this.bytes.length - intValue);
    if (this.index > index2 && this.index < intValue) {
      this.index = index2;
    }

    if (this.count > index2 && this.count < intValue) {
      this.count = index2;
    }

    if (this.index >= intValue) {
      this.index -= intValue - index2;
    }

    if (this.count >= intValue) {
      this.count -= intValue - index2;
    }
  }

  public final void update() {
    this.index = 0;
    this.count = 0;
  }

  public final void tick() {
    this.update();

    for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
      this.bytes[byteIndex] = 0;
    }
  }

  public final byte[] getByteArray() {
    return WindowsEnvironmentKeys.createByteArray(this.bytes, this.index);
  }

  public final void setInt2(int int2) {
    this.count += int2;
  }

  public final void setCount(int count2) {
    this.count = count2;
  }

  public final void setIndex(int index2) {
    this.index = index2;
  }

  public final int getInt2() {
    return this.index - this.count;
  }

  @Override
  public String toString() {
    return new String(this.bytes, 0, this.index);
  }
}
