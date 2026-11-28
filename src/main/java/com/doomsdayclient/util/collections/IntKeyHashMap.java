package com.doomsdayclient.util.collections;

import com.doomsdayclient.mc.chat.ChatLineFilter;
import java.util.Iterator;

public abstract class IntKeyHashMap implements Iterable<CollectionPredicate> {
  public abstract MapEntryPredicate getMapEntryPredicate();

  public IntKeyHashMap append() {
    return new UnmodifiableMapView();
  }

  public Object getObject() {
    return new IntKeyIterator(this);
  }

  public ChatLineFilter getChatLineFilter() {
    Iterator iterator = (Iterator) ((IntKeyHashMap) this.getMapEntryPredicate()).getObject();
    return new IntKeyEntry(this, iterator);
  }

  @Override
  public Iterator<CollectionPredicate> iterator() {
    Iterator iterator = (Iterator) ((IntKeyHashMap) this.getMapEntryPredicate()).getObject();
    return new IntKeyEntryIterator(this, iterator);
  }
}
