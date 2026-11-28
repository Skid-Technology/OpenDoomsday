package com.doomsdayclient.input.callback;

import com.doomsdayclient.input.SdlEventDispatcher;
import com.doomsdayclient.input.SdlInputPoller;
import com.doomsdayclient.logging.ClientLog;
import org.lwjgl.sdl.SDL_Event;
import org.lwjgl.sdl.SDL_EventFilter;
import org.lwjgl.sdl.SDL_EventFilterI;
import org.lwjgl.system.libffi.FFICIF;

public class SdlEventFilterProxy implements SDL_EventFilterI {
  public SDL_EventFilter sDL_EventFilter;
  public long address;
  private long handle;

  public long getLong() {
    if (this.handle == 0L) {
      this.handle = this.address();
    }

    return this.handle;
  }

  public boolean invoke(long longValue, long longValue2) {
    Thread thread = SdlInputPoller.thread;
    SdlInputPoller.thread = Thread.currentThread();

    try {
      try {
        if (SdlEventDispatcher.matchesObject(SDL_Event.create(longValue2))) {
          return false;
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      return ((this.sDL_EventFilter == null)
          || (this.sDL_EventFilter.invoke(this.address, longValue2)));
    } finally {
      SdlInputPoller.thread = thread;
    }
  }

  public FFICIF getFFICIF() {
    return null;
  }

  public String getString() {
    return null;
  }
}
