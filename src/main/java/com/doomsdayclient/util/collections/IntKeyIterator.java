package com.doomsdayclient.util.collections;

import java.util.Iterator;

public final class IntKeyIterator implements Iterator<Object> {
  private final Iterator<?> iterator;

  public IntKeyIterator(IntKeyHashMap map) {
    IntKeyHashMap backingMap = (IntKeyHashMap) map.getMapEntryPredicate();
    this.iterator = (Iterator<?>) backingMap.getObject();
  }

  @Override
  public boolean hasNext() {
    return this.iterator.hasNext();
  }

  @Override
  public Object next() {
    return this.iterator.next();
  }

  @Override
  public void remove() {
    this.iterator.remove();
  }
}
