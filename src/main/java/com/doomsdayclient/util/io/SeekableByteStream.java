package com.doomsdayclient.util.io;

import com.doomsdayclient.util.math.MathHelper;
import java.io.InputStream;

public final class SeekableByteStream extends InputStream {
  private byte[] bytes;
  private int index;
  private int count = 0;
  private int size;

  public SeekableByteStream(byte[] bytes2) {
    this.bytes = bytes2;
    this.index = 0;
    this.size = bytes2.length;
  }

  public SeekableByteStream(byte[] bytes2, int intValue) {
    this.bytes = bytes2;
    this.index = 0;
    this.size = MathHelper.createInt(intValue, bytes2.length);
    this.count = 0;
  }

  @Override
  public final int read() {
    return this.index < this.size ? this.bytes[this.index++] & 0xFF : -1;
  }

  @Override
  public final int read(byte[] bytes2, int intValue, int intValue2) {
    if (bytes2 == null) {
      throw new NullPointerException();
    } else if (intValue < 0 || intValue2 < 0 || intValue2 > bytes2.length - intValue) {
      throw new IndexOutOfBoundsException();
    } else if (this.index >= this.size) {
      return -1;
    } else {
      int difference = this.size - this.index;
      if (intValue2 > difference) {
        intValue2 = difference;
      }

      if (intValue2 <= 0) {
        return 0;
      } else {
        System.arraycopy(this.bytes, this.index, bytes2, intValue, intValue2);
        this.index += intValue2;
        return intValue2;
      }
    }
  }

  @Override
  public final long skip(long longValue) {
    long difference = this.size - this.index;
    if (longValue < difference) {
      difference = longValue < 0L ? 0L : longValue;
    }

    this.index = (int) (this.index + difference);
    return difference;
  }

  @Override
  public final int available() {
    return this.size - this.index;
  }

  @Override
  public final boolean markSupported() {
    return true;
  }

  @Override
  public final void reset() {
    this.index = this.count;
  }

  @Override
  public final void close() {}
}
