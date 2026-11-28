package com.doomsdayclient.event;

import java.util.function.Function;

public class IsInLavaHook implements Function {
  public static IsInLavaHook isInLavaHook = new IsInLavaHook();

  public static boolean[] findBooleanArray(Object value) {
    return isInLavaHook.getBooleanArray(value);
  }

  public boolean[] getBooleanArray(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getBooleanArray(value);
  }
}
