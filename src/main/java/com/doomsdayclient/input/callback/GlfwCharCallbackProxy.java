package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.OnNewCharEvent;
import com.doomsdayclient.input.GlfwInputHook;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWCharCallbackI;

public final class GlfwCharCallbackProxy implements GLFWCharCallbackI {
  private GLFWCharCallbackI gLFWCharCallbackI;
  private long address;
  private final GlfwInputHook glfwInputHook;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwCharCallbackProxy(GLFWCharCallbackI gLFWCharCallbackI2, GlfwInputHook glfwInputHook2) {
    this.gLFWCharCallbackI = gLFWCharCallbackI2;
    this.glfwInputHook = glfwInputHook2;
  }

  @Override
  public final void invoke(long longValue, int intValue) {
    try {
      if (this.glfwInputHook.glfwCharModsCallbackProxy != null) {
        this.gLFWCharCallbackI.invoke(longValue, intValue);
        return;
      }

      if (!OnNewCharEvent.supportsLong(longValue, intValue, 0)) {
        this.gLFWCharCallbackI.invoke(longValue, intValue);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
