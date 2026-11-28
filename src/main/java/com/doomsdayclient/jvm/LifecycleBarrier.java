package com.doomsdayclient.jvm;

public abstract class LifecycleBarrier {
  public long address;

  public abstract void execute();

  public abstract int getInt();
}
