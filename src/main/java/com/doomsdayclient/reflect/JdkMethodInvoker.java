package com.doomsdayclient.reflect;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public final class JdkMethodInvoker extends MethodInvoker {
  private Method method;

  public JdkMethodInvoker(Method method2) {
    this.method = method2;
    if (!Modifier.isPublic(method2.getModifiers())) {
      method2.setAccessible(true);
    }
  }

  @Override
  public final Object createObject(Object value, Object... arguments) {
    try {
      return this.method.invoke(value, arguments);
    } catch (IllegalArgumentException | InvocationTargetException | IllegalAccessException value2) {
      throw new RuntimeException(value2);
    }
  }
}
