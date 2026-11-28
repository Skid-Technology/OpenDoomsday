package com.doomsdayclient.mc.window;

import org.lwjgl.glfw.GLFW;

public class ScaledResolutionAccessAdapter26_3 extends ScaledResolutionAccess {
  private int index;
  private int count;

  @Override
  public int getInt() {
    long longValue;
    if ((longValue = GLFW.glfwGetPrimaryMonitor()) == 0L) {
      return this.index;
    } else {
      this.index = GLFW.glfwGetVideoMode(longValue).width();
      return this.index;
    }
  }

  @Override
  public int readInt() {
    long longValue;
    if ((longValue = GLFW.glfwGetPrimaryMonitor()) == 0L) {
      return this.count;
    } else {
      this.count = GLFW.glfwGetVideoMode(longValue).height();
      return this.count;
    }
  }
}
