package com.doomsdayclient.event;

import java.util.function.Function;

public class OnSlowDownHook implements Function {
  public static OnSlowDownHook onSlowDownHook = new OnSlowDownHook();

  public static void initialize() {
    onSlowDownHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
