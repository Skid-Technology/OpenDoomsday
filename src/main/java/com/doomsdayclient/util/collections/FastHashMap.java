package com.doomsdayclient.util.collections;

import java.util.Iterator;

public class FastHashMap extends IntKeyHashMap implements MapEntryPredicate {
  private MapEntryPredicate mapEntryPredicate = (MapEntryPredicate) super.append();

  @Override
  public Object createObject(Object value, Object value2) {
    return this.mapEntryPredicate.createObject(value, value2);
  }

  @Override
  public Object getObject(Object value) {
    return this.mapEntryPredicate.getObject(value);
  }

  @Override
  public Object findObject(Object value) {
    return this.mapEntryPredicate.findObject(value);
  }

  @Override
  public int getInt() {
    return this.mapEntryPredicate.getInt();
  }

  @Override
  public void execute() {
    this.mapEntryPredicate.execute();
  }

  @Override
  public boolean matchesObject(Object value) {
    return this.mapEntryPredicate.matchesObject(value);
  }

  @Override
  public MapEntryPredicate getMapEntryPredicate() {
    return this.mapEntryPredicate;
  }

  @Override
  public IntKeyHashMap append() {
    return new SynchronizedMapView();
  }

  @Override
  public Iterator<CollectionPredicate> iterator() {
    return super.iterator();
  }
}
