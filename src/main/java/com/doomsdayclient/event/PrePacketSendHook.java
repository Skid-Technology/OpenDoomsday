package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class PrePacketSendHook implements BiFunction {
  public static PrePacketSendHook prePacketSendHook = new PrePacketSendHook();

  public static Object computeObject(Object value, Object value2) {
    return prePacketSendHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return value;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return computeObject(value, value2);
  }
}
