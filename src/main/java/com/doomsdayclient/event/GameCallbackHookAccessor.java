package com.doomsdayclient.event;

import java.util.function.Function;

public class GameCallbackHookAccessor implements Function {
  public static GameCallbackHookAccessor gameCallbackHookAccessor = new GameCallbackHookAccessor();

  public static boolean supportsObject(Object value) {
    return gameCallbackHookAccessor.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.matchesObject(value) ? this : null;
  }
}
