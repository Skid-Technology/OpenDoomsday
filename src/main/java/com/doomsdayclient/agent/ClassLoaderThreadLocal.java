package com.doomsdayclient.agent;

public class ClassLoaderThreadLocal extends ThreadLocal {
  @Override
  public Object initialValue() {
    return new boolean[1];
  }
}
