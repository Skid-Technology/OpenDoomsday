package com.doomsdayclient.event;

import java.util.function.Function;

public class PreUpdateDisplayHook implements Function {
  public static PreUpdateDisplayHook preUpdateDisplayHook = new PreUpdateDisplayHook();

  public static void initialize() {
    preUpdateDisplayHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
