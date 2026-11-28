package com.doomsdayclient.util.collections;

public class PooledListThreadLocalHandler extends PooledListThreadLocal {
  @Override
  public Object getObject() {
    return new AbstractObjectMap();
  }
}
