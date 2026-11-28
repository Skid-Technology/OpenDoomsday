package com.doomsdayclient.platform;

import org.lwjgl.glfw.GLFWNativeCocoa;

public class CocoaWindowNativeHandle extends WindowNativeHandle {
  @Override
  public long getLong() {
    return 0L;
  }

  @Override
  public long getLong(long longValue) {
    return 0L;
  }

  @Override
  public long findLong(long longValue) {
    return 0L;
  }

  @Override
  public long fromLong(long longValue) {
    return GLFWNativeCocoa.glfwGetCocoaWindow(longValue);
  }
}
