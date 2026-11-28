package com.doomsdayclient.gui.atlas;

public class AtlasDrawQuad {
  public float x;
  public float y;
  public float z;
  public float width;
  public char glyph;
  public char symbol;
  public char delimiter;
  public char prefix;

  public final boolean matchesAtlasDrawQuad(AtlasDrawQuad atlasDrawQuad) {
    if (this.getInt() != atlasDrawQuad.getInt()) {
      return false;
    } else {
      return !(this.readInt() != atlasDrawQuad.readInt());
    }
  }

  public final int getInt() {
    return this.symbol - this.glyph;
  }

  public final int readInt() {
    return this.prefix - this.delimiter;
  }

  public final int buildInt() {
    return this.getInt() * this.readInt();
  }

  public boolean isActive() {
    return false;
  }

  public void execute() {}

  public final void update() {
    this.x = 0.0F;
    this.z = 0.0F;
    this.y = 0.0F;
    this.width = 0.0F;
  }

  public final boolean isValid() {
    if (this.x != this.z) {
      return false;
    } else if (this.y != this.width) {
      return false;
    } else if (this.x != this.y) {
      return false;
    } else {
      return (this.x == 0.0F);
    }
  }

  public final void applyInt(int glyph2, int symbol2) {
    this.glyph = (char) glyph2;
    this.symbol = (char) symbol2;
  }

  public final void updateInt(int delimiter2, int prefix2) {
    this.delimiter = (char) delimiter2;
    this.prefix = (char) prefix2;
  }

  public final boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.symbol <= intValue || intValue3 <= this.glyph) {
      return false;
    } else {
      return (this.prefix > intValue2 && intValue4 > this.delimiter);
    }
  }
}
