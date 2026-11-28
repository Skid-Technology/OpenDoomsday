package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class RenderEntityHook implements Function {
  public static RenderEntityHook renderEntityHook = new RenderEntityHook();

  public static boolean supportsObject(Object value) {
    return renderEntityHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.matchesObject(value) ? this : null;
  }
}
