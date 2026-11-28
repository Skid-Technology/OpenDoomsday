package com.doomsdayclient.jvm;

public abstract class NativeResourceQueue {
  public long address;

  public abstract Object getObject();

  public abstract void execute();
}
