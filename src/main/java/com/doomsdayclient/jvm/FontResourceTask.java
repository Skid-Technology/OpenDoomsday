package com.doomsdayclient.jvm;

public abstract class FontResourceTask extends NativeResourceQueue {
  private final Object object;

  public FontResourceTask(Object object2) {
    this.object = object2;
  }

  @Override
  public final Object getObject() {
    return this.object;
  }
}
