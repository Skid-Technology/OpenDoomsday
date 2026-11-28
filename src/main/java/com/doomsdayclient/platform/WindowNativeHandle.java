package com.doomsdayclient.platform;

import com.doomsdayclient.reflect.Reflector;

public abstract class WindowNativeHandle {
  public static WindowNativeHandle windowNativeHandle = getWindowNativeHandle();

  private static WindowNativeHandle getWindowNativeHandle() {
    if (WindowsEnvironmentKeys.isSupported()) {
      return (WindowNativeHandle) Reflector.getObject(Win32WindowNativeHandle.class);
    } else if (WindowsEnvironmentKeys.isActive2()) {
      return (WindowNativeHandle) Reflector.getObject(X11WindowNativeHandle.class);
    } else {
      return WindowsEnvironmentKeys.canRun()
          ? (WindowNativeHandle) Reflector.getObject(CocoaWindowNativeHandle.class)
          : null;
    }
  }

  public abstract long getLong();

  public abstract long getLong(long longValue);

  public abstract long findLong(long longValue);

  public abstract long fromLong(long longValue);
}
