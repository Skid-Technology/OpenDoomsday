package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientAssertionError;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.StringTable;

public final class ByteVector {
  public byte[] bytes;
  public int index;

  public ByteVector() {
    this.bytes = new byte[64];
  }

  public ByteVector(int length) {
    this.bytes = new byte[length];
  }

  public ByteVector(byte[] bytes2) {
    this.bytes = bytes2;
    this.index = bytes2.length;
  }

  public final ByteVector appendInt(int byteValue) {
    int index2 = this.index;
    if (this.index + 1 > this.bytes.length) {
      this.setInt(1);
    }

    this.bytes[index2++] = (byte) byteValue;
    this.index = index2;
    return this;
  }

  public final ByteVector append(int byteValue, int byteValue2) {
    int index2 = this.index;
    if (this.index + 2 > this.bytes.length) {
      this.setInt(2);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = (byte) byteValue;
    bytes2[index2++] = (byte) byteValue2;
    this.index = index2;
    return this;
  }

  public final ByteVector withInt(int byteValue) {
    int index2 = this.index;
    if (this.index + 2 > this.bytes.length) {
      this.setInt(2);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = (byte) (byteValue >>> 8);
    bytes2[index2++] = (byte) byteValue;
    this.index = index2;
    return this;
  }

  public final ByteVector configure(int byteValue, int byteValue2) {
    int index2 = this.index;
    if (this.index + 3 > this.bytes.length) {
      this.setInt(3);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = (byte) byteValue;
    bytes2[index2++] = (byte) (byteValue2 >>> 8);
    bytes2[index2++] = (byte) byteValue2;
    this.index = index2;
    return this;
  }

  public final ByteVector build(int byteValue, int byteValue2) {
    int index2 = this.index;
    if (this.index + 4 > this.bytes.length) {
      this.setInt(4);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = 15;
    bytes2[index2++] = (byte) byteValue;
    bytes2[index2++] = (byte) (byteValue2 >>> 8);
    bytes2[index2++] = (byte) byteValue2;
    this.index = index2;
    return this;
  }

  public final ByteVector appendInt2(int byteValue) {
    int index2 = this.index;
    if (this.index + 4 > this.bytes.length) {
      this.setInt(4);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = (byte) (byteValue >>> 24);
    bytes2[index2++] = (byte) (byteValue >>> 16);
    bytes2[index2++] = (byte) (byteValue >>> 8);
    bytes2[index2++] = (byte) byteValue;
    this.index = index2;
    return this;
  }

  public final ByteVector append(int byteValue, int byteValue2, int byteValue3) {
    int index2 = this.index;
    if (this.index + 5 > this.bytes.length) {
      this.setInt(5);
    }

    byte[] bytes2 = this.bytes;
    this.bytes[index2++] = (byte) byteValue;
    bytes2[index2++] = (byte) (byteValue2 >>> 8);
    bytes2[index2++] = (byte) byteValue2;
    bytes2[index2++] = (byte) (byteValue3 >>> 8);
    bytes2[index2++] = (byte) byteValue3;
    this.index = index2;
    return this;
  }

  public final ByteVector appendLong(long intValue) {
    int index2 = this.index;
    if (this.index + 8 > this.bytes.length) {
      this.setInt(8);
    }

    byte[] bytes2 = this.bytes;
    int byteValue = (int) (intValue >>> 32);
    bytes2[index2++] = (byte) (byteValue >>> 24);
    bytes2[index2++] = (byte) (byteValue >>> 16);
    bytes2[index2++] = (byte) (byteValue >>> 8);
    bytes2[index2++] = (byte) byteValue;
    byteValue = (int) intValue;
    bytes2[index2++] = (byte) (byteValue >>> 24);
    bytes2[index2++] = (byte) (byteValue >>> 16);
    bytes2[index2++] = (byte) (byteValue >>> 8);
    bytes2[index2++] = (byte) byteValue;
    this.index = index2;
    return this;
  }

  public final ByteVector appendString(String text) {
    int count;
    if ((count = text.length()) > 65535) {
      throw new ClientIllegalArgumentException(StringTable.STR_UTF8_STRING_TOO_LARGE);
    } else {
      int index2 = this.index;
      if (this.index + 2 + count > this.bytes.length) {
        this.setInt(count + 2);
      }

      byte[] bytes2 = this.bytes;
      this.bytes[index2++] = (byte) (count >>> 8);
      bytes2[index2++] = (byte) count;

      for (int index3 = 0; index3 < count; index3++) {
        char byteValue;
        if ((byteValue = text.charAt(index3)) <= 0 || byteValue > 127) {
          this.index = index2;
          return this.append(text, index3, 65535);
        }

        bytes2[index2++] = (byte) byteValue;
      }

      this.index = index2;
      return this;
    }
  }

  public final ByteVector append(String text, int count, int intValue) {
    int count2 = text.length();
    int total = count;

    for (int index2 = count; index2 < count2; index2++) {
      char character;
      if ((character = text.charAt(index2)) > 0 && character <= 127) {
        total++;
      } else if (character <= 2047) {
        total += 2;
      } else {
        total += 3;
      }
    }

    if (total > intValue) {
      throw new ClientIllegalArgumentException(StringTable.STR_UTF8_STRING_TOO_LARGE);
    } else {
      int byteIndex;
      if ((byteIndex = this.index - count - 2) >= 0) {
        this.bytes[byteIndex] = (byte) (total >>> 8);
        this.bytes[byteIndex + 1] = (byte) total;
      }

      if (this.index + total - count > this.bytes.length) {
        this.setInt(total - count);
      }

      int index3;
      for (index3 = this.index; count < count2; count++) {
        char byteValue;
        if ((byteValue = text.charAt(count)) > 0 && byteValue <= 127) {
          this.bytes[index3++] = (byte) byteValue;
        } else if (byteValue <= 2047) {
          this.bytes[index3++] = (byte) (192 | byteValue >> 6 & 31);
          this.bytes[index3++] = (byte) (128 | byteValue & '?');
        } else {
          this.bytes[index3++] = (byte) (224 | byteValue >> '\f' & 15);
          this.bytes[index3++] = (byte) (128 | byteValue >> 6 & 63);
          this.bytes[index3++] = (byte) (128 | byteValue & '?');
        }
      }

      this.index = index3;
      return this;
    }
  }

  public final ByteVector append(byte[] bytes2, int intValue, int intValue2) {
    if (this.index + intValue2 > this.bytes.length) {
      this.setInt(intValue2);
    }

    if (bytes2 != null) {
      System.arraycopy(bytes2, intValue, this.bytes, this.index, intValue2);
    }

    this.index += intValue2;
    return this;
  }

  private void setInt(int intValue) {
    if (this.index > this.bytes.length) {
      throw new ClientAssertionError(StringTable.STR_INTERNAL_ERROR);
    } else {
      int product = 2 * this.bytes.length;
      intValue = this.index + intValue;
      byte[] bytes2 = new byte[product > intValue ? product : intValue];
      System.arraycopy(this.bytes, 0, bytes2, 0, this.index);
      this.bytes = bytes2;
    }
  }
}
