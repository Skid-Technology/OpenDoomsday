package com.doomsdayclient.util.collections;

import com.doomsdayclient.render.font.FontGlyphQuadCache;

public final class ObjectArrayRing {
  public final int index;
  public final int count;
  public FontGlyphQuadCache fontGlyphQuadCache;
  public ObjectArrayRing objectArrayRing;

  public ObjectArrayRing(
      int index2,
      int count2,
      FontGlyphQuadCache fontGlyphQuadCache2,
      ObjectArrayRing objectArrayRing2) {
    this.index = index2;
    this.count = count2;
    this.fontGlyphQuadCache = fontGlyphQuadCache2;
    this.objectArrayRing = objectArrayRing2;
  }

  public final int getCount() {
    return this.count;
  }

  public final FontGlyphQuadCache getFontGlyphQuadCache() {
    return this.fontGlyphQuadCache;
  }
}
