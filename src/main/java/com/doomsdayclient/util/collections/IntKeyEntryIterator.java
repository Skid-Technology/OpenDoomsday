package com.doomsdayclient.util.collections;

import java.util.Iterator;
import java.util.Map.Entry;

public final class IntKeyEntryIterator implements Iterator<CollectionPredicate> {
  private final IntKeyHashMap intKeyHashMap;
  private final Iterator iterator;

  public IntKeyEntryIterator(IntKeyHashMap intKeyHashMap2, Iterator iterator2) {
    super();
    this.intKeyHashMap = intKeyHashMap2;
    this.iterator = iterator2;
  }

  @Override
  public final boolean hasNext() {
    return this.iterator.hasNext();
  }

  @Override
  public final void remove() {
    this.iterator.remove();
  }

  @Override
  public final CollectionPredicate next() {
    Object value = this.iterator.next();
    if (value == null) {
      return null;
    }
    Entry<?, ?> entry = (Entry<?, ?>) value;
    return new CollectionPredicate(entry.getKey(), entry.getValue());
  }
}
