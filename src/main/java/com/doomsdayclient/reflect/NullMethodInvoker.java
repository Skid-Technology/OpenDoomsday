package com.doomsdayclient.reflect;

import java.lang.reflect.Method;

public final class NullMethodInvoker extends MethodInvoker {
  private Method method;

  public NullMethodInvoker(Method method2) {
    if (method2 == null) {
      throw new RuntimeException("null");
    } else {
      this.method = method2;
    }
  }

  @Override
  public final Object createObject(Object value, Object... arguments) {
    throw new NullPointerException();
  }
}
