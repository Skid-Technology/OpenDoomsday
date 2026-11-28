package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientAssertionError;

public final class TypePath {
  private final byte[] bytes;
  private final int index;

  public TypePath(byte[] bytes2, int index2) {
    this.bytes = bytes2;
    this.index = index2;
  }

  @Override
  public final String toString() {
    byte count = this.bytes[this.index];
    StringBuilder builder = new StringBuilder(count << 1);

    for (int index2 = 0; index2 < count; index2++) {
      byte byteValue;
      if ((byteValue = this.bytes[this.index + 2 * index2 + 1]) == 0) {
        builder.append('[');
      } else if (byteValue == 1) {
        builder.append('.');
      } else if (byteValue == 2) {
        builder.append('*');
      } else {
        if (byteValue != 3) {
          throw new ClientAssertionError();
        }

        builder.append(this.bytes[this.index + 2 * index2 + 2]).append(';');
      }
    }

    return builder.toString();
  }

  public static void applyTypePath(TypePath typePath, ByteVector byteVector) {
    if (typePath == null) {
      byteVector.appendInt(0);
    } else {
      int sum = (typePath.bytes[typePath.index] << 1) + 1;
      byteVector.append(typePath.bytes, typePath.index, sum);
    }
  }
}
