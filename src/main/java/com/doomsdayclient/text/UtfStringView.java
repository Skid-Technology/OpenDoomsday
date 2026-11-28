package com.doomsdayclient.text;

import com.doomsdayclient.platform.probe.ProbeUtil;

public final class UtfStringView {
  private static ProbeUtil probeUtil = new ProbeUtil();
  private final char[] chars;
  private final char[] chars2 = new char[8];

  public UtfStringView(byte[] bytes) {
    this.chars = new char[bytes.length / 2];
    byte byteIndex = 0;

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      this.chars[charIndex] = (char) ((bytes[byteIndex] & 255) << 8 | bytes[byteIndex + 1] & 255);
      byteIndex += 2;
    }

    for (int chars2Index = 0; chars2Index < this.chars2.length; chars2Index++) {
      this.chars2[chars2Index] = (char) probeUtil.getInt();
    }

    for (int charIndex2 = 0; charIndex2 < this.chars.length; charIndex2++) {
      this.chars[charIndex2] = (char) (this.chars[charIndex2] ^ this.chars2[charIndex2 % 8]);
    }
  }

  public final int getInt(int charIndex) {
    return this.chars[charIndex] ^ this.chars2[charIndex % 8];
  }
}
