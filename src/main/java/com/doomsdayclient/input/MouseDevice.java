package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import org.lwjgl.glfw.GLFW;

public abstract class MouseDevice {
  private static MouseDevice mouseDevice = getMouseDevice();
  public static int index;
  public static long address;
  public static long handle;
  public static long timestamp;
  public static final int INDEX = 212993;
  public static final int COUNT = 212994;
  public static final int SIZE = 212995;

  private static MouseDevice getMouseDevice() {
    MouseDevice mouseDevice2 = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        mouseDevice2 = (MouseDevice) Reflector.getObject(Lwjgl2MouseDevice.class);
      } else if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        mouseDevice2 = (MouseDevice) Reflector.getObject(SdlMouseDevice.class);
      } else {
        mouseDevice2 = (MouseDevice) Reflector.getObject(JniMouseDevice.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InputHookManager.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return mouseDevice2;
  }

  public static void initialize() {
    mouseDevice = (MouseDevice) Reflector.getObject(GlfwMouseDevice.class);
  }

  public static void resetState() {
    mouseDevice = (MouseDevice) Reflector.getObject(JniMouseDevice.class);
  }

  public static final void onDoomsDay(DoomsDay doomsDay) {
    mouseDevice.setDoomsDay(doomsDay);
  }

  public abstract void setDoomsDay(DoomsDay doomsDay);

  public int getInt(KeyNameRegistry keyNameRegistry) {
    return -100 - keyNameRegistry.index;
  }

  public static boolean matchesLong(long longValue, KeyNameRegistry keyNameRegistry) {
    int intValue;
    return ((intValue = mouseDevice.getInt(keyNameRegistry)) >= 0
        && mouseDevice.containsLong(longValue, intValue));
  }

  public static boolean supportsLong(long longValue, KeyNameRegistry keyNameRegistry) {
    int intValue;
    return ((intValue = mouseDevice.getInt(keyNameRegistry)) >= 0
        && mouseDevice.supportsLong(longValue, intValue));
  }

  public static void applyLong(long longValue, KeyNameRegistry keyNameRegistry, boolean flag) {
    int intValue;
    if ((intValue = mouseDevice.getInt(keyNameRegistry)) >= 0) {
      mouseDevice.applyLong(longValue, intValue, flag);
    }
  }

  public static void applyLong(long longValue, KeyNameRegistry keyNameRegistry) {
    int intValue;
    if ((intValue = mouseDevice.getInt(keyNameRegistry)) >= 0) {
      mouseDevice.applyLong(longValue, intValue);
    }
  }

  public static boolean containsLong(long longValue, KeyNameRegistry keyNameRegistry) {
    int intValue;
    return ((intValue = mouseDevice.getInt(keyNameRegistry)) >= 0
        && mouseDevice.matchesLong(longValue, intValue));
  }

  public boolean containsLong(long longValue, int intValue) {
    return (GLFW.glfwGetMouseButton(longValue, intValue) == 1);
  }

  public static final void writeLong(long longValue, int intValue) {
    mouseDevice.updateLong(longValue, intValue);
  }

  public void updateLong(long longValue, int intValue) {
    GLFW.glfwSetInputMode(longValue, 208897, intValue);
  }

  public static final void updateLong(long longValue, double[] doubles, double[] doubles2) {
    mouseDevice.applyLong(longValue, doubles, doubles2);
  }

  public void applyLong(long longValue, double[] doubles, double[] doubles2) {
    GLFW.glfwGetCursorPos(longValue, doubles, doubles2);
  }

  public static final double getDouble(long longValue) {
    double[] doubleValues = new double[1];
    double[] doubleValues2 = new double[1];
    mouseDevice.applyLong(longValue, doubleValues, doubleValues2);
    return doubleValues[0];
  }

  public static final double findDouble(long longValue) {
    double[] doubleValues = new double[1];
    double[] doubleValues2 = new double[1];
    mouseDevice.applyLong(longValue, doubleValues, doubleValues2);
    return doubleValues2[0];
  }

  public static final void updateLong(long longValue, double doubleValue, double doubleValue2) {
    mouseDevice.applyLong(longValue, doubleValue, doubleValue2);
  }

  public void applyLong(long longValue, double doubleValue, double doubleValue2) {
    GLFW.glfwSetCursorPos(longValue, doubleValue, doubleValue2);
  }

  public static final boolean supportsLong(long longValue) {
    return mouseDevice.matchesLong(longValue);
  }

  public boolean matchesLong(long longValue) {
    return (GLFW.glfwGetInputMode(longValue, 208897) == 212995);
  }

  public static final int buildInt() {
    return mouseDevice.getInt();
  }

  public int getInt() {
    return 0;
  }

  public static final int createInt() {
    return mouseDevice.readInt();
  }

  public int readInt() {
    return 0;
  }

  public static final void writeDoomsDay(DoomsDay doomsDay) {
    mouseDevice.applyDoomsDay(doomsDay);
  }

  public static Object findObject(int intValue) {
    return mouseDevice.getObject(intValue);
  }

  public abstract Object getObject(int intValue);

  public abstract void applyDoomsDay(DoomsDay doomsDay);

  public abstract void applyLong(long longValue, int intValue, boolean flag);

  public abstract void applyLong(long longValue, int intValue);

  public abstract boolean matchesLong(long longValue, int intValue);

  public abstract boolean supportsLong(long longValue, int intValue);

  public static void applyNativeBridge(NativeBridge nativeBridge, long address2, long handle2) {
    address = address2;
    handle = handle2;
    if (nativeBridge != null && address2 != 0L) {
      for (int index2 = 0; index2 < 32; index2++) {
        nativeBridge.applyLong(address2 + index2, (byte) -1);
      }
    }
  }
}
