package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.RenderHelper;

public final class Framebuffer1_17 extends FramebufferAdapter {
  @Override
  public final int readInt() {
    return 0;
  }

  @Override
  public final void applyInt(int size2, int length2, boolean flag, boolean flag2, boolean flag3) {
    super.size = size2;
    super.length = length2;
    super.index = size2;
    super.count = length2;
  }

  @Override
  public final void applyInt(int size2, int length2, boolean flag, boolean flag2, int intValue) {
    super.size = size2;
    super.length = length2;
    super.index = size2;
    super.count = length2;
  }

  @Override
  public final void applyInt(int intValue) {}

  @Override
  public final void applyBoolean(boolean flag) {}

  @Override
  public final void dispatch() {}

  @Override
  public final void execute2() {}

  @Override
  public final void update() {}

  @Override
  public final void tick() {}

  @Override
  public final void execute() {}

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {}

  @Override
  public final void setRenderHelper(RenderHelper renderHelper) {}

  @Override
  public final void execute3() {}

  @Override
  public final void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {}

  @Override
  public final void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {}

  @Override
  public final int getCapacity() {
    return -1;
  }

  @Override
  public final boolean isReady() {
    return false;
  }

  @Override
  public final void onUpdate() {}

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, int intValue) {}

  @Override
  public final int getInt() {
    return -1;
  }

  @Override
  public final void setBoolean(boolean booleanValue) {}

  @Override
  public final int buildInt() {
    return -1;
  }

  @Override
  public final void setInt(int intValue) {}

  @Override
  public final boolean isActive() {
    return true;
  }

  @Override
  public final boolean isValid() {
    return false;
  }
}
