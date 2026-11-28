package com.doomsdayclient.event;

import java.util.function.Function;

public class AiHook implements Function {
  public static AiHook aiHook = new AiHook();

  public static void initialize() {
    aiHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
