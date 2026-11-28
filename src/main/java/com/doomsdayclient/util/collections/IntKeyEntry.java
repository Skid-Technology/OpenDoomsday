package com.doomsdayclient.util.collections;

import com.doomsdayclient.mc.chat.ChatLineFilter;
import java.util.Iterator;

public final class IntKeyEntry implements ChatLineFilter {
  private final IntKeyHashMap intKeyHashMap;
  private final Iterator iterator;

  public IntKeyEntry(IntKeyHashMap intKeyHashMap2, Iterator iterator2) {
    super();
    this.intKeyHashMap = intKeyHashMap2;
    this.iterator = iterator2;
  }

  @Override
  public final boolean isActive() {
    return this.iterator.hasNext();
  }

  @Override
  public final CollectionPredicate getCollectionPredicat() {
    java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry<?, ?>) this.iterator.next();
    return entry == null ? null : new CollectionPredicate(entry.getKey(), entry.getValue());
  }

  @Override
  public final void execute() {
    this.iterator.remove();
  }
}
