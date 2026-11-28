package com.doomsdayclient.lifecycle;

import java.lang.reflect.Method;

public final class LaunchFlags {
  private Method method;
  private long address;

  private LaunchFlags(Method method2, long address2) {
    this.method = method2;
    this.address = address2;
  }
}
