package com.doomsdayclient.event;

import java.util.function.Function;

public class OnReceivePacketHook implements Function {
  public static OnReceivePacketHook onReceivePacketHook = new OnReceivePacketHook();

  public static Object findObject(Object value) {
    return onReceivePacketHook.getObject(value);
  }

  public Object getObject(Object value) {
    return value;
  }

  @Override
  public Object apply(Object value) {
    return this.getObject(value);
  }
}
