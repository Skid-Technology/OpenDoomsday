package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.OnNewCharEvent;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.glfw.GLFWCharModsCallbackI;

public final class GlfwCharModsCallbackProxy implements GLFWCharModsCallbackI {
  private GLFWCharModsCallbackI gLFWCharModsCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwCharModsCallbackProxy(GLFWCharModsCallbackI gLFWCharModsCallbackI2) {
    this.gLFWCharModsCallbackI = gLFWCharModsCallbackI2;
  }

  @Override
  public final void invoke(long longValue, int intValue, int intValue2) {
    try {
      if (!OnNewCharEvent.supportsLong(longValue, intValue, intValue2)) {
        this.gLFWCharModsCallbackI.invoke(longValue, intValue, intValue2);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
