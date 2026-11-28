package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.OnNewKeyEvent;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWKeyCallbackI;

public final class GlfwKeyCallbackProxy implements GLFWKeyCallbackI {
  private GLFWKeyCallbackI gLFWKeyCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwKeyCallbackProxy(GLFWKeyCallbackI gLFWKeyCallbackI2) {
    this.gLFWKeyCallbackI = gLFWKeyCallbackI2;
  }

  @Override
  public final void invoke(
      long longValue, int intValue, int intValue2, int intValue3, int intValue4) {
    try {
      if (!OnNewKeyEvent.supportsLong(longValue, intValue, intValue2, intValue3, intValue4)) {
        this.gLFWKeyCallbackI.invoke(longValue, intValue, intValue2, intValue3, intValue4);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
