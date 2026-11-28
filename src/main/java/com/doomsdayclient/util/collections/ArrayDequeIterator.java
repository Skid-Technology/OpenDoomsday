package com.doomsdayclient.util.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class ArrayDequeIterator implements Iterator<ObjectArrayRing> {
  private final ObjectArrayDeque objectArrayDeque;

  private int index;
  private ObjectArrayRing objectArrayRing;
  private ObjectArrayRing objectArrayRing2;

  public ArrayDequeIterator(ObjectArrayDeque objectArrayDeque2) {
    super();
    this.objectArrayDeque = objectArrayDeque2;

    this.index = 0;
    this.objectArrayRing = null;
    this.objectArrayRing2 = null;
    this.update();
  }

  private void update() {
    if (this.objectArrayRing != null && this.objectArrayRing.objectArrayRing != null) {
      this.objectArrayRing = this.objectArrayRing.objectArrayRing;
    } else {
      while (this.index < ObjectArrayDeque.getObjectArrayRingArray(this.objectArrayDeque).length
          && ObjectArrayDeque.getObjectArrayRingArray(this.objectArrayDeque)[this.index] == null) {
        this.index++;
      }

      if (this.index < ObjectArrayDeque.getObjectArrayRingArray(this.objectArrayDeque).length) {
        this.objectArrayRing =
            ObjectArrayDeque.getObjectArrayRingArray(this.objectArrayDeque)[this.index];
        this.index++;
      } else {
        this.objectArrayRing = null;
      }
    }
  }

  @Override
  public final boolean hasNext() {
    return (this.objectArrayRing != null);
  }

  @Override
  public final void remove() {
    if (this.objectArrayRing2 == null) {
      throw new IllegalStateException();
    } else {
      this.objectArrayDeque.findFontGlyphQuadCache(this.objectArrayRing2.count);
      this.objectArrayRing2 = null;
    }
  }

  @Override
  public final ObjectArrayRing next() {
    if (!this.hasNext()) {
      throw new NoSuchElementException();
    } else {
      this.objectArrayRing2 = this.objectArrayRing;
      this.update();
      return this.objectArrayRing2;
    }
  }
}
