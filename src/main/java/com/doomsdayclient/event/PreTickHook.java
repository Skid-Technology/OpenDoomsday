package com.doomsdayclient.event;

import java.util.function.Function;

public class PreTickHook implements Function {
  public static PreTickHook preTickHook = new PreTickHook();

  public static void initialize() {
    preTickHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
