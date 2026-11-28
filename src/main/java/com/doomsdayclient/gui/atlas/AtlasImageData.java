package com.doomsdayclient.gui.atlas;

public abstract class AtlasImageData {
  public AtlasDrawQuad atlasDrawQuad;

  public AtlasImageData(AtlasDrawQuad atlasDrawQuad2) {
    this.atlasDrawQuad = atlasDrawQuad2;
  }

  public abstract boolean isEnabled();

  public abstract void update();

  public abstract void applyInt(int intValue, int intValue2);

  public abstract void updateInt(int intValue, int intValue2);

  public abstract int getGlyph();

  public abstract int getDelimiter();

  public abstract int getSymbol();

  public abstract int getPrefix();

  public abstract int getInt();

  public abstract int readInt();
}
