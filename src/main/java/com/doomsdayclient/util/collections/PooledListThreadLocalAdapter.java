package com.doomsdayclient.util.collections;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

public class PooledListThreadLocalAdapter extends PooledListThreadLocal {
  @Override
  public Object getObject() {
    return new LongOpenHashSet();
  }
}
