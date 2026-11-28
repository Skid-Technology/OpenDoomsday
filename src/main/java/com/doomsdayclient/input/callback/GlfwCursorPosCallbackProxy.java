package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.OnMouseCursorPosCallback;
import com.doomsdayclient.event.PreUpdateCameraAndRenderHook;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWCursorPosCallbackI;

public final class GlfwCursorPosCallbackProxy implements GLFWCursorPosCallbackI {
  private GLFWCursorPosCallbackI gLFWCursorPosCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwCursorPosCallbackProxy(GLFWCursorPosCallbackI gLFWCursorPosCallbackI2) {
    this.gLFWCursorPosCallbackI = gLFWCursorPosCallbackI2;
  }

  @Override
  public final void invoke(long longValue, double doubleValue, double doubleValue2) {
    try {
      if (!OnMouseCursorPosCallback.supportsDouble(doubleValue, doubleValue2)) {
        this.gLFWCursorPosCallbackI.invoke(longValue, doubleValue, doubleValue2);
        PreUpdateCameraAndRenderHook.applyBoolean(true);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
