package com.doomsdayclient.render.font;

import java.io.DataInputStream;

public final class GlyphKerningPair {
  public short port;
  public short code;
  public char glyph;
  public char symbol;
  public char delimiter;
  public char prefix;
  public char codePoint;

  public GlyphKerningPair() {}

  public GlyphKerningPair(DataInputStream input) {
    try {
      this.port = input.readShort();
      this.code = input.readShort();
      this.glyph = input.readChar();
      this.symbol = input.readChar();
      this.delimiter = input.readChar();
      this.prefix = input.readChar();
      this.codePoint = input.readChar();
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }
}
