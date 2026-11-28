package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.RenderHelper;

public interface FramebufferTarget {
  int readInt();

  void execute();

  void tick();

  void update();

  int getInt();

  void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3);

  void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, int intValue3);

  boolean isActive();

  boolean isReady();

  boolean isValid();

  int getCapacity();

  int getSize();

  int getLength();

  void setRenderHelper(RenderHelper renderHelper);

  void applyFloat(float floatValue, float floatValue2, float floatValue3, float floatValue4);

  Object getObject();
}
