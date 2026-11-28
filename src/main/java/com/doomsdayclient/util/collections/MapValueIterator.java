package com.doomsdayclient.util.collections;

import java.util.Iterator;

public final class MapValueIterator extends MapCursorIterator implements Iterator {
  public MapValueIterator(AbstractObjectMap abstractObjectMap) {
    super(abstractObjectMap);
  }

  @Override
  public final Object next() {
    this.update();
    return super.mapEntryCursor2.object;
  }
}
