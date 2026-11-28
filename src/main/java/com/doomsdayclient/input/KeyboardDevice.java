package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import org.lwjgl.glfw.GLFW;

public abstract class KeyboardDevice {
  private static KeyboardDevice keyboardDevice = getKeyboardDevice();
  public static int index;
  public static long address;
  public static long handle;
  public static long timestamp;

  private static KeyboardDevice getKeyboardDevice() {
    KeyboardDevice keyboardDevice2 = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        keyboardDevice2 = (KeyboardDevice) Reflector.getObject(Lwjgl2KeyboardDevice.class);
      } else if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        keyboardDevice2 = (KeyboardDevice) Reflector.getObject(SdlKeyboardDevice.class);
      } else {
        keyboardDevice2 = (KeyboardDevice) Reflector.getObject(JniKeyboardDevice.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InputHookManager.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return keyboardDevice2;
  }

  public static void initialize() {
    keyboardDevice = (KeyboardDevice) Reflector.getObject(GlfwKeyboardDevice.class);
  }

  public static void resetState() {
    keyboardDevice = (KeyboardDevice) Reflector.getObject(JniKeyboardDevice.class);
  }

  public int getInt(KeyNameRegistry keyNameRegistry) {
    return keyNameRegistry.index;
  }

  private static int findInt(KeyNameRegistry keyNameRegistry) {
    return keyNameRegistry == null ? -1 : keyboardDevice.getInt(keyNameRegistry);
  }

  public static final boolean matchesLong(long longValue, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry != null && keyNameRegistry.isActive()) {
      return MouseDevice.matchesLong(longValue, keyNameRegistry);
    } else {
      int intValue;
      return ((intValue = findInt(keyNameRegistry)) >= 0
          && keyboardDevice.containsLong(longValue, intValue));
    }
  }

  public static final boolean supportsLong(long longValue, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry != null && keyNameRegistry.isActive()) {
      return MouseDevice.supportsLong(longValue, keyNameRegistry);
    } else {
      int intValue;
      return ((intValue = findInt(keyNameRegistry)) >= 0
          && keyboardDevice.supportsLong(longValue, intValue));
    }
  }

  public static final void applyLong(
      long longValue, KeyNameRegistry keyNameRegistry, boolean flag) {
    if (keyNameRegistry != null && keyNameRegistry.isActive()) {
      MouseDevice.applyLong(longValue, keyNameRegistry, flag);
    } else {
      int intValue;
      if ((intValue = findInt(keyNameRegistry)) >= 0) {
        keyboardDevice.applyLong(longValue, intValue, flag);
      }
    }
  }

  public static final void applyLong(long longValue, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry != null && keyNameRegistry.isActive()) {
      MouseDevice.applyLong(longValue, keyNameRegistry);
    } else {
      int intValue;
      if ((intValue = findInt(keyNameRegistry)) >= 0) {
        keyboardDevice.applyLong(longValue, intValue);
      }
    }
  }

  public static final boolean containsLong(long longValue, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry != null && keyNameRegistry.isActive()) {
      return MouseDevice.containsLong(longValue, keyNameRegistry);
    } else {
      int intValue;
      return ((intValue = findInt(keyNameRegistry)) >= 0
          && keyboardDevice.matchesLong(longValue, intValue));
    }
  }

  public static final KeyNameRegistry fromInt(int intValue) {
    return keyboardDevice.getKeyNameRegistry(intValue);
  }

  public KeyNameRegistry getKeyNameRegistry(int intValue) {
    return intValue < 0 ? null : KeyCode.getKeyNameRegistry(intValue);
  }

  public static final KeyNameRegistry parseKeyNameRegistry(int intValue) {
    return keyboardDevice.findKeyNameRegistry(intValue);
  }

  public KeyNameRegistry findKeyNameRegistry(int intValue) {
    return KeyCode.parseKeyNameRegistry(intValue);
  }

  public boolean containsLong(long longValue, int intValue) {
    return (GLFW.glfwGetKey(longValue, intValue) == 1);
  }

  public static final void onLong(long longValue) {
    keyboardDevice.setLong(longValue);
  }

  public void setLong(long longValue) {}

  public static final void writeLong(long longValue) {
    keyboardDevice.applyLong(longValue);
  }

  public void applyLong(long longValue) {}

  public static final void applyBoolean(boolean flag) {
    keyboardDevice.setBoolean(flag);
  }

  public void setBoolean(boolean booleanValue) {}

  public static final boolean isValid() {
    return keyboardDevice.isActive();
  }

  public boolean isActive() {
    return false;
  }

  public static final void onDoomsDay(DoomsDay doomsDay) {
    keyboardDevice.applyDoomsDay(doomsDay);
  }

  public static final void writeDoomsDay(DoomsDay doomsDay) {
    keyboardDevice.setDoomsDay(doomsDay);
  }

  public abstract void setDoomsDay(DoomsDay doomsDay);

  public static Object findObject(int intValue) {
    return keyboardDevice.getObject(intValue);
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
      for (int index2 = 0; index2 < 512; index2++) {
        nativeBridge.applyLong(address2 + index2, (byte) -1);
      }
    }
  }
}
