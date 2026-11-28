package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class OnPlayerDestroyBlockHook implements Function {
  public static OnPlayerDestroyBlockHook onPlayerDestroyBlockHook = new OnPlayerDestroyBlockHook();

  public static boolean[] findBooleanArray(Object value) {
    return onPlayerDestroyBlockHook.getBooleanArray(value);
  }

  public boolean[] getBooleanArray(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getBooleanArray(value);
  }
}
