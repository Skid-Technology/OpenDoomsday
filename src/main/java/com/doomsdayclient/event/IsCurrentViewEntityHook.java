package com.doomsdayclient.event;

import java.util.function.Function;

public class IsCurrentViewEntityHook implements Function {
  public static IsCurrentViewEntityHook isCurrentViewEntityHook = new IsCurrentViewEntityHook();

  public static boolean[] findBooleanArray(Object value) {
    return isCurrentViewEntityHook.getBooleanArray(value);
  }

  public boolean[] getBooleanArray(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getBooleanArray(value);
  }
}
