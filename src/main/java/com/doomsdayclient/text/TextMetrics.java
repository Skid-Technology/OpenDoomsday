package com.doomsdayclient.text;

import com.doomsdayclient.platform.probe.ProbeUtil;

public final class TextMetrics {
  private static ProbeUtil probeUtil = new ProbeUtil();
  private final byte[] bytes;
  private final byte[] bytes2 = new byte[8];

  public TextMetrics(ByteSlice byteSlice) {
    this.bytes = new byte[byteSlice.getSize()];
    probeUtil.setByteArray(this.bytes2);

    for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
      this.bytes[byteIndex] = (byte) (byteSlice.getByte(byteIndex) ^ this.bytes2[byteIndex % 8]);
    }
  }

  public final byte[] getByteArray() {
    byte[] byteValues = new byte[this.bytes.length];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      byteValues[byteValueIndex] =
          (byte) (this.bytes[byteValueIndex] ^ this.bytes2[byteValueIndex % 8]);
    }

    return byteValues;
  }
}
