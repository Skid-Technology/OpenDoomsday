package com.doomsdayclient.input;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.input.callback.GlfwCharCallbackProxy;
import com.doomsdayclient.input.callback.GlfwCharModsCallbackProxy;
import com.doomsdayclient.input.callback.GlfwCursorPosCallbackProxy;
import com.doomsdayclient.input.callback.GlfwDropCallbackProxy;
import com.doomsdayclient.input.callback.GlfwKeyCallbackProxy;
import com.doomsdayclient.input.callback.GlfwMouseButtonCallbackProxy;
import com.doomsdayclient.input.callback.GlfwScrollCallbackProxy;
import com.doomsdayclient.input.callback.GlfwWindowFocusCallbackProxy;
import com.doomsdayclient.input.callback.IxerisDispatcherBridge;
import com.doomsdayclient.input.callback.IxerisGlfwDispatcher;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import org.lwjgl.Version;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFW.Functions;
import org.lwjgl.glfw.GLFWCharCallback;
import org.lwjgl.glfw.GLFWCharCallbackI;
import org.lwjgl.glfw.GLFWCharModsCallback;
import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWCursorPosCallbackI;
import org.lwjgl.glfw.GLFWDropCallback;
import org.lwjgl.glfw.GLFWDropCallbackI;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallbackI;
import org.lwjgl.glfw.GLFWScrollCallback;
import org.lwjgl.glfw.GLFWScrollCallbackI;
import org.lwjgl.glfw.GLFWWindowFocusCallback;
import org.lwjgl.glfw.GLFWWindowFocusCallbackI;
import org.lwjgl.system.Callback;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryUtil;

public class GlfwInputHook extends InputHookManager {
  private GlfwKeyCallbackProxy glfwKeyCallbackProxy;
  public GlfwCharModsCallbackProxy glfwCharModsCallbackProxy;
  private GlfwCharCallbackProxy glfwCharCallbackProxy;
  private GlfwCursorPosCallbackProxy glfwCursorPosCallbackProxy;
  private GlfwMouseButtonCallbackProxy glfwMouseButtonCallbackPro;
  private GlfwScrollCallbackProxy glfwScrollCallbackProxy;
  private GlfwDropCallbackProxy glfwDropCallbackProxy;
  private GlfwWindowFocusCallbackProxy glfwWindowFocusCallbackPro;
  private long address;
  private long handle;
  private long timestamp;
  private long startTime;
  private long lastTime;
  private long duration;
  private long pointer;
  private long windowHandle;
  private GLFWKeyCallbackI gLFWKeyCallbackI = null;
  private GLFWCharModsCallbackI gLFWCharModsCallbackI = null;
  private GLFWCharCallbackI gLFWCharCallbackI = null;
  private GLFWCursorPosCallbackI gLFWCursorPosCallbackI = null;
  private GLFWMouseButtonCallbackI gLFWMouseButtonCallbackI = null;
  private GLFWScrollCallbackI gLFWScrollCallbackI = null;
  private GLFWDropCallbackI gLFWDropCallbackI = null;
  private GLFWWindowFocusCallbackI gLFWWindowFocusCallbackI = null;
  private static boolean enabled = false;
  private boolean active;
  private boolean visible;
  private static Boolean booleanRef;

  private void refresh() {
    long longValue = super.doomsDay.moduleManager.minecraftBridge.gameWindowTimer.getLong();
    if (booleanRef == null) {
      String version;
      int length = (version = Version.getVersion()).length();

      for (int versionIndex = 0; versionIndex < version.length(); versionIndex++) {
        char character;
        if ((character = version.charAt(versionIndex)) != '.' && !Character.isDigit(character)) {
          length = versionIndex;
          break;
        }
      }

      version = version.substring(0, length);
      booleanRef =
          MinecraftVersion.getInt(new ProtectedString(version), StringTable.STR_3_2_1) <= 0;
    }

    if (booleanRef) {
      this.address = JNI.invokePPP(Functions.SetKeyCallback, longValue, 0L);
      this.handle = JNI.invokePPP(Functions.SetCharModsCallback, longValue, 0L);
      this.timestamp = JNI.invokePPP(Functions.SetCharCallback, longValue, 0L);
      this.startTime = JNI.invokePPP(Functions.SetCursorPosCallback, longValue, 0L);
      this.lastTime = JNI.invokePPP(Functions.SetMouseButtonCallback, longValue, 0L);
      this.duration = JNI.invokePPP(Functions.SetScrollCallback, longValue, 0L);
      this.pointer = JNI.invokePPP(Functions.SetDropCallback, longValue, 0L);
      this.windowHandle = JNI.invokePPP(Functions.SetWindowFocusCallback, longValue, 0L);
    } else {
      this.address = JNI.invokePPP(longValue, 0L, Functions.SetKeyCallback);
      this.handle = JNI.invokePPP(longValue, 0L, Functions.SetCharModsCallback);
      this.timestamp = JNI.invokePPP(longValue, 0L, Functions.SetCharCallback);
      this.startTime = JNI.invokePPP(longValue, 0L, Functions.SetCursorPosCallback);
      this.lastTime = JNI.invokePPP(longValue, 0L, Functions.SetMouseButtonCallback);
      this.duration = JNI.invokePPP(longValue, 0L, Functions.SetScrollCallback);
      this.pointer = JNI.invokePPP(longValue, 0L, Functions.SetDropCallback);
      this.windowHandle = JNI.invokePPP(longValue, 0L, Functions.SetWindowFocusCallback);
    }

    this.gLFWKeyCallbackI = Callback.get(this.address);
    if (this.handle != 0L) {
      this.gLFWCharModsCallbackI = Callback.get(this.handle);
    }

    if (this.timestamp != 0L) {
      this.gLFWCharCallbackI = Callback.get(this.timestamp);
    }

    this.gLFWCursorPosCallbackI = Callback.get(this.startTime);
    this.gLFWMouseButtonCallbackI = Callback.get(this.lastTime);
    this.gLFWScrollCallbackI = Callback.get(this.duration);
    this.gLFWDropCallbackI = null;
    if (this.pointer != 0L) {
      this.gLFWDropCallbackI = Callback.get(this.pointer);
    }

    this.gLFWWindowFocusCallbackI = Callback.get(this.windowHandle);
  }

  private static long createLong(long longValue, long longValue2) {
    if (enabled) {
      long setCursorPosCallback = Functions.SetCursorPosCallback;
      return JNI.invokePPP(longValue, longValue2, setCursorPosCallback);
    } else {
      return GLFW.nglfwSetCursorPosCallback(longValue, longValue2);
    }
  }

  private static long computeLong(long longValue, long longValue2) {
    if (enabled) {
      long setKeyCallback = Functions.SetKeyCallback;
      return JNI.invokePPP(longValue, longValue2, setKeyCallback);
    } else {
      return GLFW.nglfwSetKeyCallback(longValue, longValue2);
    }
  }

  private static long findLong(long longValue, long longValue2) {
    if (enabled) {
      long setCharCallback = Functions.SetCharCallback;
      return JNI.invokePPP(longValue, longValue2, setCharCallback);
    } else {
      return GLFW.nglfwSetCharCallback(longValue, longValue2);
    }
  }

  private static long readLong(long longValue, long longValue2) {
    if (enabled) {
      long setCharModsCallback = Functions.SetCharModsCallback;
      return JNI.invokePPP(longValue, longValue2, setCharModsCallback);
    } else {
      return GLFW.nglfwSetCharModsCallback(longValue, longValue2);
    }
  }

  private static long getLong(long longValue, long longValue2) {
    if (enabled) {
      long setMouseButtonCallback = Functions.SetMouseButtonCallback;
      return JNI.invokePPP(longValue, longValue2, setMouseButtonCallback);
    } else {
      return GLFW.nglfwSetMouseButtonCallback(longValue, longValue2);
    }
  }

  private static long buildLong(long longValue, long longValue2) {
    if (enabled) {
      long setScrollCallback = Functions.SetScrollCallback;
      return JNI.invokePPP(longValue, longValue2, setScrollCallback);
    } else {
      return GLFW.nglfwSetScrollCallback(longValue, longValue2);
    }
  }

  private static long createLong2(long longValue, long longValue2) {
    if (enabled) {
      long setDropCallback = Functions.SetDropCallback;
      return JNI.invokePPP(longValue, longValue2, setDropCallback);
    } else {
      return GLFW.nglfwSetDropCallback(longValue, longValue2);
    }
  }

  private static long createLong3(long longValue, long longValue2) {
    if (enabled) {
      long setWindowFocusCallback = Functions.SetWindowFocusCallback;
      return JNI.invokePPP(longValue, longValue2, setWindowFocusCallback);
    } else {
      return GLFW.nglfwSetWindowFocusCallback(longValue, longValue2);
    }
  }

  @Override
  public boolean isActive() {
    return (this.glfwKeyCallbackProxy != null);
  }

  private static GLFWKeyCallback createGLFWKeyCallback(
      long longValue, GLFWKeyCallbackI gLFWKeyCallbackI2) {
    return enabled
        ? GLFWKeyCallback.createSafe(
            computeLong(longValue, MemoryUtil.memAddressSafe(gLFWKeyCallbackI2)))
        : GLFW.glfwSetKeyCallback(longValue, gLFWKeyCallbackI2);
  }

  private static GLFWCharCallback createGLFWCharCallback(
      long longValue, GLFWCharCallbackI gLFWCharCallbackI2) {
    return enabled
        ? GLFWCharCallback.createSafe(
            findLong(longValue, MemoryUtil.memAddressSafe(gLFWCharCallbackI2)))
        : GLFW.glfwSetCharCallback(longValue, gLFWCharCallbackI2);
  }

  private static GLFWCharModsCallback createGLFWCharModsCallba(
      long longValue, GLFWCharModsCallbackI gLFWCharModsCallbackI2) {
    return enabled
        ? GLFWCharModsCallback.createSafe(
            readLong(longValue, MemoryUtil.memAddressSafe(gLFWCharModsCallbackI2)))
        : GLFW.glfwSetCharModsCallback(longValue, gLFWCharModsCallbackI2);
  }

  private static GLFWCursorPosCallback createGLFWCursorPosCallb(
      long longValue, GLFWCursorPosCallbackI gLFWCursorPosCallbackI2) {
    return enabled
        ? GLFWCursorPosCallback.createSafe(
            createLong(longValue, MemoryUtil.memAddressSafe(gLFWCursorPosCallbackI2)))
        : GLFW.glfwSetCursorPosCallback(longValue, gLFWCursorPosCallbackI2);
  }

  private static GLFWMouseButtonCallback createGLFWMouseButtonCal(
      long longValue, GLFWMouseButtonCallbackI gLFWMouseButtonCallbackI2) {
    return enabled
        ? GLFWMouseButtonCallback.createSafe(
            getLong(longValue, MemoryUtil.memAddressSafe(gLFWMouseButtonCallbackI2)))
        : GLFW.glfwSetMouseButtonCallback(longValue, gLFWMouseButtonCallbackI2);
  }

  private static GLFWScrollCallback createGLFWScrollCallback(
      long longValue, GLFWScrollCallbackI gLFWScrollCallbackI2) {
    return enabled
        ? GLFWScrollCallback.createSafe(
            buildLong(longValue, MemoryUtil.memAddressSafe(gLFWScrollCallbackI2)))
        : GLFW.glfwSetScrollCallback(longValue, gLFWScrollCallbackI2);
  }

  private static GLFWDropCallback createGLFWDropCallback(
      long longValue, GLFWDropCallbackI gLFWDropCallbackI2) {
    return enabled
        ? GLFWDropCallback.createSafe(
            createLong2(longValue, MemoryUtil.memAddressSafe(gLFWDropCallbackI2)))
        : GLFW.glfwSetDropCallback(longValue, gLFWDropCallbackI2);
  }

  private static GLFWWindowFocusCallback createGLFWWindowFocusCal(
      long longValue, GLFWWindowFocusCallbackI gLFWWindowFocusCallbackI2) {
    return enabled
        ? GLFWWindowFocusCallback.createSafe(
            createLong3(longValue, MemoryUtil.memAddressSafe(gLFWWindowFocusCallbackI2)))
        : GLFW.glfwSetWindowFocusCallback(longValue, gLFWWindowFocusCallbackI2);
  }

  @Override
  public void tick() {
    try {
      long longValue = super.doomsDay.moduleManager.minecraftBridge.gameWindowTimer.getLong();
      if (this.address != 0L) {
        computeLong(longValue, this.address);
      } else if (this.gLFWKeyCallbackI != null) {
        createGLFWKeyCallback(longValue, this.gLFWKeyCallbackI);
      }

      if (this.timestamp != 0L) {
        findLong(longValue, this.timestamp);
      } else if (this.gLFWCharCallbackI != null) {
        createGLFWCharCallback(longValue, this.gLFWCharCallbackI);
      }

      if (this.handle != 0L) {
        readLong(longValue, this.handle);
      } else if (this.gLFWCharModsCallbackI != null) {
        createGLFWCharModsCallba(longValue, this.gLFWCharModsCallbackI);
      }

      if (this.startTime != 0L) {
        createLong(longValue, this.startTime);
      } else if (this.gLFWCursorPosCallbackI != null) {
        createGLFWCursorPosCallb(longValue, this.gLFWCursorPosCallbackI);
      }

      if (this.lastTime != 0L) {
        getLong(longValue, this.lastTime);
      } else if (this.gLFWMouseButtonCallbackI != null) {
        createGLFWMouseButtonCal(longValue, this.gLFWMouseButtonCallbackI);
      }

      if (this.duration != 0L) {
        buildLong(longValue, this.duration);
      } else if (this.gLFWScrollCallbackI != null) {
        createGLFWScrollCallback(longValue, this.gLFWScrollCallbackI);
      }

      if (this.pointer != 0L) {
        createLong2(longValue, this.pointer);
      } else if (this.gLFWDropCallbackI != null) {
        createGLFWDropCallback(longValue, this.gLFWDropCallbackI);
      }

      if (this.windowHandle != 0L) {
        createLong3(longValue, this.windowHandle);
      } else if (this.gLFWWindowFocusCallbackI != null) {
        createGLFWWindowFocusCal(longValue, this.gLFWWindowFocusCallbackI);
      }

      try {
        if (this.visible) {
          Class<JNI> classValue = JNI.class;
          NativeBridge nativeBridge = super.doomsDay.nativeBridge;
          Object[] request = new Object[3];
          long[] longValues = new long[] {218L};
          request[0] = longValues;
          request[1] = classValue;
          request[2] = new long[] {RenderSystemSettings.isSupported() ? 1 : 0};
          nativeBridge.doomsDay.getObject(request);
        }
      } catch (Throwable exception) {
        ClientLog.resetState();
      }

      try {
        if (this.active) {
          super.doomsDay.nativeBridge.tick();
        }
      } catch (Throwable exception2) {
        ClientLog.resetState();
      }

      if (KeyboardDevice.timestamp != 0L) {
        Reflector.createJvmMemberAccessor(Functions.class, StringTable.STR_GETKEY.readString())
            .writeObject(Functions.class, KeyboardDevice.timestamp);
      }

      if (MouseDevice.timestamp != 0L) {
        Reflector.createJvmMemberAccessor(
                Functions.class, StringTable.STR_GETMOUSEBUTTON.readString())
            .writeObject(Functions.class, MouseDevice.timestamp);
      }

      if (!ClientConfig.enabled12) {
        if (this.glfwKeyCallbackProxy != null) {
          Callback.free(this.glfwKeyCallbackProxy.getLong());
          if (this.glfwCharModsCallbackProxy != null) {
            Callback.free(this.glfwCharModsCallbackProxy.getLong());
          }

          if (this.glfwCharCallbackProxy != null) {
            Callback.free(this.glfwCharCallbackProxy.getLong());
          }

          Callback.free(this.glfwCursorPosCallbackProxy.getLong());
          Callback.free(this.glfwMouseButtonCallbackPro.getLong());
          Callback.free(this.glfwScrollCallbackProxy.getLong());
          if (this.glfwDropCallbackProxy != null) {
            Callback.free(this.glfwDropCallbackProxy.getLong());
          }

          Callback.free(this.glfwWindowFocusCallbackPro.getLong());
          this.glfwKeyCallbackProxy = null;
          this.glfwCharModsCallbackProxy = null;
          this.glfwCharCallbackProxy = null;
          this.glfwCursorPosCallbackProxy = null;
          this.glfwMouseButtonCallbackPro = null;
          this.glfwScrollCallbackProxy = null;
          this.glfwDropCallbackProxy = null;
          this.glfwWindowFocusCallbackPro = null;
        }

        return;
      }
    } catch (Throwable exception3) {
      ClientLog.resetState();
    }
  }

  @Override
  public void execute() {
    if (this.glfwKeyCallbackProxy == null) {
      GlfwInputHook glfwInputHook = this;
      if (super.doomsDay.moduleManager != null
          && super.doomsDay.moduleManager.minecraftBridge != null
          && super.doomsDay.moduleManager.minecraftBridge.gameWindowTimer != null) {
        long longValue = super.doomsDay.moduleManager.minecraftBridge.gameWindowTimer.getLong();

        try {
          enabled = ClientState.valid;
          if (ClientState.cached) {
            try {
              IxerisDispatcherBridge ixerisDispatcherBridge =
                  ClientState.cached
                      ? (IxerisDispatcherBridge) Reflector.getObject(IxerisGlfwDispatcher.class)
                      : new IxerisDispatcherBridge();
              glfwInputHook.gLFWKeyCallbackI =
                  (GLFWKeyCallbackI) ixerisDispatcherBridge.findObject(longValue);
              glfwInputHook.gLFWCharModsCallbackI =
                  (GLFWCharModsCallbackI) ixerisDispatcherBridge.fromLong(longValue);
              glfwInputHook.gLFWCharCallbackI =
                  (GLFWCharCallbackI) ixerisDispatcherBridge.parseObject(longValue);
              glfwInputHook.gLFWCursorPosCallbackI =
                  (GLFWCursorPosCallbackI) ixerisDispatcherBridge.getObject(longValue);
              glfwInputHook.gLFWMouseButtonCallbackI =
                  (GLFWMouseButtonCallbackI) ixerisDispatcherBridge.createObject(longValue);
              glfwInputHook.gLFWScrollCallbackI =
                  (GLFWScrollCallbackI) ixerisDispatcherBridge.lookupObject(longValue);
              glfwInputHook.gLFWDropCallbackI =
                  (GLFWDropCallbackI) ixerisDispatcherBridge.getObject2(longValue);
              glfwInputHook.gLFWWindowFocusCallbackI =
                  (GLFWWindowFocusCallbackI) ixerisDispatcherBridge.getObject3(longValue);
            } catch (Throwable exception) {
              ClientLog.applyThrowable(exception);
              glfwInputHook.refresh();
            }
          } else {
            glfwInputHook.refresh();
          }
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
          JvmMemberAccessor jvmMemberAccessor;
          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(GLFW.class, StringTable.STR_MGLFWKEYCALLBACK))
              != null) {
            this.gLFWKeyCallbackI = (GLFWKeyCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      GLFW.class, StringTable.STR_MGLFWCHARMODSCALLBACK))
              != null) {
            this.gLFWCharModsCallbackI =
                (GLFWCharModsCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      GLFW.class, StringTable.STR_MGLFWCURSORPOSCALLBACK))
              != null) {
            this.gLFWCursorPosCallbackI =
                (GLFWCursorPosCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      GLFW.class, StringTable.STR_MGLFWMOUSEBUTTONCALLBACK))
              != null) {
            this.gLFWMouseButtonCallbackI =
                (GLFWMouseButtonCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      GLFW.class, StringTable.STR_MGLFWSCROLLCALLBACK))
              != null) {
            this.gLFWScrollCallbackI =
                (GLFWScrollCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(GLFW.class, StringTable.STR_MGLFWDROPCALLBACK))
              != null) {
            this.gLFWDropCallbackI = (GLFWDropCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }

          if ((jvmMemberAccessor =
                  Reflector.createJvmMemberAccessor(
                      GLFW.class, StringTable.STR_MGLFWWINDOWFOCUSCALLBACK))
              != null) {
            this.gLFWWindowFocusCallbackI =
                (GLFWWindowFocusCallbackI) jvmMemberAccessor.readObject(GLFW.class);
          }
        }

        GLFWKeyCallbackI gLFWKeyCallbackI2 = this.gLFWKeyCallbackI;
        this.glfwKeyCallbackProxy = new GlfwKeyCallbackProxy(gLFWKeyCallbackI2);
        if (this.gLFWCharModsCallbackI != null) {
          GLFWCharModsCallbackI gLFWCharModsCallbackI2 = this.gLFWCharModsCallbackI;
          this.glfwCharModsCallbackProxy = new GlfwCharModsCallbackProxy(gLFWCharModsCallbackI2);
        }

        if (this.gLFWCharCallbackI != null) {
          GLFWCharCallbackI gLFWCharCallbackI2 = this.gLFWCharCallbackI;
          this.glfwCharCallbackProxy = new GlfwCharCallbackProxy(gLFWCharCallbackI2, this);
        }

        GLFWCursorPosCallbackI gLFWCursorPosCallbackI2 = this.gLFWCursorPosCallbackI;
        this.glfwCursorPosCallbackProxy = new GlfwCursorPosCallbackProxy(gLFWCursorPosCallbackI2);
        GLFWMouseButtonCallbackI gLFWMouseButtonCallbackI2 = this.gLFWMouseButtonCallbackI;
        this.glfwMouseButtonCallbackPro =
            new GlfwMouseButtonCallbackProxy(gLFWMouseButtonCallbackI2);
        GLFWScrollCallbackI gLFWScrollCallbackI2 = this.gLFWScrollCallbackI;
        this.glfwScrollCallbackProxy = new GlfwScrollCallbackProxy(gLFWScrollCallbackI2);
        if (this.gLFWDropCallbackI != null) {
          GLFWDropCallbackI gLFWDropCallbackI2 = this.gLFWDropCallbackI;
          this.glfwDropCallbackProxy = new GlfwDropCallbackProxy(gLFWDropCallbackI2);
        }

        GLFWWindowFocusCallbackI gLFWWindowFocusCallbackI2 = this.gLFWWindowFocusCallbackI;
        this.glfwWindowFocusCallbackPro =
            new GlfwWindowFocusCallbackProxy(gLFWWindowFocusCallbackI2);

        try {
          computeLong(longValue, glfwInputHook.glfwKeyCallbackProxy.getLong());
          if (glfwInputHook.glfwCharModsCallbackProxy != null) {
            readLong(longValue, glfwInputHook.glfwCharModsCallbackProxy.getLong());
          }

          if (glfwInputHook.glfwCharCallbackProxy != null) {
            findLong(longValue, glfwInputHook.glfwCharCallbackProxy.getLong());
          }

          createLong(longValue, glfwInputHook.glfwCursorPosCallbackProxy.getLong());
          getLong(longValue, glfwInputHook.glfwMouseButtonCallbackPro.getLong());
          buildLong(longValue, glfwInputHook.glfwScrollCallbackProxy.getLong());
          if (glfwInputHook.glfwDropCallbackProxy != null) {
            createLong2(longValue, glfwInputHook.glfwDropCallbackProxy.getLong());
          }

          createLong3(longValue, glfwInputHook.glfwWindowFocusCallbackPro.getLong());
        } catch (Throwable exception3) {
          createGLFWKeyCallback(longValue, this.glfwKeyCallbackProxy);
          if (this.glfwCharModsCallbackProxy != null) {
            createGLFWCharModsCallba(longValue, this.glfwCharModsCallbackProxy);
          }

          if (this.glfwCharCallbackProxy != null) {
            createGLFWCharCallback(longValue, this.glfwCharCallbackProxy);
          }

          createGLFWCursorPosCallb(longValue, this.glfwCursorPosCallbackProxy);
          createGLFWMouseButtonCal(longValue, this.glfwMouseButtonCallbackPro);
          createGLFWScrollCallback(longValue, this.glfwScrollCallbackProxy);
          if (this.glfwDropCallbackProxy != null) {
            createGLFWDropCallback(longValue, this.glfwDropCallbackProxy);
          }

          createGLFWWindowFocusCal(longValue, this.glfwWindowFocusCallbackPro);
        }

        if (ClientConfig.enabled8) {
          ClientLog.setProtectedCharSeque(StringTable.STR_KM_NO_HOOK);
          return;
        }

        if (!WindowsEnvironmentKeys.isActive3() && !WindowsEnvironmentKeys.canRun()) {
          if (WindowsEnvironmentKeys.isSupported() && !WindowsEnvironmentKeys.isActive()) {
            super.doomsDay.nativeBridge.update();
            this.active = true;
            KeyboardDevice.resetState();
            MouseDevice.resetState();
            ClientLog.setProtectedCharSeque(StringTable.STR_KM_USING_NEW_HOOK);
            return;
          }

          if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, MinecraftVersion.V1_21_11)) {
            this.installLegacyHook();

            this.visible = true;
            KeyboardDevice.resetState();
            MouseDevice.resetState();
            ClientLog.setProtectedCharSeque(StringTable.STR_KM_USING_OLD_HOOK);
            return;
          }

          if (WindowsEnvironmentKeys.isSupported()
              && (WindowsEnvironmentKeys.isReady() || WindowsEnvironmentKeys.isValid())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_KM_NO_HOOK);
            return;
          }

          KeyboardDevice.initialize();
          MouseDevice.initialize();
          ClientLog.setProtectedCharSeque(StringTable.STR_KM_USING_DIRECT_BUTTONS);
        }
      }
    }
  }

  @Override
  public void applyLong(long longValue, int intValue, int intValue2) {
    if (this.glfwMouseButtonCallbackPro != null) {
      this.glfwMouseButtonCallbackPro.gLFWMouseButtonCallbackI.invoke(
          longValue, intValue, intValue2, 0);
    }
  }

  private void installLegacyHook() {
    Class<JNI> classValue = JNI.class;
    NativeBridge nativeBridge = super.doomsDay.nativeBridge;
    Object[] request = new Object[7];
    long[] longValues = new long[] {216L};
    request[0] = longValues;
    request[1] = classValue;
    request[2] = new long[] {0L};
    request[3] = new long[] {RenderSystemSettings.isSupported() ? 1 : 0};
    request[4] = new long[] {Functions.GetMouseButton};
    request[5] = new long[] {Functions.GetKey};
    if (!WindowsEnvironmentKeys.isSupported()) {
      ProtectedString text;
      if ((text = WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_LIBRARY_PATH))
          == null) {
        return;
      }

      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder(text)).appendChar('/');
      if (WindowsEnvironmentKeys.canRun()) {
        builder.appendProtectedCharSeque(StringTable.protectedString78);
      } else if (WindowsEnvironmentKeys.isValid()) {
        builder.appendProtectedCharSeque(StringTable.protectedString80);
      } else {
        builder.appendProtectedCharSeque(StringTable.protectedString79);
      }

      request[6] = builder.getProtectedString().computeByteArray();
    }

    long[] longs = (long[]) nativeBridge.doomsDay.getObject(request);
    KeyboardDevice.applyNativeBridge(nativeBridge, longs[0], 0L);
    MouseDevice.applyNativeBridge(nativeBridge, longs[1], 0L);
  }
}
