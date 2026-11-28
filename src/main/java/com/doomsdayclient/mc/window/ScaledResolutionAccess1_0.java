package com.doomsdayclient.mc.window;

import org.lwjgl.opengl.Display;

public class ScaledResolutionAccess1_0 extends ScaledResolutionAccess {
  @Override
  public int getInt() {
    return Display.getWidth();
  }

  @Override
  public int readInt() {
    return Display.getHeight();
  }
}
