package com.doomsdayclient.event;

import java.util.function.Function;

public class SetBlockBoundBlockPortalHook_1_8_8 implements Function {
  public static SetBlockBoundBlockPortalHook_1_8_8 setBlockBoundBlockPortalHo =
      new SetBlockBoundBlockPortalHook_1_8_8();

  public static void applyObject(Object value) {
    setBlockBoundBlockPortalHo.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
