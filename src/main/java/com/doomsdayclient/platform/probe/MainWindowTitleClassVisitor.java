package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.ClassVisitor;
import com.doomsdayclient.lib.asm.MethodVisitor;

public final class MainWindowTitleClassVisitor extends ClassVisitor {
  public String string;
  public int index = -1;

  public MainWindowTitleClassVisitor() {
    super((byte) 0);
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    return new MainWindowTitleMethodVisitor(
        super.createMethodVisitor(intValue, text, text2, text3, strings), this);
  }
}
