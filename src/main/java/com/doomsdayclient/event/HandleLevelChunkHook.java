package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class HandleLevelChunkHook implements Function {
  public static HandleLevelChunkHook handleLevelChunkHook = new HandleLevelChunkHook();

  public static void applyObject(Object value) {
    handleLevelChunkHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
