package com.doomsdayclient.event;

import java.util.function.Function;

public class BlockShouldRenderFaceHook implements Function {
  public static BlockShouldRenderFaceHook blockShouldRenderFaceHook =
      new BlockShouldRenderFaceHook();

  public static Object computeObject(
      boolean flag, Object value, Object value2, Object value3, Object value4, Object value5) {
    return blockShouldRenderFaceHook.createObject(flag, value, value2, value3, value4, value5);
  }

  public Object createObject(
      boolean flag, Object value, Object value2, Object value3, Object value4, Object value5) {
    return flag;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    boolean flag = (Boolean) arguments2[0];
    Object value = arguments2[1];
    Object value2 = arguments2[2];
    Object value3 = arguments2[3];
    Object value4 = arguments2[4];
    Object value5 = arguments2[5];
    return this.createObject(flag, value, value2, value3, value4, value5);
  }
}
