package com.doomsdayclient.event;

import java.util.function.Function;

public class GameCallbackHookStrategy implements Function {
  public static GameCallbackHookStrategy gameCallbackHookStrategy = new GameCallbackHookStrategy();

  public static void applyObject(Object value) {
    gameCallbackHookStrategy.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
