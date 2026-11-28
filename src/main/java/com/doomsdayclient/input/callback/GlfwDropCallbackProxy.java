package com.doomsdayclient.input.callback;

import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWDropCallbackI;

public final class GlfwDropCallbackProxy implements GLFWDropCallbackI {
  private GLFWDropCallbackI gLFWDropCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwDropCallbackProxy(GLFWDropCallbackI gLFWDropCallbackI2) {
    this.gLFWDropCallbackI = gLFWDropCallbackI2;
  }

  @Override
  public final void invoke(long longValue, int intValue, long longValue2) {
    try {
      this.gLFWDropCallbackI.invoke(longValue, intValue, longValue2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
