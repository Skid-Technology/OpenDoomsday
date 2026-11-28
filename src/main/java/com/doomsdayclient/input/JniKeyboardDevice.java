package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFW.Functions;
import org.lwjgl.system.MemoryUtil;

public class JniKeyboardDevice extends KeyboardDevice {
  private int[] ints = new int[512];

  public JniKeyboardDevice() {
    WindowsEnvironmentKeys.setIntArray(this.ints);
    if (KeyboardDevice.handle != 0L) {
      JvmMemberAccessor jvmMemberAccessor;
      KeyboardDevice.timestamp =
          (jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      Functions.class, StringTable.STR_GETKEY.readString()))
              .readLong(Functions.class);
      jvmMemberAccessor.writeObject(Functions.class, KeyboardDevice.handle);
    }
  }

  @Override
  public final void applyLong(long longValue, int intIndex, boolean flag) {
    if (address != 0L) {
      if (intIndex >= 0 && intIndex < this.ints.length) {
        byte byteValue = (byte) (flag ? 1 : 0);
        if (this.ints[intIndex] != byteValue) {
          this.ints[intIndex] = byteValue;
          MemoryUtil.memPutByte(address + intIndex, byteValue);
        }
      }
    }
  }

  @Override
  public void applyDoomsDay(DoomsDay doomsDay) {}

  @Override
  public void applyLong(long longValue, int intIndex) {
    if (address != 0L) {
      if (intIndex >= 0 && intIndex < this.ints.length && this.ints[intIndex] != -1) {
        this.ints[intIndex] = -1;
        MemoryUtil.memPutByte(address + intIndex, (byte) -1);
      }
    }
  }

  @Override
  public boolean matchesLong(long longValue, int intIndex) {
    if (address == 0L) {
      return false;
    } else if (intIndex >= 0 && intIndex < this.ints.length) {
      return (this.ints[intIndex] != -1);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsLong(long longValue, int intIndex) {
    if (address == 0L) {
      return (GLFW.glfwGetKey(longValue, intIndex) == 1);
    } else if (intIndex >= 0 && intIndex < this.ints.length) {
      if (this.ints[intIndex] == -1) {
        return (GLFW.glfwGetKey(longValue, intIndex) == 1);
      } else {
        byte byteValue = (byte) this.ints[intIndex];
        int intValue;
        if (address != 0L) {
          MemoryUtil.memPutByte(address + intIndex, (byte) -1);
          intValue = GLFW.glfwGetKey(longValue, intIndex) == 1 ? 1 : 0;
          MemoryUtil.memPutByte(address + intIndex, byteValue);
        } else {
          this.ints[intIndex] = -1;
          intValue = GLFW.glfwGetKey(longValue, intIndex) == 1 ? 1 : 0;
          this.ints[intIndex] = byteValue;
        }

        return ((intValue != 0));
      }
    } else {
      return (GLFW.glfwGetKey(longValue, intIndex) == 1);
    }
  }

  @Override
  public Object getObject(int intIndex) {
    int intValue;
    return intIndex >= 0 && intIndex < this.ints.length && (intValue = this.ints[intIndex]) != -1
        ? intValue
        : null;
  }

  @Override
  public void setDoomsDay(DoomsDay doomsDay) {}
}
