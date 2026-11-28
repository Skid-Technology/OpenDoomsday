package com.doomsdayclient.logging;

import com.doomsdayclient.util.collections.FastArrayList;

public interface LogFormatter {
  int getIndex();

  boolean matchesObject(Object value);

  Object getObject(int intValue);

  FastArrayList append();
}
