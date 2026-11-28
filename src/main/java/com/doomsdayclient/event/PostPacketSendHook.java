package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class PostPacketSendHook implements BiFunction {
  public static PostPacketSendHook postPacketSendHook = new PostPacketSendHook();

  public static void updateObject(Object value, Object value2) {
    postPacketSendHook.applyObject(value, value2);
  }

  public void applyObject(Object value, Object value2) {}

  @Override
  public Object apply(Object value, Object value2) {
    this.applyObject(value, value2);
    return null;
  }
}
