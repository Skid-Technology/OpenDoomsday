package com.doomsdayclient.input;

import org.lwjgl.sdl.SDLMouse.Functions;
import org.lwjgl.system.JNI;

public final class SdlMouseJniBridge {
  public static boolean matchesLong(long longValue) {
    return (!(longValue == 0L) && (JNI.invokePZ(longValue, Functions.GetWindowRelativeMouseMode)));
  }

  public static int createInt(long longValue, long longValue2) {
    return JNI.invokePPI(longValue, longValue2, Functions.GetMouseState);
  }
}
