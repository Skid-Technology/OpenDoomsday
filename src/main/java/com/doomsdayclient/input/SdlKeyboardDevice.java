package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import org.lwjgl.sdl.SDLKeyboard;

public class SdlKeyboardDevice extends KeyboardDevice {
  private int[] ints = new int[512];

  public SdlKeyboardDevice() {
    WindowsEnvironmentKeys.setIntArray(this.ints);
  }

  @Override
  public void applyLong(long longValue, int intIndex, boolean flag) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      this.ints[intIndex] = flag ? 1 : 0;
    }
  }

  @Override
  public void applyLong(long longValue, int intIndex) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      this.ints[intIndex] = -1;
    }
  }

  @Override
  public boolean matchesLong(long longValue, int intIndex) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      return (this.ints[intIndex] != -1);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsLong(long longValue, int intValue) {
    return SdlInputPoller.matchesInt(intValue);
  }

  @Override
  public boolean containsLong(long longValue, int intIndex) {
    if (intIndex < 0 || intIndex >= this.ints.length || this.ints[intIndex] == -1) {
      return SdlInputPoller.matchesInt(intIndex);
    } else {
      return (this.ints[intIndex] == 1);
    }
  }

  @Override
  public int getInt(KeyNameRegistry keyNameRegistry) {
    return keyNameRegistry.size;
  }

  @Override
  public KeyNameRegistry getKeyNameRegistry(int intValue) {
    return KeyCode.fromInt(intValue);
  }

  @Override
  public KeyNameRegistry findKeyNameRegistry(int intValue) {
    return KeyCode.fromInt(-100 - intValue);
  }

  @Override
  public void setLong(long longValue) {
    if (!SDLKeyboard.SDL_TextInputActive(longValue)) {
      SDLKeyboard.SDL_StartTextInput(longValue);
    }
  }

  @Override
  public void applyLong(long longValue) {
    SDLKeyboard.SDL_StopTextInput(longValue);
  }

  @Override
  public Object getObject(int intIndex) {
    int intValue;
    return intIndex >= 0 && intIndex < this.ints.length && (intValue = this.ints[intIndex]) != -1
        ? intValue
        : null;
  }

  @Override
  public void applyDoomsDay(DoomsDay doomsDay) {}

  @Override
  public void setDoomsDay(DoomsDay doomsDay) {}
}
