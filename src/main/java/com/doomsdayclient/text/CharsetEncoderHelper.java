package com.doomsdayclient.text;

public final class CharsetEncoderHelper {
  public static ByteSlice latin1(String text) {
    byte[] byteValues = new byte[text.length()];

    for (int textIndex = 0; textIndex < text.length(); textIndex++) {
      char character = text.charAt(textIndex);
      byteValues[textIndex] = (byte) (~character);
    }

    return new ByteSlice(byteValues);
  }

  public static ByteSlice utf16be(String text) {
    byte[] byteValues = new byte[text.length() << 1];

    for (int textIndex = 0; textIndex < text.length(); textIndex++) {
      char character = text.charAt(textIndex);
      byteValues[textIndex << 1] = (byte) (~(character >>> '\b'));
      byteValues[(textIndex << 1) + 1] = (byte) (~character);
    }

    return new ByteSlice(byteValues);
  }
}
