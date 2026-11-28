package com.doomsdayclient.event;

import java.util.function.Function;

public class OnPushOutOfBlocksHook implements Function {
  public static OnPushOutOfBlocksHook onPushOutOfBlocksHook = new OnPushOutOfBlocksHook();

  public static boolean isValid() {
    return onPushOutOfBlocksHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
