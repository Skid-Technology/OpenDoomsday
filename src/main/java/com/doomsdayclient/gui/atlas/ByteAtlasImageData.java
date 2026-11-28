package com.doomsdayclient.gui.atlas;

public final class ByteAtlasImageData extends AtlasImageData {
  private char glyph;
  private char symbol;
  private byte kind;
  private byte tag;
  private boolean enabled;

  public ByteAtlasImageData(AtlasDrawQuad atlasDrawQuad2) {
    super(atlasDrawQuad2);
  }

  @Override
  public final int getGlyph() {
    return this.glyph;
  }

  @Override
  public final int getDelimiter() {
    return this.glyph + this.kind;
  }

  @Override
  public final int getSymbol() {
    return this.symbol;
  }

  @Override
  public final int getPrefix() {
    return this.symbol + this.tag;
  }

  @Override
  public final int getInt() {
    return this.kind;
  }

  @Override
  public final int readInt() {
    return this.tag;
  }

  @Override
  public final void applyInt(int glyph2, int intValue) {
    this.glyph = (char) glyph2;
    this.kind = (byte) (intValue - glyph2);
  }

  @Override
  public final void updateInt(int symbol2, int intValue) {
    this.symbol = (char) symbol2;
    this.tag = (byte) (intValue - symbol2);
  }

  @Override
  public final boolean isEnabled() {
    return this.enabled;
  }

  @Override
  public final void update() {
    this.enabled = true;
  }
}
