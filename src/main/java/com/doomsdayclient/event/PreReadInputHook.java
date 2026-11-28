package com.doomsdayclient.event;

import java.util.function.Function;

public class PreReadInputHook implements Function {
  public static PreReadInputHook preReadInputHook = new PreReadInputHook();

  public static void initialize() {
    preReadInputHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
