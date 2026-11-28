package com.doomsdayclient.event;

import java.util.function.Function;

public class UpdatePlayerMoveHook implements Function {
  public static UpdatePlayerMoveHook updatePlayerMoveHook = new UpdatePlayerMoveHook();

  public static void applyObject(Object value) {
    updatePlayerMoveHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
