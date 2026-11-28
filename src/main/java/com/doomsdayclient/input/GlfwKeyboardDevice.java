package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryUtil;

public class GlfwKeyboardDevice extends KeyboardDevice {
  private final byte[] bytes = new byte[348];
  private final byte[] bytes2 = new byte[this.bytes.length];
  private boolean enabled;

  public GlfwKeyboardDevice() {
    WindowsEnvironmentKeys.applyByteArray(this.bytes, -1);
    WindowsEnvironmentKeys.applyByteArray(this.bytes2, -1);
  }

  @Override
  public void applyDoomsDay(DoomsDay doomsDay) {
    if (index != 0) {
      if (doomsDay.moduleManager != null) {
        if (doomsDay.moduleManager.minecraftBridge != null) {
          if (doomsDay.moduleManager.minecraftBridge.gameWindowTimer != null) {
            long longValue = doomsDay.moduleManager.minecraftBridge.gameWindowTimer.getLong();
            this.enabled = true;

            for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
              this.bytes[byteIndex] = MemoryUtil.memGetByte(longValue + index + byteIndex);
              if (this.bytes2[byteIndex] != -1) {
                MemoryUtil.memPutByte(longValue + index + byteIndex, this.bytes2[byteIndex]);
              }
            }
          }
        }
      }
    }
  }

  @Override
  public void setDoomsDay(DoomsDay doomsDay) {
    if (index != 0) {
      if (this.enabled) {
        long longValue = doomsDay.moduleManager.minecraftBridge.gameWindowTimer.getLong();

        for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
          if (this.bytes2[byteIndex] != -1) {
            MemoryUtil.memPutByte(longValue + index + byteIndex, this.bytes[byteIndex]);
          }
        }

        this.enabled = false;
      }
    }
  }

  @Override
  public final void applyLong(long longValue, int byteIndex, boolean flag) {
    if (index != 0) {
      if (byteIndex >= 0 && byteIndex < this.bytes.length) {
        byte keyState = (byte) (flag ? 1 : 0);
        if (this.enabled) {
          MemoryUtil.memPutByte(longValue + index + byteIndex, keyState);
        }

        this.bytes2[byteIndex] = keyState;
      }
    }
  }

  @Override
  public void applyLong(long longValue, int byteIndex) {
    if (index != 0) {
      if (byteIndex >= 0 && byteIndex < this.bytes.length) {
        if (this.enabled) {
          MemoryUtil.memPutByte(longValue + index + byteIndex, this.bytes[byteIndex]);
        }

        this.bytes2[byteIndex] = -1;
      }
    }
  }

  @Override
  public boolean matchesLong(long longValue, int bytes2Index) {
    if (index == 0) {
      return false;
    } else if (bytes2Index >= 0 && bytes2Index < this.bytes2.length) {
      return (this.bytes2[bytes2Index] != -1);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsLong(long longValue, int byteIndex) {
    if (this.matchesLong(longValue, byteIndex)) {
      return (this.bytes[byteIndex] == 1);
    } else {
      return (GLFW.glfwGetKey(longValue, byteIndex) != 0);
    }
  }

  @Override
  public Object getObject(int byteIndex) {
    byte byteValue;
    return byteIndex >= 0
            && byteIndex < this.bytes.length
            && (byteValue = this.bytes[byteIndex]) != -1
        ? Integer.valueOf(byteValue)
        : null;
  }
}
