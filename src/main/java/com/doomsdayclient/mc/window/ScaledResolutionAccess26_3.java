package com.doomsdayclient.mc.window;

import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.sdl.SDL_DisplayMode;

public class ScaledResolutionAccess26_3 extends ScaledResolutionAccess {
  private int index;
  private int count;

  private void update() {
    int intValue;
    if ((intValue = SDLVideo.SDL_GetPrimaryDisplay()) != 0) {
      SDL_DisplayMode sDL_DisplayMode;
      if ((sDL_DisplayMode = SDLVideo.SDL_GetCurrentDisplayMode(intValue)) != null) {
        this.index = sDL_DisplayMode.w();
        this.count = sDL_DisplayMode.h();
      }
    }
  }

  @Override
  public int getInt() {
    this.update();
    return this.index;
  }

  @Override
  public int readInt() {
    this.update();
    return this.count;
  }
}
