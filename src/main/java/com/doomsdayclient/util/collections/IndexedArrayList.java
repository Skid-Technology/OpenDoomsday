package com.doomsdayclient.util.collections;

import com.doomsdayclient.logging.LogFormatter;
import java.util.NoSuchElementException;

public class IndexedArrayList implements LogFormatter {
  private transient int index = 0;
  private transient int count = 0;
  private transient IndexedListIterator indexedListIterator;
  private transient IndexedListIterator indexedListIterator2;

  public final Object getObject() {
    IndexedListIterator indexedListIterator3 = this.indexedListIterator;
    if (this.indexedListIterator == null) {
      throw new NoSuchElementException();
    } else {
      return indexedListIterator3.object;
    }
  }

  public final Object readObject() {
    IndexedListIterator indexedListIterator3 = this.indexedListIterator;
    if (this.indexedListIterator == null) {
      throw new NoSuchElementException();
    } else {
      Object object = indexedListIterator3.object;
      IndexedListIterator indexedListIterator4 = indexedListIterator3.indexedListIterator;
      indexedListIterator3.object = null;
      indexedListIterator3.indexedListIterator = null;
      this.indexedListIterator = indexedListIterator4;
      if (indexedListIterator4 == null) {
        this.indexedListIterator2 = null;
      } else {
        indexedListIterator4.indexedListIterator2 = null;
      }

      this.index--;
      this.count++;
      return object;
    }
  }

  public final void setObject(Object object) {
    IndexedListIterator indexedListIterator3 = this.indexedListIterator;
    IndexedListIterator indexedListIterator4 =
        new IndexedListIterator(null, object, indexedListIterator3);
    this.indexedListIterator = indexedListIterator4;
    if (indexedListIterator3 == null) {
      this.indexedListIterator2 = indexedListIterator4;
    } else {
      indexedListIterator3.indexedListIterator2 = indexedListIterator4;
    }

    this.index++;
    this.count++;
  }

  @Override
  public final int getIndex() {
    return this.index;
  }

  @Override
  public final boolean matchesObject(Object value) {
    IndexedListIterator indexedListIterator22 = this.indexedListIterator2;
    IndexedListIterator indexedListIterator3 =
        new IndexedListIterator(indexedListIterator22, value, null);
    this.indexedListIterator2 = indexedListIterator3;
    if (indexedListIterator22 == null) {
      this.indexedListIterator = indexedListIterator3;
    } else {
      indexedListIterator22.indexedListIterator = indexedListIterator3;
    }

    this.index++;
    this.count++;
    return true;
  }

  public final void update() {
    IndexedListIterator indexedListIterator3 = this.indexedListIterator;

    while (indexedListIterator3 != null) {
      IndexedListIterator indexedListIterator4 = indexedListIterator3.indexedListIterator;
      indexedListIterator3.object = null;
      indexedListIterator3.indexedListIterator = null;
      indexedListIterator3.indexedListIterator2 = null;
      indexedListIterator3 = indexedListIterator4;
    }

    this.indexedListIterator = this.indexedListIterator2 = null;
    this.index = 0;
    this.count++;
  }

  @Override
  public final Object getObject(int requestedIndex) {
    if (requestedIndex < 0 || requestedIndex >= this.index) {
      throw new IndexOutOfBoundsException("Index: " + requestedIndex + ", Size: " + this.index);
    }
    IndexedListIterator entry;
    if (requestedIndex < this.index >> 1) {
      entry = this.indexedListIterator;
      for (int index = 0; index < requestedIndex; index++) {
        entry = entry.indexedListIterator;
      }
    } else {
      entry = this.indexedListIterator2;
      for (int index = this.index - 1; index > requestedIndex; index--) {
        entry = entry.indexedListIterator2;
      }
    }
    return entry.object;
  }

  private IndexedArrayList configure() {
    try {
      return (IndexedArrayList) super.clone();
    } catch (CloneNotSupportedException cloneNotSupportedException) {
      throw new InternalError(cloneNotSupportedException);
    }
  }

  @Override
  public Object clone() {
    IndexedArrayList indexedArrayList = this.configure();
    indexedArrayList.indexedListIterator = indexedArrayList.indexedListIterator2 = null;
    indexedArrayList.index = 0;
    indexedArrayList.count = 0;

    for (IndexedListIterator index2 = this.indexedListIterator;
        index2 != null;
        index2 = index2.indexedListIterator) {
      indexedArrayList.matchesObject(index2.object);
    }

    return indexedArrayList;
  }

  @Override
  public final FastArrayList append() {
    FastArrayList fastArrayList = new FastArrayList(this.index);

    for (IndexedListIterator index2 = this.indexedListIterator;
        index2 != null;
        index2 = index2.indexedListIterator) {
      fastArrayList.matchesObject(index2.object);
    }

    return fastArrayList;
  }
}
