package com.doomsdayclient.util.collections;

public final class UnmodifiableEntrySet extends IntKeyHashMap implements MapEntryPredicate {
  private DelegateHashMap delegateHashMap = new DelegateHashMap();

  @Override
  public final Object createObject(Object value, Object value2) {
    return this.delegateHashMap.put(value, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.delegateHashMap.get(value);
  }

  @Override
  public final Object findObject(Object value) {
    return this.delegateHashMap.remove(value);
  }

  @Override
  public final int getInt() {
    return this.delegateHashMap.size();
  }

  @Override
  public final void execute() {
    this.delegateHashMap.clear();
  }

  @Override
  public final boolean matchesObject(Object value) {
    return this.delegateHashMap.containsKey(value);
  }

  @Override
  public final Object getObject() {
    return this.delegateHashMap.entrySet().iterator();
  }

  @Override
  public final MapEntryPredicate getMapEntryPredicate() {
    return this;
  }
}
