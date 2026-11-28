package com.doomsdayclient.platform;

import org.lwjgl.glfw.GLFWNativeX11;

public class X11WindowNativeHandle extends WindowNativeHandle {
  @Override
  public long getLong() {
    return GLFWNativeX11.glfwGetX11Display();
  }

  @Override
  public long getLong(long longValue) {
    return GLFWNativeX11.glfwGetX11Window(longValue);
  }

  @Override
  public long findLong(long longValue) {
    return 0L;
  }

  @Override
  public long fromLong(long longValue) {
    return 0L;
  }
}
