package com.doomsdayclient.util.collections;

import java.util.Iterator;

public class CaseInsensitiveMap extends FastHashMap {
  private MapEntryPredicate mapEntryPredicate = new SynchronizedMapView();

  @Override
  public final Object createObject(Object value, Object value2) {
    return this.mapEntryPredicate.createObject(value, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.mapEntryPredicate.getObject(value);
  }

  @Override
  public final Object findObject(Object value) {
    return this.mapEntryPredicate.findObject(value);
  }

  @Override
  public final int getInt() {
    return this.mapEntryPredicate.getInt();
  }

  @Override
  public final void execute() {
    this.mapEntryPredicate.execute();
  }

  @Override
  public final MapEntryPredicate getMapEntryPredicate() {
    return this.mapEntryPredicate;
  }

  @Override
  public final IntKeyHashMap append() {
    return new SynchronizedMapView();
  }

  @Override
  public Iterator<CollectionPredicate> iterator() {
    return super.iterator();
  }
}
