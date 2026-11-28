package com.doomsdayclient.event;

import java.util.function.Function;

public class PlayerControllerTickHook implements Function {
  public static PlayerControllerTickHook playerControllerTickHook = new PlayerControllerTickHook();

  public static void initialize() {
    if (playerControllerTickHook != null) {
      playerControllerTickHook.execute();
    }
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
