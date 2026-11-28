package com.doomsdayclient.reflect;

public final class MissingMethodInvoker extends MethodInvoker {
  @Override
  public final Object createObject(Object value, Object... arguments) {
    return null;
  }
}
