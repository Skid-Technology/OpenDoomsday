package com.doomsdayclient.event;

public class GameCallbackHookProvider {
  public static GameCallbackHookProvider gameCallbackHookProvider = new GameCallbackHookProvider();

  public static boolean supportsObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return gameCallbackHookProvider.matchesObject(
        value,
        value2,
        value3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6);
  }

  public boolean matchesObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return false;
  }
}
