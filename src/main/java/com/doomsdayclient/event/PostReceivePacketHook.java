package com.doomsdayclient.event;

import java.util.function.Function;

public class PostReceivePacketHook implements Function {
  public static PostReceivePacketHook postReceivePacketHook = new PostReceivePacketHook();

  public static void applyObject(Object value) {
    postReceivePacketHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    applyObject(value);
    return null;
  }
}
