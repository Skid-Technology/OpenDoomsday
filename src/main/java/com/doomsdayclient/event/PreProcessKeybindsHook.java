package com.doomsdayclient.event;

import java.util.function.Function;

public class PreProcessKeybindsHook implements Function {
  public static PreProcessKeybindsHook preProcessKeybindsHook = new PreProcessKeybindsHook();

  public static void initialize() {
    preProcessKeybindsHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
