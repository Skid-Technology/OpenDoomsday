package com.doomsdayclient.util.collections;

public final class MapKeyIterator extends MapCursorIterator implements MapEntryView {
  public MapKeyIterator(AbstractObjectMap abstractObjectMap) {
    super(abstractObjectMap);
  }

  @Override
  public final boolean isActive() {
    if (!this.hasNext()) {
      return false;
    } else {
      this.update();
      return true;
    }
  }

  @Override
  public final long getLong() {
    return super.mapEntryCursor2.address;
  }

  @Override
  public final Object getObject() {
    return super.mapEntryCursor2.object;
  }
}
