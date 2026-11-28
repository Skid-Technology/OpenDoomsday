package com.doomsdayclient.event;

import java.util.function.BiFunction;

@Deprecated
public class SetSprintingHook implements BiFunction {
  public static SetSprintingHook setSprintingHook = new SetSprintingHook();

  public static boolean supportsObject(Object value, boolean flag) {
    return setSprintingHook.matchesObject(value, flag);
  }

  public boolean matchesObject(Object value, boolean flag) {
    return flag;
  }

  @Override
  public Object apply(Object value, Object flag) {
    return this.matchesObject(value, (Boolean) flag);
  }
}
