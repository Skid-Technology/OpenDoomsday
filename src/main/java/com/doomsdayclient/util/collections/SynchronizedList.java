package com.doomsdayclient.util.collections;

import java.util.Arrays;
import java.util.Comparator;

public class SynchronizedList extends CollectionAlgorithms {
  @Override
  public void applyObjectArray(
      Object[] arguments, int intValue, int intValue2, Object indexPredicate2) {
    if (indexPredicate2 instanceof IndexPredicate) {
      IndexPredicate indexPredicate = (IndexPredicate) indexPredicate2;
      indexPredicate2 = new ListSortAdapter(this, indexPredicate);
    }

    Arrays.sort(arguments, intValue, intValue2, (Comparator<? super Object>) indexPredicate2);
  }
}
