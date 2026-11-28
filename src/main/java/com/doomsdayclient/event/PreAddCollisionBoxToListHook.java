package com.doomsdayclient.event;

import java.util.function.Function;

public class PreAddCollisionBoxToListHook implements Function {
  public static PreAddCollisionBoxToListHook preAddCollisionBoxToListHo =
      new PreAddCollisionBoxToListHook();

  public static void updateObject(
      Object value, Object value2, Object value3, Object value4, Object value5, Object value6) {
    preAddCollisionBoxToListHo.applyObject(value, value2, value3, value4, value5, value6);
  }

  public void applyObject(
      Object value, Object value2, Object value3, Object value4, Object value5, Object value6) {}

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    this.applyObject(
        arguments2[0], arguments2[1], arguments2[2], arguments2[3], arguments2[4], arguments2[5]);
    return null;
  }
}
