package com.doomsdayclient.util.collections;

import java.util.Iterator;

public final class ClassLoaderMap extends FastHashMap {
  private MapEntryPredicate mapEntryPredicate = (MapEntryPredicate) super.append();

  @Override
  public final Object createObject(Object value, Object value2) {
    synchronized (this) {
      return this.mapEntryPredicate.createObject(value, value2);
    }
  }

  @Override
  public final Object getObject(Object value) {
    synchronized (this) {
      return this.mapEntryPredicate.getObject(value);
    }
  }

  @Override
  public final Object findObject(Object value) {
    synchronized (this) {
      return this.mapEntryPredicate.findObject(value);
    }
  }

  @Override
  public final int getInt() {
    synchronized (this) {
      return this.mapEntryPredicate.getInt();
    }
  }

  @Override
  public final void execute() {
    synchronized (this) {
      this.mapEntryPredicate.execute();
    }
  }

  @Override
  public final boolean matchesObject(Object value) {
    synchronized (this) {
      return this.mapEntryPredicate.matchesObject(value);
    }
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
  public final Iterator iterator() {
    return super.iterator();
  }
}
