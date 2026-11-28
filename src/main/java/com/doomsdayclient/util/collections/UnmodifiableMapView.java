package com.doomsdayclient.util.collections;

public final class UnmodifiableMapView extends IntKeyHashMap implements MapEntryPredicate {
  private UnmodifiableEntrySet unmodifiableEntrySet = new UnmodifiableEntrySet();

  @Override
  public final Object createObject(Object value, Object value2) {
    return this.unmodifiableEntrySet.createObject(value, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.unmodifiableEntrySet.getObject(value);
  }

  @Override
  public final Object findObject(Object value) {
    return this.unmodifiableEntrySet.findObject(value);
  }

  @Override
  public final int getInt() {
    return this.unmodifiableEntrySet.getInt();
  }

  @Override
  public final void execute() {
    this.unmodifiableEntrySet.execute();
  }

  @Override
  public final Object getObject() {
    return this.unmodifiableEntrySet.getObject();
  }

  @Override
  public final boolean matchesObject(Object value) {
    return this.unmodifiableEntrySet.matchesObject(value);
  }

  @Override
  public final MapEntryPredicate getMapEntryPredicate() {
    return this;
  }
}
