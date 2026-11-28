package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;

public final class BlurCopyPipeline {
  private static boolean enabled;

  public static boolean matchesObject(Object value) {
    if (value != null && !enabled) {
      try {
        ShaderUniformBridge.getShaderUniformBridg().setObject(value);
        return true;
      } catch (Throwable exception) {
        enabled = true;
        ClientLog.applyThrowable(exception);
        return false;
      }
    } else {
      return false;
    }
  }

  public static int getInt(Object value) {
    if (value != null && !enabled) {
      try {
        return ShaderUniformBridge.getShaderUniformBridg().getInt(value);
      } catch (Throwable exception) {
        enabled = true;
        ClientLog.applyThrowable(exception);
        return -1;
      }
    } else {
      return -1;
    }
  }
}
