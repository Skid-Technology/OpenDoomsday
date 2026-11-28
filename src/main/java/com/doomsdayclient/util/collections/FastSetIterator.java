package com.doomsdayclient.util.collections;

import java.util.Iterator;

public final class FastSetIterator implements Iterator {
  private final FastHashSet fastHashSet;
  private final Iterator iterator;

  public FastSetIterator(FastHashSet fastHashSet2, Iterator iterator2) {
    super();
    this.fastHashSet = fastHashSet2;
    this.iterator = iterator2;
  }

  @Override
  public final boolean hasNext() {
    return this.iterator.hasNext();
  }

  @Override
  public final Object next() {
    return ((CollectionPredicate) this.iterator.next()).object;
  }

  @Override
  public final void remove() {
    this.iterator.remove();
  }
}
