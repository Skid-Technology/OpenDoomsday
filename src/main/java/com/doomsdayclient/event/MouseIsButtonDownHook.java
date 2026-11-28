package com.doomsdayclient.event;

import java.util.function.Function;

public class MouseIsButtonDownHook implements Function {
  public static MouseIsButtonDownHook mouseIsButtonDownHook = new MouseIsButtonDownHook();

  public static Object findObject(int intValue) {
    return mouseIsButtonDownHook.getObject(intValue);
  }

  public Object getObject(int intValue) {
    return Boolean.FALSE;
  }

  @Override
  public Object apply(Object intValue) {
    return this.getObject((Integer) intValue);
  }
}
