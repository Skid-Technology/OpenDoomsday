package com.doomsdayclient.input.callback;

import com.doomsdayclient.event.OnNewMouseButtonEvent;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWMouseButtonCallbackI;
import org.lwjgl.system.MemoryUtil;

public final class GlfwMouseButtonCallbackProxy implements GLFWMouseButtonCallbackI {
  public GLFWMouseButtonCallbackI gLFWMouseButtonCallbackI;
  private long address;
  private static byte[] bytes;
  private static byte[] bytes2;

  public final long getLong() {
    if (this.address == 0L) {
      this.address = this.address();
    }

    return this.address;
  }

  public GlfwMouseButtonCallbackProxy(GLFWMouseButtonCallbackI gLFWMouseButtonCallbackI2) {
    this.gLFWMouseButtonCallbackI = gLFWMouseButtonCallbackI2;
  }

  private static boolean matchesByteArray(byte[] bytes3, byte[] bytes4, int intValue) {
    for (int byteIndex = 0; byteIndex < bytes3.length; byteIndex++) {
      if (bytes3[byteIndex] != bytes4[intValue + byteIndex]) {
        return false;
      }
    }

    return true;
  }

  @Override
  public final void invoke(long longValue, int intValue, int intValue2, int intValue3) {
    try {
      if (MouseDevice.index <= 0 || KeyboardDevice.index <= 0) {
        long longValue2 = longValue;
        byte[] bytes3 = new byte[356];
        byte[] bytes22 = new byte[8];

        for (int byteValueIndex = 0; byteValueIndex < bytes22.length; byteValueIndex++) {
          bytes22[byteValueIndex] = (byte) GLFW.glfwGetMouseButton(longValue2, byteValueIndex);
        }

        for (int byteValueIndex2 = 0; byteValueIndex2 < 356; byteValueIndex2++) {
          byte byteValue;
          if ((byteValue = MemoryUtil.memGetByte(longValue2 + byteValueIndex2)) != 0
              && byteValue != 1) {
            byteValue = 3;
          }

          bytes3[byteValueIndex2] = (byte) byteValue;
        }

        if (bytes != null) {
          try {
            if (!WindowsEnvironmentKeys.matchesByteArray(bytes3, bytes)) {
              if (MouseDevice.index <= 0) {
                byte[] bytes4 = bytes;
                byte[] bytes23 = bytes2;
                byte[] bytes5 = bytes3;
                byte[] bytes6 = bytes22;
                if (bytes3.length != bytes4.length) {
                  throw null;
                }

                if (bytes22.length != bytes23.length) {
                  throw null;
                }

                if (bytes23.length > bytes4.length) {
                  throw null;
                }
                int index = -1;
                for (int candidateOffset = 0; candidateOffset <= 348; candidateOffset++) {
                  if (matchesByteArray(bytes6, bytes5, candidateOffset)
                      && candidateOffset <= bytes4.length - bytes23.length
                      && matchesByteArray(bytes23, bytes4, candidateOffset)) {
                    index = candidateOffset;
                    break;
                  }
                }

                if (GLFW.glfwGetMouseButton(longValue2, 0) == 0) {
                  MemoryUtil.memPutByte(longValue2 + index, (byte) 1);
                  if (GLFW.glfwGetMouseButton(longValue2, 0) == 1) {
                    MouseDevice.index = index;
                  }

                  MemoryUtil.memPutByte(longValue2 + index, (byte) 0);
                }
              }

              if (MouseDevice.index > 0 && KeyboardDevice.index <= 0) {
                int index2 = MouseDevice.index + 8;
                if (GLFW.glfwGetKey(longValue2, 32) == 0) {
                  MemoryUtil.memPutByte(longValue2 + index2 + 32L, (byte) 1);
                  if (GLFW.glfwGetKey(longValue2, 32) == 1) {
                    KeyboardDevice.index = index2;
                  }

                  MemoryUtil.memPutByte(longValue2 + index2 + 32L, (byte) 0);
                }
              }
            }
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        }

        bytes = bytes3;
        bytes2 = bytes22;
      }

      if (!OnNewMouseButtonEvent.supportsLong(longValue, intValue, intValue2, intValue3)) {
        this.gLFWMouseButtonCallbackI.invoke(longValue, intValue, intValue2, intValue3);
        return;
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }
  }
}
