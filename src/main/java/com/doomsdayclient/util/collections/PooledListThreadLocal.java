package com.doomsdayclient.util.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class PooledListThreadLocal extends ThreadLocal {
  public static List list = Collections.synchronizedList(new ArrayList());

  public static void initialize() {
    for (int listIndex = 0; listIndex < list.size(); listIndex++) {
      Object[] arguments = (Object[]) list.get(listIndex);

      for (int argumentIndex = 0; argumentIndex < arguments.length; argumentIndex++) {
        arguments[argumentIndex] = null;
      }
    }

    list.clear();
  }

  @Override
  public Object get() {
    return ((Object[]) super.get())[0];
  }

  @Override
  public final Object initialValue() {
    Object[] values = new Object[1];
    list.add(values);
    values[0] = this.getObject();
    return values;
  }

  public abstract Object getObject();
}
