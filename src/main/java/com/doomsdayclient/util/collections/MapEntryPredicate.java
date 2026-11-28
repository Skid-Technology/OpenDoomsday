package com.doomsdayclient.util.collections;

public interface MapEntryPredicate {
  Object createObject(Object value, Object value2);

  Object getObject(Object value);

  Object findObject(Object value);

  int getInt();

  void execute();

  Object getObject();

  boolean matchesObject(Object value);
}
