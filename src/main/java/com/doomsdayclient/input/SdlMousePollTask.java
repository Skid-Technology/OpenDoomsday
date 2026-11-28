package com.doomsdayclient.input;

import com.doomsdayclient.util.concurrent.LockGuard;
import org.lwjgl.sdl.SDLMouse;

public final class SdlMousePollTask extends LockGuard {
  public long address;
  public float x;
  public float y;

  private SdlMousePollTask() {}

  @Override
  public final void execute() {
    SDLMouse.SDL_WarpMouseInWindow(this.address, this.x, this.y);
  }

  public SdlMousePollTask(byte byteValue) {
    this();
  }
}
