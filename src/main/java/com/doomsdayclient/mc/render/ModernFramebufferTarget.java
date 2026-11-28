package com.doomsdayclient.mc.render;

public interface ModernFramebufferTarget extends FramebufferTarget {
  Object readObject();

  Object buildObject();

  Object createObject();

  Object computeObject();

  void applyObject(Object value, int intValue, int intValue2, int intValue3, int intValue4);

  void updateObject(Object value, int intValue, int intValue2, int intValue3, int intValue4);
}
