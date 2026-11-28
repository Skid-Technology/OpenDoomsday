package com.doomsdayclient.event;

import java.util.function.Function;

public class TickHook implements Function {
  public static TickHook tickHook = new TickHook();

  public static void initialize() {
    tickHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
