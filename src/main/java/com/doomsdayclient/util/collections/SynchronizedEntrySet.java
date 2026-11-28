package com.doomsdayclient.util.collections;

public final class SynchronizedEntrySet extends IntKeyHashMap implements MapEntryPredicate {
  private DelegateLinkedHashMap delegateLinkedHashMap = new DelegateLinkedHashMap();

  @Override
  public final Object createObject(Object value, Object value2) {
    return this.delegateLinkedHashMap.put(value, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.delegateLinkedHashMap.get(value);
  }

  @Override
  public final Object findObject(Object value) {
    return this.delegateLinkedHashMap.remove(value);
  }

  @Override
  public final int getInt() {
    return this.delegateLinkedHashMap.size();
  }

  @Override
  public final void execute() {
    this.delegateLinkedHashMap.clear();
  }

  @Override
  public final Object getObject() {
    return this.delegateLinkedHashMap.entrySet().iterator();
  }

  @Override
  public final MapEntryPredicate getMapEntryPredicate() {
    return this;
  }

  @Override
  public final boolean matchesObject(Object value) {
    return this.delegateLinkedHashMap.containsKey(value);
  }
}
