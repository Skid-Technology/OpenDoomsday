package com.doomsdayclient.event;

import java.util.function.Function;

public class GetBoundsBlockPortalHook implements Function {
  public static GetBoundsBlockPortalHook getBoundsBlockPortalHook = new GetBoundsBlockPortalHook();

  public static Object findObject(Object value) {
    return getBoundsBlockPortalHook.getObject(value);
  }

  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getObject(value);
  }
}
