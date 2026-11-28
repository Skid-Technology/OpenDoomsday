package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.StringTable;

public final class MainWindowTitleMethodVisitor extends MethodVisitor {
  private MainWindowTitleClassVisitor mainWindowTitleClassVisito;
  private String string;

  public MainWindowTitleMethodVisitor(
      MethodVisitor methodVisitor2, MainWindowTitleClassVisitor mainWindowTitleClassVisito2) {
    super(methodVisitor2);
    this.mainWindowTitleClassVisito = mainWindowTitleClassVisito2;
  }

  @Override
  public final void setObject(Object object) {
    if (object instanceof String) {
      this.string = object.toString();
      if (IdentifierParser.matchesString(this.string, StringTable.STR_MINECRAFT_MINECRAFT)) {
        this.mainWindowTitleClassVisito.string = this.string.substring(20);
        return;
      }

      IdentifierParser.matchesString(this.string, StringTable.STR_MINECRAFT2);
    }
  }
}
