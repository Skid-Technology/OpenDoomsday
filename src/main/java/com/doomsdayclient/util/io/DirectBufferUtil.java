package com.doomsdayclient.util.io;

import java.util.function.Supplier;

public final class DirectBufferUtil implements Supplier {
  private Object object;

  public DirectBufferUtil() {}

  public DirectBufferUtil(Object object2) {
    this.object = object2;
  }

  @Override
  public final Object get() {
    return this.object;
  }
}
