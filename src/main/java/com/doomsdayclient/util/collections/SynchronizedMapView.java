package com.doomsdayclient.util.collections;

public final class SynchronizedMapView extends IntKeyHashMap implements MapEntryPredicate {
  private SynchronizedEntrySet synchronizedEntrySet = new SynchronizedEntrySet();

  @Override
  public final Object createObject(Object value, Object value2) {
    return this.synchronizedEntrySet.createObject(value, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.synchronizedEntrySet.getObject(value);
  }

  @Override
  public final Object findObject(Object value) {
    return this.synchronizedEntrySet.findObject(value);
  }

  @Override
  public final int getInt() {
    return this.synchronizedEntrySet.getInt();
  }

  @Override
  public final void execute() {
    this.synchronizedEntrySet.execute();
  }

  @Override
  public final Object getObject() {
    return this.synchronizedEntrySet.getObject();
  }

  @Override
  public final MapEntryPredicate getMapEntryPredicate() {
    return this;
  }

  @Override
  public final boolean matchesObject(Object value) {
    return this.synchronizedEntrySet.matchesObject(value);
  }
}
