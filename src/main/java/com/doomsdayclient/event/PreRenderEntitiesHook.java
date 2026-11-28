package com.doomsdayclient.event;

import java.util.function.Function;

public class PreRenderEntitiesHook implements Function {
  public static PreRenderEntitiesHook preRenderEntitiesHook = new PreRenderEntitiesHook();

  public static void applyObject(Object value) {
    preRenderEntitiesHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
