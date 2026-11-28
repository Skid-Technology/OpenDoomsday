package com.doomsdayclient.input.callback;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.GlMatrixHelper;
import org.lwjgl.glfw.GLFWWindowFocusCallbackI;

public final class GlfwWindowFocusCallbackProxy implements GLFWWindowFocusCallbackI {
  private GLFWWindowFocusCallbackI gLFWWindowFocusCallbackI;
  private long address;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwWindowFocusCallbackProxy(GLFWWindowFocusCallbackI gLFWWindowFocusCallbackI2) {
    this.gLFWWindowFocusCallbackI = gLFWWindowFocusCallbackI2;
  }

  @Override
  public final void invoke(long longValue, boolean flag) {
    try {
      if (GlMatrixHelper.renderSystemSettings != null) {
        ;
      }

      this.gLFWWindowFocusCallbackI.invoke(longValue, flag);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
