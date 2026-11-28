package com.doomsdayclient.input.callback;

import me.decce.ixeris.core.glfw.callback_dispatcher.CharCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.CharModsCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.CursorPosCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.DropCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.KeyCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.MouseButtonCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.ScrollCallbackDispatcher;
import me.decce.ixeris.core.glfw.callback_dispatcher.WindowFocusCallbackDispatcher;

public class IxerisGlfwDispatcher extends IxerisDispatcherBridge {
  @Override
  public final Object getObject(long longValue) {
    return CursorPosCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object findObject(long longValue) {
    return KeyCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object fromLong(long longValue) {
    return CharModsCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object parseObject(long longValue) {
    return CharCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object createObject(long longValue) {
    return MouseButtonCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object lookupObject(long longValue) {
    return ScrollCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object getObject2(long longValue) {
    return DropCallbackDispatcher.get(longValue).lastCallback;
  }

  @Override
  public final Object getObject3(long longValue) {
    return WindowFocusCallbackDispatcher.get(longValue).lastCallback;
  }
}
