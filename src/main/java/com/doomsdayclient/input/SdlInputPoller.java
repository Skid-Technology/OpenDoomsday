package com.doomsdayclient.input;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.concurrent.LockGuard;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import org.lwjgl.sdl.SDLKeyboard;
import org.lwjgl.sdl.SDLMouse;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class SdlInputPoller {
  public static volatile Thread thread;
  private static final FastArrayList FAST_ARRAY_LIST = new FastArrayList();

  public static boolean matchesInt(int intValue) {
    if (intValue < 0) {
      return false;
    } else {
      ByteBuffer buffer;
      return ((buffer = SDLKeyboard.SDL_GetKeyboardState()) != null
          && intValue < buffer.capacity()
          && buffer.get(intValue) != 0);
    }
  }

  public static boolean supportsInt(int intValue) {
    if (intValue <= 0) {
      return false;
    } else {
      return ((SdlMouseJniBridge.createInt(0L, 0L) & 1 << intValue - 1) != 0);
    }
  }

  public static void applyDoubleArray(double[] doubles, double[] doubles2) {
    MemoryStack memoryStack = MemoryStack.stackPush();

    try {
      FloatBuffer buffer = memoryStack.mallocFloat(1);
      FloatBuffer buffer2 = memoryStack.mallocFloat(1);
      SdlMouseJniBridge.createInt(MemoryUtil.memAddress(buffer), MemoryUtil.memAddress(buffer2));
      doubles[0] = buffer.get(0);
      doubles2[0] = buffer2.get(0);
    } finally {
      memoryStack.pop();
    }
  }

  private static boolean isActive() {
    return (thread == Thread.currentThread());
  }

  private static void setLockGuard(LockGuard lockGuard) {
    synchronized (FAST_ARRAY_LIST) {
      FAST_ARRAY_LIST.matchesObject(lockGuard);
    }
  }

  public static void initialize() {
    LockGuard[] lockGuards;
    synchronized (FAST_ARRAY_LIST) {
      if (FAST_ARRAY_LIST.getIndex() == 0) {
        return;
      }

      lockGuards = new LockGuard[FAST_ARRAY_LIST.getIndex()];

      for (int lockGuardIndex = 0; lockGuardIndex < lockGuards.length; lockGuardIndex++) {
        lockGuards[lockGuardIndex] = (LockGuard) FAST_ARRAY_LIST.getObject(lockGuardIndex);
      }

      FAST_ARRAY_LIST.update();
    }

    for (int lockGuardIndex2 = 0; lockGuardIndex2 < lockGuards.length; lockGuardIndex2++) {
      try {
        lockGuards[lockGuardIndex2].run();
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  public static void applyLong(long address, int index) {
    if (isActive()) {
      SdlPollTask sdlPollTask;
      (sdlPollTask = new SdlPollTask((byte) 0)).address = address;
      sdlPollTask.index = index;
      setLockGuard(sdlPollTask);
    } else {
      updateLong(address, index);
    }
  }

  public static void applyLong(long address, float x, float y) {
    if (isActive()) {
      SdlMousePollTask sdlMousePollTask;
      (sdlMousePollTask = new SdlMousePollTask((byte) 0)).address = address;
      sdlMousePollTask.x = x;
      sdlMousePollTask.y = y;
      setLockGuard(sdlMousePollTask);
    } else {
      SDLMouse.SDL_WarpMouseInWindow(address, x, y);
    }
  }

  private static void updateLong(long longValue, int intValue) {
    if (intValue == 212995) {
      SDLMouse.SDL_SetWindowRelativeMouseMode(longValue, true);
    } else {
      SDLMouse.SDL_SetWindowRelativeMouseMode(longValue, false);
      if (intValue == 212994) {
        SDLMouse.SDL_HideCursor();
      } else {
        SDLMouse.SDL_ShowCursor();
      }
    }
  }

  public static void writeLong(long longValue, int intValue) {
    updateLong(longValue, intValue);
  }
}
