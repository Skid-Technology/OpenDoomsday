package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.MethodVisitor;

public final class GameVersionMethodVisitor extends MethodVisitor {
  private GameVersionClassVisitor gameVersionClassVisitor;
  private int count;

  public GameVersionMethodVisitor(
      MethodVisitor methodVisitor2, GameVersionClassVisitor gameVersionClassVisitor2) {
    super(methodVisitor2);
    this.gameVersionClassVisitor = gameVersionClassVisitor2;
  }

  @Override
  public final void setObject(Object object) {
    if (this.gameVersionClassVisitor.string != null
        && MinecraftVersionProbe.matchesString(object.toString())) {
      this.gameVersionClassVisitor.string = object.toString();
    }
  }

  @Override
  public final void applyInt(int intValue, int count2) {
    this.count = count2;
  }
}
