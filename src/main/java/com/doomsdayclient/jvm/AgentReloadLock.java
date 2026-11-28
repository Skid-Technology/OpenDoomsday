package com.doomsdayclient.jvm;

import com.doomsdayclient.util.collections.PooledListThreadLocal;

public class AgentReloadLock extends PooledListThreadLocal {
  @Override
  public Object getObject() {
    return new int[65536];
  }
}
