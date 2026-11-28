package com.doomsdayclient.gui.hud;

public final class HudModuleListEntry {
  public static int createInt(int intValue, boolean flag, boolean flag2) {
    intValue = intValue & 65535 | 65536;
    if (flag) {
      intValue |= 131072;
    }

    intValue |= 262144;
    if (flag2) {
      intValue |= 524288;
    }

    return intValue;
  }
}
