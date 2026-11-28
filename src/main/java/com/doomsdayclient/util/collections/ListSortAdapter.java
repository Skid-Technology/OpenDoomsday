package com.doomsdayclient.util.collections;

import java.util.Comparator;

public final class ListSortAdapter implements Comparator {
  private final SynchronizedList synchronizedList;
  private final IndexPredicate indexPredicate;

  public ListSortAdapter(SynchronizedList synchronizedList2, IndexPredicate indexPredicate2) {
    super();
    this.synchronizedList = synchronizedList2;
    this.indexPredicate = indexPredicate2;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return this.indexPredicate.createInt(value, value2);
  }
}
