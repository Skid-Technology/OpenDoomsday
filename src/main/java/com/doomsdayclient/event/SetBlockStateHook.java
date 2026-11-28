package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class SetBlockStateHook implements Function {
  public static SetBlockStateHook setBlockStateHook = new SetBlockStateHook();

  public static Object findObject(Object value) {
    return setBlockStateHook.getObject(value);
  }

  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getObject(value);
  }
}
