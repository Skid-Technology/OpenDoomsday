package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.util.collections.PooledListThreadLocal;

public class ShutdownHookLock extends PooledListThreadLocal {
  private int index;

  public ShutdownHookLock(int index2) {
    this.index = index2;
    this.get();
  }

  @Override
  public Object getObject() {
    return new SessionTerminationHandler(this.index);
  }
}
