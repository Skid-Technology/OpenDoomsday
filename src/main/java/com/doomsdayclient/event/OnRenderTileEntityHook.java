package com.doomsdayclient.event;

import java.util.function.Function;

public class OnRenderTileEntityHook implements Function {
  public static OnRenderTileEntityHook onRenderTileEntityHook = new OnRenderTileEntityHook();

  public static boolean supportsObject(Object value, Object value2, Object value3) {
    return onRenderTileEntityHook.matchesObject(value, value2, value3);
  }

  public boolean matchesObject(Object value, Object value2, Object value3) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.matchesObject(value, null, null) ? this : null;
  }
}
