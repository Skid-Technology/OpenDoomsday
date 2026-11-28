package com.doomsdayclient.event;

import java.util.function.Function;

public class PostRenderEntitiesHook implements Function {
  public static PostRenderEntitiesHook postRenderEntitiesHook = new PostRenderEntitiesHook();

  public static void applyObject(Object value) {
    postRenderEntitiesHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
