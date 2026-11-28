package com.doomsdayclient.util.collections;

import java.util.Iterator;

public class FastHashSet implements Iterable {
  private FastHashMap fastHashMap = new FastHashMap();
  private static final Object OBJECT = new Object();

  @Override
  public Iterator iterator() {
    Iterator iterator = this.fastHashMap.iterator();
    return new FastSetIterator(this, iterator);
  }

  public final int getInt() {
    return this.fastHashMap.getInt();
  }

  public final boolean matchesObject(Object value) {
    return this.fastHashMap.matchesObject(value);
  }

  public final boolean supportsObject(Object value) {
    return (this.fastHashMap.createObject(value, OBJECT) == null);
  }

  public final void execute() {
    this.fastHashMap.execute();
  }
}
