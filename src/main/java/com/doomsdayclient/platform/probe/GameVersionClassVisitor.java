package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.ClassVisitor;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.text.StringTable;

public final class GameVersionClassVisitor extends ClassVisitor {
  public String string;

  public GameVersionClassVisitor() {
    super((byte) 0);
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    return StringTable.STR_GETVERSIONSTRING.checkString(text)
        ? new GameVersionMethodVisitor(
            super.createMethodVisitor(intValue, text, text2, text3, strings), this)
        : null;
  }
}
