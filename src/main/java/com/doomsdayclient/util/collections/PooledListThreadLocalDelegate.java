package com.doomsdayclient.util.collections;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public class PooledListThreadLocalDelegate extends PooledListThreadLocal {
  @Override
  public Object getObject() {
    return new Long2ObjectOpenHashMap();
  }
}
