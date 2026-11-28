package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnDispatchPacketHook implements BiFunction {
  public static OnDispatchPacketHook onDispatchPacketHook = new OnDispatchPacketHook();

  public static Object computeObject(Object value, Object value2) {
    return onDispatchPacketHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return value2;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
