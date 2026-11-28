package com.doomsdayclient.bridge;

import com.doomsdayclient.util.collections.PooledListThreadLocal;

public final class BridgeLockObject extends PooledListThreadLocal {
  private int index;
  private int count;

  public BridgeLockObject(int index2, int count2) {
    this.index = index2;
    this.count = count2;
    this.remove();
  }

  public final Object[] getObjectArray() {
    Object[] objectArray;
    if ((objectArray = (Object[]) super.get())[0] == null) {
      objectArray[0] = new long[] {this.count};
    } else {
      ((long[]) objectArray[0])[0] = this.count;
    }

    return objectArray;
  }

  @Override
  public Object[] getObject() {
    return new Object[this.index];
  }

  @Override
  public final Object get() {
    return this.getObjectArray();
  }
}
