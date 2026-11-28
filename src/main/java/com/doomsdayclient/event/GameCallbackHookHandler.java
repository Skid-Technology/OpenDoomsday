package com.doomsdayclient.event;

public class GameCallbackHookHandler {
  public static GameCallbackHookHandler gameCallbackHookHandler = new GameCallbackHookHandler();

  public static boolean isValid() {
    return gameCallbackHookHandler.isActive();
  }

  public boolean isActive() {
    return false;
  }
}
