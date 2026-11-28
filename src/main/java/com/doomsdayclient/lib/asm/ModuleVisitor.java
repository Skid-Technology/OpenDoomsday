package com.doomsdayclient.lib.asm;

public abstract class ModuleVisitor {
  private int index = 589824;
  private ModuleVisitor moduleVisitor = null;

  public ModuleVisitor(byte byteValue) {
    this();
  }

  private ModuleVisitor() {}

  public void setString(String string) {}

  public void applyString(String text) {}

  public void applyString(String text, int intValue, String text2) {}

  public void applyString(String text, int intValue, String... strings) {}

  public void updateString(String text, int intValue, String... strings) {}

  public void onString(String text) {}

  public void applyString(String text, String... strings) {}
}
