package com.doomsdayclient.gui.atlas;

public final class IntAtlasImageData extends AtlasImageData {
  private char glyph;
  private char symbol;
  private char delimiter;
  private char prefix;
  private boolean enabled;

  public IntAtlasImageData(AtlasDrawQuad atlasDrawQuad2) {
    super(atlasDrawQuad2);
  }

  @Override
  public final int getGlyph() {
    return this.glyph;
  }

  @Override
  public final int getDelimiter() {
    return this.delimiter;
  }

  @Override
  public final int getSymbol() {
    return this.symbol;
  }

  @Override
  public final int getPrefix() {
    return this.prefix;
  }

  @Override
  public final int getInt() {
    return this.delimiter - this.glyph;
  }

  @Override
  public final int readInt() {
    return this.prefix - this.symbol;
  }

  @Override
  public final void applyInt(int glyph2, int delimiter2) {
    this.glyph = (char) glyph2;
    this.delimiter = (char) delimiter2;
  }

  @Override
  public final void updateInt(int symbol2, int prefix2) {
    this.symbol = (char) symbol2;
    this.prefix = (char) prefix2;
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
