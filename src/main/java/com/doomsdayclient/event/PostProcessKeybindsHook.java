package com.doomsdayclient.event;

import java.util.function.Function;

public class PostProcessKeybindsHook implements Function {
  public static PostProcessKeybindsHook postProcessKeybindsHook = new PostProcessKeybindsHook();

  public static void initialize() {
    postProcessKeybindsHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
