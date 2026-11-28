package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.listener.OnMouseScrollListener;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWScrollCallbackI;

public final class GlfwScrollCallbackProxy implements GLFWScrollCallbackI {
  private GLFWScrollCallbackI gLFWScrollCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwScrollCallbackProxy(GLFWScrollCallbackI gLFWScrollCallbackI2) {
    this.gLFWScrollCallbackI = gLFWScrollCallbackI2;
  }

  @Override
  public final void invoke(long longValue, double doubleValue, double doubleValue2) {
    try {
      if (!OnMouseScrollListener.supportsLong(longValue, doubleValue, doubleValue2)) {
        this.gLFWScrollCallbackI.invoke(longValue, doubleValue, doubleValue2);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
