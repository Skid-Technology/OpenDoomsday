package com.doomsdayclient.input;

import com.doomsdayclient.input.callback.SdlEventFilterProxy;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.PointerBuffer;
import org.lwjgl.sdl.SDLEvents;
import org.lwjgl.sdl.SDL_EventFilter;
import org.lwjgl.system.Callback;
import org.lwjgl.system.MemoryStack;

public class SdlInputHook extends InputHookManager {
  private SdlEventFilterProxy sdlEventFilterProxy;

  @Override
  public boolean isActive() {
    return (this.sdlEventFilterProxy != null);
  }

  @Override
  public void execute() {
    if (this.sdlEventFilterProxy == null) {
      SdlInputHook sdlInputHook = this;

      try {
        SdlEventFilterProxy sdlEventFilterProxy2 = new SdlEventFilterProxy();
        MemoryStack memoryStack = MemoryStack.stackPush();

        try {
          PointerBuffer pointerBuffer = memoryStack.mallocPointer(1);
          PointerBuffer pointerBuffer2 = memoryStack.mallocPointer(1);
          if (SDLEvents.SDL_GetEventFilter(pointerBuffer, pointerBuffer2)
              && pointerBuffer.get(0) != 0L) {
            sdlEventFilterProxy2.sDL_EventFilter = SDL_EventFilter.create(pointerBuffer.get(0));
            sdlEventFilterProxy2.address = pointerBuffer2.get(0);
          }
        } finally {
          memoryStack.pop();
        }

        SDLEvents.nSDL_SetEventFilter(sdlEventFilterProxy2.getLong(), 0L);
        sdlInputHook.sdlEventFilterProxy = sdlEventFilterProxy2;
        return;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public void tick() {
    try {
      if (this.sdlEventFilterProxy != null) {
        if (this.sdlEventFilterProxy.sDL_EventFilter != null) {
          SDLEvents.nSDL_SetEventFilter(
              this.sdlEventFilterProxy.sDL_EventFilter.address(), this.sdlEventFilterProxy.address);
        } else {
          SDLEvents.nSDL_SetEventFilter(0L, 0L);
        }

        Callback.free(this.sdlEventFilterProxy.getLong());
        this.sdlEventFilterProxy = null;
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
