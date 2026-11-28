package com.doomsdayclient.event;

import java.util.function.Function;

public class KeyboardIsKeyDownHook implements Function {
  public static KeyboardIsKeyDownHook keyboardIsKeyDownHook = new KeyboardIsKeyDownHook();

  public static Object findObject(int intValue) {
    return keyboardIsKeyDownHook.getObject(intValue);
  }

  public Object getObject(int intValue) {
    return Boolean.FALSE;
  }

  @Override
  public Object apply(Object intValue) {
    return this.getObject((Integer) intValue);
  }
}
