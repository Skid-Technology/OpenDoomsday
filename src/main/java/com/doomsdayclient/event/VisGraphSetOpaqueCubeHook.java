package com.doomsdayclient.event;

import java.util.function.Function;

public class VisGraphSetOpaqueCubeHook implements Function {
  public static VisGraphSetOpaqueCubeHook visGraphSetOpaqueCubeHook =
      new VisGraphSetOpaqueCubeHook();

  public static boolean isValid() {
    return visGraphSetOpaqueCubeHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
