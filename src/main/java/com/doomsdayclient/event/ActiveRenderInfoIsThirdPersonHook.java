package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class ActiveRenderInfoIsThirdPersonHook implements Function {
  public static ActiveRenderInfoIsThirdPersonHook activeRenderInfoIsThirdPer =
      new ActiveRenderInfoIsThirdPersonHook();

  public static boolean supportsObject(Object value) {
    return activeRenderInfoIsThirdPer.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.matchesObject(value) ? this : null;
  }
}
