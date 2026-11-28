package com.doomsdayclient.net;

import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.math.MathHelper;

public final class ChunkedTransferReader extends ByteBufferWriter {
  public ChunkedTransferReader() {}

  public ChunkedTransferReader(byte byteValue) {
    super(16384);
  }

  @Override
  public final int getInt() {
    return super.count < super.index ? super.bytes[super.count++] : -1;
  }

  @Override
  public final int getInt(byte[] bytes2) {
    int count2 = MathHelper.createInt(bytes2.length, super.index - super.count);

    for (int byteIndex = 0; byteIndex < count2; byteIndex++) {
      bytes2[byteIndex] = super.bytes[super.count++];
    }

    return count2;
  }

  @Override
  public final int createInt(byte[] bytes2, int byteIndex, int intValue) {
    int intValue2;
    if ((intValue2 = byteIndex + intValue) > super.index - super.count) {
      intValue2 = super.index - super.count;
    }

    while (byteIndex < intValue2) {
      bytes2[byteIndex] = super.bytes[super.count++];
      byteIndex++;
    }

    return intValue;
  }
}
