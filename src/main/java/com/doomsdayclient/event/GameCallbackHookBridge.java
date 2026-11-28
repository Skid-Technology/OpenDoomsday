package com.doomsdayclient.event;

public class GameCallbackHookBridge {
  public static GameCallbackHookBridge gameCallbackHookBridge = new GameCallbackHookBridge();

  public static boolean supportsString(String text) {
    return gameCallbackHookBridge.matchesString(text);
  }

  public boolean matchesString(String text) {
    return false;
  }
}
