package com.doomsdayclient.util.collections;

import com.doomsdayclient.render.font.FontGlyphQuadCache;
import java.util.Iterator;

public final class ObjectArrayDeque implements Iterable<ObjectArrayRing> {
  private transient ObjectArrayRing[] objectArrayRings;
  private transient int index;
  private int count;
  private final float x;

  public ObjectArrayDeque() {
    this(20);
  }

  public ObjectArrayDeque(byte byteValue) {
    this(64);
  }

  private ObjectArrayDeque(int length) {
    if (length < 0) {
      throw new IllegalArgumentException("Illegal Capacity: ".concat(String.valueOf(length)));
    } else {
      if (length == 0) {
        length = 1;
      }

      this.x = 0.75F;
      this.objectArrayRings = new ObjectArrayRing[length];
      this.count = (int) (length * 0.75F);
    }
  }

  public final FontGlyphQuadCache getFontGlyphQuadCache(int intValue) {
    ObjectArrayRing[] objectArrayRings2 = this.objectArrayRings;
    int objectArrayRingIndex = (intValue & 2147483647) % objectArrayRings2.length;

    for (ObjectArrayRing index2 = objectArrayRings2[objectArrayRingIndex];
        index2 != null;
        index2 = index2.objectArrayRing) {
      if (index2.index == intValue) {
        return index2.fontGlyphQuadCache;
      }
    }

    return null;
  }

  public final FontGlyphQuadCache createFontGlyphQuadCache(
      int intValue, FontGlyphQuadCache fontGlyphQuadCache) {
    ObjectArrayRing[] objectArrayRings2 = this.objectArrayRings;
    int intValue2 = intValue;
    int objectArrayRingIndex = (intValue & 2147483647) % objectArrayRings2.length;

    for (ObjectArrayRing index2 = objectArrayRings2[objectArrayRingIndex];
        index2 != null;
        index2 = index2.objectArrayRing) {
      if (index2.index == intValue2) {
        FontGlyphQuadCache fontGlyphQuadCache2 = index2.fontGlyphQuadCache;
        index2.fontGlyphQuadCache = fontGlyphQuadCache;
        return fontGlyphQuadCache2;
      }
    }

    if (this.index >= this.count) {
      objectArrayRingIndex = this.objectArrayRings.length;
      ObjectArrayRing[] objectArrayRings3 = this.objectArrayRings;
      int intValue3;
      ObjectArrayRing[] objectArrayRings4 =
          new ObjectArrayRing[intValue3 = (objectArrayRingIndex << 1) + 1];
      this.count = (int) (intValue3 * this.x);
      this.objectArrayRings = objectArrayRings4;
      int objectArrayRingIndex2 = objectArrayRingIndex;

      while (objectArrayRingIndex2-- > 0) {

        ObjectArrayRing objectArrayRing = objectArrayRings3[objectArrayRingIndex2];

        while (objectArrayRing != null) {
          ObjectArrayRing objectArrayRing2 = objectArrayRing;
          objectArrayRing = objectArrayRing.objectArrayRing;
          int objectArrayRingIndex3 = (objectArrayRing2.index & 2147483647) % intValue3;
          objectArrayRing2.objectArrayRing = objectArrayRings4[objectArrayRingIndex3];
          objectArrayRings4[objectArrayRingIndex3] = objectArrayRing2;
        }
      }
      objectArrayRings2 = this.objectArrayRings;
      objectArrayRingIndex = (intValue2 & Integer.MAX_VALUE) % objectArrayRings2.length;
    }

    ObjectArrayRing objectArrayRing3 =
        new ObjectArrayRing(
            intValue2, intValue, fontGlyphQuadCache, objectArrayRings2[objectArrayRingIndex]);
    objectArrayRings2[objectArrayRingIndex] = objectArrayRing3;
    this.index++;
    return null;
  }

  public final FontGlyphQuadCache findFontGlyphQuadCache(int intValue) {
    ObjectArrayRing[] objectArrayRings2 = this.objectArrayRings;
    int objectArrayRingIndex = (intValue & 2147483647) % objectArrayRings2.length;
    ObjectArrayRing objectArrayRing = objectArrayRings2[objectArrayRingIndex];

    for (ObjectArrayRing index2 = null;
        objectArrayRing != null;
        objectArrayRing = objectArrayRing.objectArrayRing) {
      if (objectArrayRing.index == intValue) {
        if (index2 != null) {
          index2.objectArrayRing = objectArrayRing.objectArrayRing;
        } else {
          objectArrayRings2[objectArrayRingIndex] = objectArrayRing.objectArrayRing;
        }

        this.index--;
        FontGlyphQuadCache fontGlyphQuadCache = objectArrayRing.fontGlyphQuadCache;
        objectArrayRing.fontGlyphQuadCache = null;
        return fontGlyphQuadCache;
      }

      index2 = objectArrayRing;
    }

    return null;
  }

  public final void update() {
    ObjectArrayRing[] objectArrayRings2 = this.objectArrayRings;

    for (int objectArrayRingIndex = 0;
        objectArrayRingIndex < objectArrayRings2.length;
        objectArrayRingIndex++) {
      objectArrayRings2[objectArrayRingIndex] = null;
    }

    this.index = 0;
  }

  @Override
  public final Iterator<ObjectArrayRing> iterator() {
    return new ArrayDequeIterator(this);
  }

  public static ObjectArrayRing[] getObjectArrayRingArray(ObjectArrayDeque objectArrayDeque) {
    return objectArrayDeque.objectArrayRings;
  }
}
