package com.doomsdayclient.input;

import com.doomsdayclient.event.OnMouseCursorPosCallback;
import com.doomsdayclient.event.OnMouseScrollHook;
import com.doomsdayclient.event.OnNewCharEvent;
import com.doomsdayclient.event.OnNewKeyEvent;
import com.doomsdayclient.event.OnNewMouseButtonEvent;
import com.doomsdayclient.event.PreUpdateCameraAndRenderHook;
import org.lwjgl.sdl.SDLEvents;
import org.lwjgl.sdl.SDLKeyboard;
import org.lwjgl.sdl.SDL_Event;
import org.lwjgl.sdl.SDL_KeyboardEvent;
import org.lwjgl.sdl.SDL_MouseButtonEvent;
import org.lwjgl.sdl.SDL_MouseMotionEvent;
import org.lwjgl.sdl.SDL_MouseWheelEvent;

public class SdlEventDispatcher {
  public static final int INDEX = 768;
  public static final int COUNT = 769;
  public static final int SIZE = 771;
  public static final int LENGTH = 1024;
  public static final int CAPACITY = 1025;
  public static final int OFFSET = 1026;
  public static final int DELAY = 1027;
  private static double x;
  private static double y;

  public static boolean matchesObject(Object event2) {
    SDL_Event event = (SDL_Event) event2;
    int intValue;
    switch (intValue = event.type()) {
      case 768:
      case 769:
        return matchesSDL_Event(event, intValue);
      case 771:
        return matchesSDL_Event(event);
      case 1024:
        return supportsSDL_Event(event);
      case 1025:
      case 1026:
        return supportsSDL_Event(event, intValue);
      case 1027:
        return containsSDL_Event(event);
      default:
        return false;
    }
  }

  private static boolean matchesSDL_Event(SDL_Event sDL_Event, int intValue) {
    SDL_KeyboardEvent sDL_KeyboardEvent = sDL_Event.key();
    intValue = intValue == 769 ? 0 : (sDL_KeyboardEvent.repeat() ? 2 : 1);
    int intValue2;
    KeyNameRegistry keyNameRegistry;
    int intValue3 =
        (keyNameRegistry = KeyCode.fromInt(intValue2 = sDL_KeyboardEvent.scancode())) != null
            ? keyNameRegistry.index
            : -1;
    int intValue4 = SdlWindowState.getInt(sDL_KeyboardEvent.mod() & '\uffff');
    long longValue = SDLEvents.SDL_GetWindowFromEvent(sDL_Event);
    return OnNewKeyEvent.supportsLong(longValue, intValue3, intValue2, intValue, intValue4);
  }

  private static boolean matchesSDL_Event(SDL_Event sDL_Event) {
    String text;
    if ((text = sDL_Event.text().textString()) == null) {
      return false;
    } else {
      long longValue = SDLEvents.SDL_GetWindowFromEvent(sDL_Event);
      byte byteValue = 0;
      int textIndex = 0;

      while (textIndex < text.length()) {
        int intValue = text.codePointAt(textIndex);
        if (OnNewCharEvent.supportsLong(longValue, intValue, 0)) {
          byteValue = 1;
        }

        textIndex += Character.charCount(intValue);
      }

      return ((byteValue != 0));
    }
  }

  private static boolean supportsSDL_Event(SDL_Event sDL_Event) {
    SDL_MouseMotionEvent sDL_MouseMotionEvent = sDL_Event.motion();
    if (SdlMouseJniBridge.matchesLong(SDLEvents.SDL_GetWindowFromEvent(sDL_Event))) {
      x = x + sDL_MouseMotionEvent.xrel();
      y = y + sDL_MouseMotionEvent.yrel();
    } else {
      x = sDL_MouseMotionEvent.x();
      y = sDL_MouseMotionEvent.y();
    }

    if (OnMouseCursorPosCallback.supportsDouble(x, y)) {
      return true;
    } else {
      PreUpdateCameraAndRenderHook.applyBoolean(true);
      return false;
    }
  }

  private static boolean supportsSDL_Event(SDL_Event sDL_Event, int intValue) {
    SDL_MouseButtonEvent sDL_MouseButtonEvent = sDL_Event.button();
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.fromInt(-100 - (sDL_MouseButtonEvent.button() & 255))) == null) {
      return false;
    } else {
      int difference = -100 - keyNameRegistry.index;
      intValue = intValue == 1025 ? 1 : 0;
      int intValue2 = SdlWindowState.getInt(SDLKeyboard.SDL_GetModState() & '\uffff');
      return OnNewMouseButtonEvent.supportsLong(
          SDLEvents.SDL_GetWindowFromEvent(sDL_Event), difference, intValue, intValue2);
    }
  }

  private static boolean containsSDL_Event(SDL_Event sDL_Event) {
    SDL_MouseWheelEvent sDL_MouseWheelEvent = sDL_Event.wheel();
    long longValue = SDLEvents.SDL_GetWindowFromEvent(sDL_Event);
    double y2 = sDL_MouseWheelEvent.y();
    double x2 = sDL_MouseWheelEvent.x();
    return OnMouseScrollHook.supportsLong(longValue, x2, y2);
  }
}
