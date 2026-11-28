package com.doomsdayclient.module;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ModuleCategory {
  private static final ProtectedString[] PROTECTED_STRINGS =
      new ProtectedString[] {
        StringTable.STR_NONE2,
        StringTable.STR_PLAYER,
        StringTable.STR_MOVEMENT,
        StringTable.STR_COMBAT2,
        StringTable.STR_EXPLOITS,
        StringTable.STR_MISC,
        StringTable.STR_RENDER,
        StringTable.STR_WORLD
      };

  public static final ProtectedString getProtectedString(int pROTECTED_STRINGSIndex) {
    return PROTECTED_STRINGS[pROTECTED_STRINGSIndex];
  }

  public static final int getInt(int intValue) {
    if (intValue == 1) {
      return FontAsciiTable.level;
    } else if (intValue == 2) {
      return FontAsciiTable.depth;
    } else if (intValue == 3) {
      return FontAsciiTable.limit;
    } else if (intValue == 5) {
      return FontAsciiTable.step;
    } else if (intValue == 6) {
      return FontAsciiTable.priority;
    } else {
      return intValue == 7 ? FontAsciiTable.port : 0;
    }
  }

  public static final ClickGuiTheme getClickGuiTheme(int intValue) {
    if (intValue == 1) {
      return new ClickGuiTheme(220, 240, 50);
    } else if (intValue == 2) {
      return new ClickGuiTheme(30, 250, 100);
    } else if (intValue == 3) {
      return new ClickGuiTheme(240, 30, 30);
    } else if (intValue == 4) {
      return new ClickGuiTheme(30, 60, 235);
    } else if (intValue == 5) {
      return new ClickGuiTheme(30, 170, 235);
    } else if (intValue == 6) {
      return new ClickGuiTheme(50, 170, 230);
    } else {
      return intValue == 7 ? new ClickGuiTheme(250, 180, 70) : new ClickGuiTheme(255, 255, 255);
    }
  }
}
