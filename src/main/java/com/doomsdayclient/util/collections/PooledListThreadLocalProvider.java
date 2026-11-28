package com.doomsdayclient.util.collections;

import com.doomsdayclient.mc.target.AbstractEntityTargetFilter;

public class PooledListThreadLocalProvider extends PooledListThreadLocal {
  @Override
  public Object getObject() {
    return AbstractEntityTargetFilter.getEntityTargetMatche();
  }
}
